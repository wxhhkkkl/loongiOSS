package com.plat.model.plat;

import java.io.Serializable;
import java.util.Date;

import com.plat.util.sys.SysProperty;
public class EnterpriseBrainRequest implements Serializable{
	private static final long serialVersionUID = 4287345093008969558L;
	private Integer ebq_id;
	private Integer granularity_scope;
	private String company_id;
	private String hierarchy;
	private String select_hierarchy;
	private String start_time;
	private String end_time;
	private String ne_nos;
	private String scope_type;
	private String create_by;
	private Date create_date;
	private String search_key;
	private String search_url;
	private String remark;
	public EnterpriseBrainRequest(){
		
	}
	public Integer getGranularity_scope() {
		return granularity_scope;
	}
	public void setGranularity_scope(Integer granularity_scope) {
		this.granularity_scope = granularity_scope;
	}
	public String getCompany_id() {
		return company_id;
	}
	public void setCompany_id(String company_id) {
		this.company_id = company_id;
	}
	public String getHierarchy() {
		return hierarchy;
	}
	public void setHierarchy(String hierarchy) {
		this.hierarchy = hierarchy;
	}
	public String getSelect_hierarchy() {
		return select_hierarchy;
	}
	public void setSelect_hierarchy(String select_hierarchy) {
		this.select_hierarchy = select_hierarchy;
	}
	public String getStart_time() {
		return start_time;
	}
	public void setStart_time(String start_time) {
		this.start_time = start_time;
	}
	public String getEnd_time() {
		return end_time;
	}
	public void setEnd_time(String end_time) {
		this.end_time = end_time;
	}
	public String getNe_nos() {
		return ne_nos;
	}
	public void setNe_nos(String ne_nos) {
		this.ne_nos = ne_nos;
	}
	public String getScope_type() {
		return scope_type;
	}
	public void setScope_type(String scope_type) {
		this.scope_type = scope_type;
	}
	public String getCreate_by() {
		return create_by;
	}
	public void setCreate_by(String create_by) {
		this.create_by = create_by;
	}
	public Date getCreate_date() {
		return create_date;
	}
	public void setCreate_date(Date create_date) {
		this.create_date = create_date;
	}
	
	
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getSearch_key() {
		return search_key;
	}
	public void setSearch_key(String search_key) {
		this.search_key = search_key;
		setSearch_url(SysProperty.getInstance().getValue("eb.url")+"?search_key="+search_key);
	}
	
	
	
	public String getSearch_url() {
		return search_url;
	}
	public void setSearch_url(String search_url) {
		this.search_url = search_url;
	}
	public Integer getEbq_id() {
		return ebq_id;
	}
	public void setEbq_id(Integer ebq_id) {
		this.ebq_id = ebq_id;
	}
	
	
	
	public EnterpriseBrainRequest(Integer granularity_scope,
			String company_id, String hierarchy, String select_hierarchy,
			String start_time, String end_time, String ne_nos,
			String scope_type, String create_by, Date create_date,
			String search_key) {
		super();
		this.granularity_scope = granularity_scope;
		this.company_id = company_id;
		this.hierarchy = hierarchy;
		this.select_hierarchy = select_hierarchy;
		this.start_time = start_time;
		this.end_time = end_time;
		this.ne_nos = ne_nos;
		this.scope_type = scope_type;
		this.create_by = create_by;
		this.create_date = create_date;
		this.search_key = search_key;
		this.search_url = SysProperty.getInstance().getValue("eb.url")+"?search_key="+search_key;
	}
	
	@Override
	public String toString() {
		return "EnterpriseBrainRequest [ebq_id=" + ebq_id
				+ ", granularity_scope=" + granularity_scope + ", company_id="
				+ company_id + ", hierarchy=" + hierarchy
				+ ", select_hierarchy=" + select_hierarchy + ", start_time="
				+ start_time + ", end_time=" + end_time + ", ne_nos=" + ne_nos
				+ ", scope_type=" + scope_type + ", create_by=" + create_by
				+ ", create_date=" + create_date + ", search_key=" + search_key
				+ ", search_url=" + search_url + ", remark=" + remark + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((company_id == null) ? 0 : company_id.hashCode());
		result = prime * result
				+ ((create_by == null) ? 0 : create_by.hashCode());
		result = prime * result
				+ ((create_date == null) ? 0 : create_date.hashCode());
		result = prime * result
				+ ((end_time == null) ? 0 : end_time.hashCode());
		result = prime
				* result
				+ ((granularity_scope == null) ? 0 : granularity_scope
						.hashCode());
		result = prime * result
				+ ((hierarchy == null) ? 0 : hierarchy.hashCode());
		result = prime * result + ((ne_nos == null) ? 0 : ne_nos.hashCode());
		result = prime * result
				+ ((scope_type == null) ? 0 : scope_type.hashCode());
		result = prime * result
				+ ((search_key == null) ? 0 : search_key.hashCode());
		result = prime
				* result
				+ ((select_hierarchy == null) ? 0 : select_hierarchy.hashCode());
		result = prime * result
				+ ((start_time == null) ? 0 : start_time.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EnterpriseBrainRequest other = (EnterpriseBrainRequest) obj;
		if (company_id == null) {
			if (other.company_id != null)
				return false;
		} else if (!company_id.equals(other.company_id))
			return false;
		if (create_by == null) {
			if (other.create_by != null)
				return false;
		} else if (!create_by.equals(other.create_by))
			return false;
		if (create_date == null) {
			if (other.create_date != null)
				return false;
		} else if (!create_date.equals(other.create_date))
			return false;
		if (end_time == null) {
			if (other.end_time != null)
				return false;
		} else if (!end_time.equals(other.end_time))
			return false;
		if (granularity_scope == null) {
			if (other.granularity_scope != null)
				return false;
		} else if (!granularity_scope.equals(other.granularity_scope))
			return false;
		if (hierarchy == null) {
			if (other.hierarchy != null)
				return false;
		} else if (!hierarchy.equals(other.hierarchy))
			return false;
		if (ne_nos == null) {
			if (other.ne_nos != null)
				return false;
		} else if (!ne_nos.equals(other.ne_nos))
			return false;
		if (scope_type == null) {
			if (other.scope_type != null)
				return false;
		} else if (!scope_type.equals(other.scope_type))
			return false;
		if (search_key == null) {
			if (other.search_key != null)
				return false;
		} else if (!search_key.equals(other.search_key))
			return false;
		if (select_hierarchy == null) {
			if (other.select_hierarchy != null)
				return false;
		} else if (!select_hierarchy.equals(other.select_hierarchy))
			return false;
		if (start_time == null) {
			if (other.start_time != null)
				return false;
		} else if (!start_time.equals(other.start_time))
			return false;
		return true;
	}
	
	
}
