package com.kangjia.modules.service.suggest.entity;


import org.jeecgframework.poi.excel.annotation.Excel;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class SuggestImportEntity {

    @Excel(name = "指标名称", width = 15)
    private String  targetName;
    @Excel(name = "标准", width = 15)
    private String  standard;
    @Excel(name = "建议类型", width = 15)
    private String  suggestType;
    @Excel(name = "建议编码", width = 15)
    private Integer  suggestCode;

}
