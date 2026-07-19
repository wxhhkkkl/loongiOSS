package com.kangjia.modules.service.suggest.service.impl;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.suggest.entity.SuggestImportEntity;
import com.kangjia.modules.service.suggest.entity.TsIndexResSaas;
import com.kangjia.modules.service.suggest.entity.TsIndexTypeSaas;
import com.kangjia.modules.service.suggest.entity.TsRelationSaas;
import com.kangjia.modules.service.suggest.mapper.TsIndexTypeSaasMapper;
import com.kangjia.modules.service.suggest.service.ITsIndexResSaasService;
import com.kangjia.modules.service.suggest.service.ITsIndexTypeSaasService;
import com.kangjia.modules.service.suggest.service.ITsRelationSaasService;
import com.kangjia.modules.system.entity.InspectTarget;
import com.kangjia.modules.system.service.IInspectTargetService;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: saas化指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Service
@Slf4j
public class TsIndexTypeSaasServiceImpl extends ServiceImpl<TsIndexTypeSaasMapper, TsIndexTypeSaas> implements ITsIndexTypeSaasService {
    @Autowired
    private ITsIndexResSaasService tsIndexResSaasService;
    @Autowired
    private IInspectTargetService inspectTargetService;
    @Autowired
    private ITsRelationSaasService tsRelationSaasService;
    @Autowired
    private TsIndexTypeSaasMapper tsIndexTypeSaasMapper;
  

    @Transactional(rollbackFor = Exception.class)
    @Override
	public Result<Object> suggestUpload(InputStream inputStream, List<TsIndexResSaas> tidrsList) throws Exception{
    	// 解析 excel基础数据
    	long start = new Date().getTime();
		Workbook wb = new XSSFWorkbook(inputStream);
		List<TsIndexTypeSaas> suggestList = new ArrayList<TsIndexTypeSaas>();
		readExcelData(suggestList,wb, 1, 2); // 膳食建议
		readExcelData(suggestList,wb, 2, 1);// 营养建议
		readExcelData(suggestList,wb, 3, 3);// 运动建议
		List<SuggestImportEntity> suggestImport = readExcelRelationData(wb);// 指标建议关系
		log.info("解析文件用时："+(new Date().getTime()-start)+"ms");
    	//保存res
		for (TsIndexResSaas tidrs : tidrsList) {
			TsIndexResSaas oldResSaas = tsIndexResSaasService.queryByResId(tidrs.getResId());
			if (oldResSaas != null) {
				tsIndexResSaasService.removeById(oldResSaas.getSaasResId());
			}
			boolean isSave = tsIndexResSaasService.save(tidrs);
			if(!isSave) {
				log.error("保存指标建议模板失败："+tidrs);
				throw new Exception("保存指标建议模板失败，"+tidrs.getSaasResId());
			}
			Integer saasResId = tidrs.getSaasResId();
			//处理基础数据
			for(TsIndexTypeSaas tits:suggestList) {
				tits.setSaasResId(saasResId);
			}
			long start1 = new Date().getTime();
			isSave = this.saveBatch(suggestList);
			log.info("["+saasResId+"]批量保存指标建议基础数据[size="+suggestList.size()+"]用时："+(new Date().getTime()-start1)+"ms,isSave="+isSave);
			if(!isSave) {
				log.error("["+saasResId+"]批量保存指标建议基础数据失败");
				throw new Exception("保存指标建议基础数据失败");
			}
			dealRelation(suggestImport, saasResId);
			
		}
		log.info("导入指标建议成功，用时："+(new Date().getTime()-start)+"ms");
		return  Result.ok("导入成功");
	}
    
    private void dealRelation(List<SuggestImportEntity> suggestImport, Integer saasResId)  throws Exception{
    	long start1 = new Date().getTime();
        try{
        	Map<String,InspectTarget> targetMap = inspectTargetService.selectTarget2NameKeyMaps();
            List<TsRelationSaas> tsRelations = new ArrayList<>();
            for (SuggestImportEntity suggestImportEntity:suggestImport) {
                TsRelationSaas tsRelationSaas = new TsRelationSaas();
                InspectTarget target =targetMap.get(suggestImportEntity.getTargetName());
                if (target != null){
                    tsRelationSaas.setTargetId(target.getTargetId());
                }else {
                	 log.error("上传建议模板失败,未找到指标："+suggestImportEntity.getTargetName());
                     throw new Exception("未找到指标："+suggestImportEntity.getTargetName());
                }
                if (suggestImportEntity.getSuggestType().equals("膳食建议")){
                    tsRelationSaas.setClassify(2);
                }else if (suggestImportEntity.getSuggestType().equals("营养建议")){
                    tsRelationSaas.setClassify(1);
                }else {
                    tsRelationSaas.setClassify(3);
                }
                if (suggestImportEntity.getStandard().equals("偏高")){
                    tsRelationSaas.setInspectStandard(2);
                }else {
                    tsRelationSaas.setInspectStandard(3);
                }
               
                tsRelationSaas.setSaasResId(saasResId);
                TsIndexTypeSaas tits = new TsIndexTypeSaas();
                tits.setIndexCode(suggestImportEntity.getSuggestCode().toString());
                tits.setSaasResId(saasResId);
                tits.setIndexType(tsRelationSaas.getClassify());
                TsIndexTypeSaas typeSaas = getOne(tits);
                if(typeSaas==null) {
                	log.error("未找到基础数据："+tits);
                	throw new Exception("未找到基础数据："+tits.getIndexCode());
                }
                tsRelationSaas.setIndexTypeId(typeSaas.getIndexTypeId());
                tsRelations.add(tsRelationSaas);
            }
            //插入ts_relation_saas表
            tsRelationSaasService.saveBatch(tsRelations);

        }catch (Exception e){
            log.error("上传建议模板失败", e);
            throw e;
        }
        log.info("批量保存指标建议关联关系用时："+(new Date().getTime()-start1)+"ms");


    }
    

