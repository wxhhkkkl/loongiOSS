package com.plat.model.plat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class InspectResultFirstView implements Serializable {
	
	private Integer resultFirstId;
	private String targetFirstName;
	private Integer targetId;
	private Integer score;
	private Integer sort;
	private List<InspectResultSecondView> secondItems = new ArrayList<InspectResultSecondView>();
	@Override
	public String toString() {
		return "InspectResultFirstView [resultFirstId=" + resultFirstId + ", targetFirstName=" + targetFirstName
				+ ", targetId=" + targetId + ", score=" + score + ", sort=" + sort + ", secondItems=" + secondItems
				+ "]";
	}
	public InspectResultFirstView() {
		super();
	}
	public InspectResultFirstView(Integer resultFirstId, String targetFirstName, Integer targetId, Integer score,
			Integer sort, List<InspectResultSecondView> secondItems) {
		super();
		this.resultFirstId = resultFirstId;
		this.targetFirstName = targetFirstName;
		this.targetId = targetId;
		this.score = score;
		this.sort = sort;
		this.secondItems = secondItems;
	}
	public Integer getResultFirstId() {
		return resultFirstId;
	}
	public void setResultFirstId(Integer resultFirstId) {
		this.resultFirstId = resultFirstId;
	}
	public String getTargetFirstName() {
		return targetFirstName;
	}
	public void setTargetFirstName(String targetFirstName) {
		this.targetFirstName = targetFirstName;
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
	public List<InspectResultSecondView> getSecondItems() {
		return secondItems;
	}
	public void setSecondItems(List<InspectResultSecondView> secondItems) {
		this.secondItems = secondItems;
	}
	
	
	
}
