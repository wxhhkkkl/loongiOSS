package com.plat.model.plat;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("Promotion")
public class Promotion {

	private Long voucherId;

    private Long customerId;

    private Integer activityId;

    private Integer activityRuleId;

    private Long sendOrderId;

    private Date createDate;

    private Date startDate;

    private Date endDate;

    private Byte discountType;

    private BigDecimal discountNum;

    private String discountName;

    private Integer validDuration;

    private Integer company1Id;

    private Integer companyId;

    private Integer neId;

    private String hierarchy;

    private Long useOrderId;

    private BigDecimal offPrice;

    private Byte useStatus;

    private Date useDate;

    private String imgurl;

    private String remark;

	@Override
	public String toString() {
		return "Promotion [voucherId=" + voucherId + ", customerId=" + customerId + ", activityId=" + activityId
				+ ", activityRuleId=" + activityRuleId + ", sendOrderId=" + sendOrderId + ", createDate=" + createDate
				+ ", startDate=" + startDate + ", endDate=" + endDate + ", discountType=" + discountType
				+ ", discountNum=" + discountNum + ", discountName=" + discountName + ", validDuration=" + validDuration
				+ ", company1Id=" + company1Id + ", companyId=" + companyId + ", neId=" + neId + ", hierarchy="
				+ hierarchy + ", useOrderId=" + useOrderId + ", offPrice=" + offPrice + ", useStatus=" + useStatus
				+ ", useDate=" + useDate + ", imgurl=" + imgurl + ", remark=" + remark + "]";
	}

	public Long getVoucherId() {
		return voucherId;
	}

	public void setVoucherId(Long voucherId) {
		this.voucherId = voucherId;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public Integer getActivityId() {
		return activityId;
	}

	public void setActivityId(Integer activityId) {
		this.activityId = activityId;
	}

	public Integer getActivityRuleId() {
		return activityRuleId;
	}

	public void setActivityRuleId(Integer activityRuleId) {
		this.activityRuleId = activityRuleId;
	}

	public Long getSendOrderId() {
		return sendOrderId;
	}

	public void setSendOrderId(Long sendOrderId) {
		this.sendOrderId = sendOrderId;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Byte getDiscountType() {
		return discountType;
	}

	public void setDiscountType(Byte discountType) {
		this.discountType = discountType;
	}

	public BigDecimal getDiscountNum() {
		return discountNum;
	}

	public void setDiscountNum(BigDecimal discountNum) {
		this.discountNum = discountNum;
	}

	public String getDiscountName() {
		return discountName;
	}

	public void setDiscountName(String discountName) {
		this.discountName = discountName;
	}

	public Integer getValidDuration() {
		return validDuration;
	}

	public void setValidDuration(Integer validDuration) {
		this.validDuration = validDuration;
	}

	public Integer getCompany1Id() {
		return company1Id;
	}

	public void setCompany1Id(Integer company1Id) {
		this.company1Id = company1Id;
	}

	public Integer getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Integer companyId) {
		this.companyId = companyId;
	}

	public Integer getNeId() {
		return neId;
	}

	public void setNeId(Integer neId) {
		this.neId = neId;
	}

	public String getHierarchy() {
		return hierarchy;
	}

	public void setHierarchy(String hierarchy) {
		this.hierarchy = hierarchy;
	}

	public Long getUseOrderId() {
		return useOrderId;
	}

	public void setUseOrderId(Long useOrderId) {
		this.useOrderId = useOrderId;
	}

	public BigDecimal getOffPrice() {
		return offPrice;
	}

	public void setOffPrice(BigDecimal offPrice) {
		this.offPrice = offPrice;
	}

	public Byte getUseStatus() {
		return useStatus;
	}

	public void setUseStatus(Byte useStatus) {
		this.useStatus = useStatus;
	}

	public Date getUseDate() {
		return useDate;
	}

	public void setUseDate(Date useDate) {
		this.useDate = useDate;
	}

	public String getImgurl() {
		return imgurl;
	}

	public void setImgurl(String imgurl) {
		this.imgurl = imgurl;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Promotion(Long voucherId, Long customerId, Integer activityId, Integer activityRuleId, Long sendOrderId,
			Date createDate, Date startDate, Date endDate, Byte discountType, BigDecimal discountNum,
			String discountName, Integer validDuration, Integer company1Id, Integer companyId, Integer neId,
			String hierarchy, Long useOrderId, BigDecimal offPrice, Byte useStatus, Date useDate, String imgurl,
			String remark) {
		super();
		this.voucherId = voucherId;
		this.customerId = customerId;
		this.activityId = activityId;
		this.activityRuleId = activityRuleId;
		this.sendOrderId = sendOrderId;
		this.createDate = createDate;
		this.startDate = startDate;
		this.endDate = endDate;
		this.discountType = discountType;
		this.discountNum = discountNum;
		this.discountName = discountName;
		this.validDuration = validDuration;
		this.company1Id = company1Id;
		this.companyId = companyId;
		this.neId = neId;
		this.hierarchy = hierarchy;
		this.useOrderId = useOrderId;
		this.offPrice = offPrice;
		this.useStatus = useStatus;
		this.useDate = useDate;
		this.imgurl = imgurl;
		this.remark = remark;
	}

	public Promotion() {
	}
    
    

}
