package com.plat.model.plat;

import java.io.Serializable;
import java.util.Date;

public class InspectResultSecondView implements Serializable {
	
	private Long resultThirdId;
	private String targetThirdName;
	private Integer resultSecondId;
	private Integer targetId;
	private Integer score;
	private Integer sort;
	private Integer abnormalLevel;
	private Integer inspectStandard;
	private Date inspectDate;
	private String inspectDateStr;	/*日期字符串*/
	public Long getResultThirdId() {
		return resultThirdId;
	}
	public void setResultThirdId(Long resultThirdId) {
		this.resultThirdId = resultThirdId;
	}
	public String getTargetThirdName() {
		return targetThirdName;
	}
	public void setTargetThirdName(String targetThirdName) {
		this.targetThirdName = targetThirdName;
	}
	public Integer getResultSecondId() {
		return resultSecondId;
	}
	public void setResultSecondId(Integer resultSecondId) {
		this.resultSecondId = resultSecondId;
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
	public Integer getAbnormalLevel() {
		return abnormalLevel;
	}
	public void setAbnormalLevel(Integer abnormalLevel) {
		this.abnormalLevel = abnormalLevel;
	}
	public Integer getInspectStandard() {
		return inspectStandard;
	}
	public void setInspectStandard(Integer inspectStandard) {
		this.inspectStandard = inspectStandard;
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
	public InspectResultSecondView(Long resultThirdId, String targetThirdName, Integer resultSecondId, Integer targetId,
			Integer score, Integer sort, Integer abnormalLevel, Integer inspectStandard, Date inspectDate,
			String inspectDateStr) {
		super();
		this.resultThirdId = resultThirdId;
		this.targetThirdName = targetThirdName;
		this.resultSecondId = resultSecondId;
		this.targetId = targetId;
		this.score = score;
		this.sort = sort;
		this.abnormalLevel = abnormalLevel;
		this.inspectStandard = inspectStandard;
		this.inspectDate = inspectDate;
		this.inspectDateStr = inspectDateStr;
	}
	public InspectResultSecondView() {
		super();
	}
	@Override
	public String toString() {
		return "InspectResultSecondView [resultThirdId=" + resultThirdId + ", targetThirdName=" + targetThirdName
				+ ", resultSecondId=" + resultSecondId + ", targetId=" + targetId + ", score=" + score + ", sort="
				+ sort + ", abnormalLevel=" + abnormalLevel + ", inspectStandard=" + inspectStandard
				+ ", inspectDateStr=" + inspectDateStr + "]";
	}
	
	
}
