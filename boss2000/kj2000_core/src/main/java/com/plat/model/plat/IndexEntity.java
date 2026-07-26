package com.plat.model.plat;

public class IndexEntity {
	
	private static final long serialVersionUID = -847183433807918410L;
	private Integer target_id;
	private String another_name;
	private Integer parent_id;
	private String inspect_explain;
	private Integer  inspect_level;
	private Integer sort;
	private Integer inspect_guide_id;
	private String guide_content;
	private String suggest_content;
	private String improvement_program;
	
	public IndexEntity() {
		
	}
	
	public Integer getTarget_id() {
		return target_id;
	}
	public void setTarget_id(Integer target_id) {
		this.target_id = target_id;
	}
	public String getAnother_name() {
		return another_name;
	}
	public void setAnother_name(String another_name) {
		this.another_name = another_name;
	}
	public Integer getParent_id() {
		return parent_id;
	}
	public void setParent_id(Integer parent_id) {
		this.parent_id = parent_id;
	}
	public String getInspect_explain() {
		return inspect_explain;
	}
	public void setInspect_explain(String inspect_explain) {
		this.inspect_explain = inspect_explain;
	}
	public Integer getInspect_level() {
		return inspect_level;
	}
	public void setInspect_level(Integer inspect_level) {
		this.inspect_level = inspect_level;
	}
	public Integer getSort() {
		return sort;
	}
	public void setSort(Integer sort) {
		this.sort = sort;
	}
	public Integer getInspect_guide_id() {
		return inspect_guide_id;
	}
	public void setInspect_guide_id(Integer inspect_guide_id) {
		this.inspect_guide_id = inspect_guide_id;
	}
	public String getGuide_content() {
		return guide_content;
	}
	public void setGuide_content(String guide_content) {
		this.guide_content = guide_content;
	}
	public String getSuggest_content() {
		return suggest_content;
	}
	public void setSuggest_content(String suggest_content) {
		this.suggest_content = suggest_content;
	}
	public String getImprovement_program() {
		return improvement_program;
	}
	public void setImprovement_program(String improvement_program) {
		this.improvement_program = improvement_program;
	}
	
	

}
