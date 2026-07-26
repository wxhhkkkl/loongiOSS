package com.plat.model.plat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class InspectResultThirdView implements Serializable {
	 private Integer resultSecondId;
	 private Integer resultFirstId;
	 private Integer targetId;
	 private Integer score;
	 private Integer sort;
	 private String targetSecondName;
	 private Date inspectDate;
	 private String inspectDateStr;	/*日期字符串*/
	 private List<InspectResultThirdView> thirdItems = new ArrayList<InspectResultThirdView>();
	public Integer getResultSecondId() {
		return resultSecondId;
	}
	public void setResultSecondId(Integer resultSecondId) {
		this.resultSecondId = resultSecondId;
	}
	public Integer getResultFirstId() {
		return resultFirstId;
	}
	public void setResultFirstId(Integer resultFirstId) {
		this.resultFirstId = resultFirstId;
	}
	public Integer getTargetId() {
		return targetId;
	}
	public void setTargetId(Integer targetId) {
		this.targetId = targetId;
	}
	public Integer getScore() {
		return score;
	}
	public void setScore(Integer score) {
		this.score = score;
	}
	public Integer getSort() {
		return sort;
	}
	public void setSort(Integer sort) {
		this.sort = sort;
	}
	public String getTargetSecondName() {
		return targetSecondName;
	}
	public void setTargetSecondName(String targetSecondName) {
		this.targetSecondName = targetSecondName;
	}
	public Date getInspectDate() {
		return inspectDate;
	}
	public void setInspectDate(Date inspectDate) {
		this.inspectDate = inspectDate;
	}
	public String getInspectDateStr() {
		return inspectDateStr;
	}
	public void setInspectDateStr(String inspectDateStr) {
		this.inspectDateStr = inspectDateStr;
	}
	public List<InspectResultThirdView> getThirdItems() {
		return thirdItems;
	}
	public void setThirdItems(List<InspectResultThirdView> thirdItems) {
		this.thirdItems = thirdItems;
	}
	public InspectResultThirdView(Integer resultSecondId, Integer resultFirstId, Integer targetId, Integer score,
			Integer sort, String targetSecondName, Date inspectDate, String inspectDateStr,
			List<InspectResultThirdView> thirdItems) {
		super();
		this.resultSecondId = resultSecondId;
		this.resultFirstId = resultFirstId;
		this.targetId = targetId;
		this.score = score;
		this.sort = sort;
		this.targetSecondName = targetSecondName;
		this.inspectDate = inspectDate;
		this.inspectDateStr = inspectDateStr;
		this.thirdItems = thirdItems;
	}
	public InspectResultThirdView() {
		super();
	}
	@Override
	public String toString() {
		return "InspectResultThirdView [resultSecondId=" + resultSecondId + ", resultFirstId=" + resultFirstId
				+ ", targetId=" + targetId + ", score=" + score + ", sort=" + sort + ", targetSecondName="
				+ targetSecondName + ", inspectDate=" + inspectDate + ", inspectDateStr=" + inspectDateStr
				+ ", thirdItems=" + thirdItems + "]";
	}
	
	 
	 
}