    private List<SuggestImportEntity> readExcelRelationData(Workbook wb) {
		List<SuggestImportEntity> suggestImport = new ArrayList<SuggestImportEntity>();
		try {
			//读取指标sheet
			Sheet sheet = wb.getSheetAt(0);
			int firstRowIndex = sheet.getFirstRowNum()+1;   //第一行是列名，所以不读
			int lastRowIndex = sheet.getLastRowNum();
			
			for(int rIndex = firstRowIndex; rIndex <= lastRowIndex; rIndex++) {   //遍历行
			    Row row = sheet.getRow(rIndex);
			    if (row == null) {
			    	continue;
			    }
			    SuggestImportEntity importEntity = new SuggestImportEntity();
		        int firstCellIndex = row.getFirstCellNum();
		        int lastCellIndex = row.getLastCellNum();
		        for (int cIndex = firstCellIndex; cIndex < lastCellIndex; cIndex++) {   //遍历列
		            if (cIndex == 0){
		                importEntity.setTargetName(row.getCell(0).toString());
		            }else if (cIndex == 1){
		                importEntity.setStandard(row.getCell(1).toString());
		            }else if (cIndex == 2){
		                importEntity.setSuggestType(row.getCell(2).toString());
		            }else if (cIndex == 3){
		                importEntity.setSuggestCode(Double.valueOf(row.getCell(3).toString()).intValue());
		            }
		        }
		        suggestImport.add(importEntity);
			}
		} catch (Exception e) {
			log.error("解析指标建议关联关系错误：",e);
			throw e;
		}
		return suggestImport;
	}

    private void readExcelData( List<TsIndexTypeSaas> typeSaas,Workbook wb,Integer sheetPage,Integer indexType){
    	try {
			Sheet sheet = wb.getSheetAt(sheetPage);
			int firstRowIndex = sheet.getFirstRowNum()+1;   //第一行是列名，所以不读
			int lastRowIndex = sheet.getLastRowNum();
			for(int rIndex = firstRowIndex; rIndex <= lastRowIndex; rIndex++) { //遍历行
			    Row row = sheet.getRow(rIndex);
			    if (row == null) {
			    	continue;
			    }
			    TsIndexTypeSaas importEntity = new TsIndexTypeSaas();
		        int firstCellIndex = row.getFirstCellNum();
		        int lastCellIndex = row.getLastCellNum();
		        for (int cIndex = firstCellIndex; cIndex < lastCellIndex; cIndex++) {   //遍历列
		            if (cIndex == 0 && row.getCell(0) != null){
		                Double code = Double.parseDouble(row.getCell(0).toString());
		                importEntity.setIndexCode(String.valueOf(code.intValue()));
		            }else if(cIndex == 1 && row.getCell(1) != null){
		                importEntity.setIndexName(row.getCell(1).toString());
		            }else if(cIndex == 2 && row.getCell(2) != null){
		                importEntity.setIndexNameEn(row.getCell(2).toString());
		            }else if(cIndex == 3 && row.getCell(3) != null){
		                importEntity.setExpression(row.getCell(3).toString());
		            }else if(cIndex == 4 && row.getCell(4) != null){
		                importEntity.setPersonality(row.getCell(4).toString());
		            }else if(cIndex == 5 && row.getCell(5) != null){
		                importEntity.setPersonalityEn(row.getCell(5).toString());
		            }else if(cIndex == 6 && row.getCell(6) != null){
		                if (sheetPage == 2){
		                    importEntity.setSimpleDescription(row.getCell(6).toString());
		                }else {
		                    importEntity.setProposal(row.getCell(6).toString());
		                }
		            }else if(cIndex == 7 && row.getCell(7) != null){
		                if (sheetPage == 2){
		                    importEntity.setSimpleDescriptionEn(row.getCell(7).toString());
		                }else {
		                    importEntity.setProposalEn(row.getCell(7).toString());
		                }
		            }
		        }
		        importEntity.setIndexType(indexType);
		        typeSaas.add(importEntity);
			}
		} catch (Exception e) {
			log.error("解析指标建议基础数据错误：",e);
			throw e;
		}
    }

    @Override
    public TsIndexTypeSaas queryByIndexCode(String indexCode) {
        return tsIndexTypeSaasMapper.queryByIndexCode(indexCode);
    }
    @Override
	public TsIndexTypeSaas getOne(TsIndexTypeSaas tits) {
		LambdaQueryWrapper<TsIndexTypeSaas> querySq = Wrappers.lambdaQuery(tits);
		querySq.last("limit 1");
		TsIndexTypeSaas typeSaas = this.getOne(querySq);
		return typeSaas;
	}
   

}
