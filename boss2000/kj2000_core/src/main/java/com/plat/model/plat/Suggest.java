package com.plat.model.plat;

public class Suggest {
	
	private static final long serialVersionUID = -847183433807918410L;
    private Long indexTypeId;

    private String simpleDescription;

    private String expression;

    private String indexName;

    private String indexCode;

    private Integer indexType;

    private String personality;

    private String proposal;

    private Integer status;
    
    public Suggest(){
    	
    }

	public Long getIndexTypeId() {
		return indexTypeId;
	}

	public void setIndexTypeId(Long indexTypeId) {
		this.indexTypeId = indexTypeId;
	}

	public String getSimpleDescription() {
		return simpleDescription;
	}

	public void setSimpleDescription(String simpleDescription) {
		this.simpleDescription = simpleDescription;
	}

	public String getExpression() {
		return expression;
	}

	public void setExpression(String expression) {
		this.expression = expression;
	}

	public String getIndexName() {
		return indexName;
	}

	public void setIndexName(String indexName) {
		this.indexName = indexName;
	}

	public String getIndexCode() {
		return indexCode;
	}

	public void setIndexCode(String indexCode) {
		this.indexCode = indexCode;
	}

	public Integer getIndexType() {
		return indexType;
	}

	public void setIndexType(Integer indexType) {
		this.indexType = indexType;
	}

	public String getPersonality() {
		return personality;
	}

	public void setPersonality(String personality) {
		this.personality = personality;
	}

	public String getProposal() {
		return proposal;
	}

	public void setProposal(String proposal) {
		this.proposal = proposal;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}
    
    

}
