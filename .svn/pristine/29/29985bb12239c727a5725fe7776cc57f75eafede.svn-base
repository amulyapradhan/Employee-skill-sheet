package com.indosakura.employeeskillsheet.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "client_master")
public class ClientMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "client_name", length = 50)
	private String clientname;

	@Column(name = "Industry_Business", nullable = false, length = 30)
	private String industry_business;

	@Column(name = "location", nullable = false, length = 15)
	private String location;

	@Column(name = "status", nullable = false, length = 1)
	private Integer Status = 0;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getClientname() {
		return clientname;
	}

	public void setClientname(String clientname) {
		this.clientname = clientname;
	}

	public String getIndustry_business() {
		return industry_business;
	}

	public void setIndustry_business(String industry_business) {
		this.industry_business = industry_business;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Integer getStatus() {
		return Status;
	}

	public void setStatus(Integer status) {
		Status = status;
	}


}