package com.indosakura.employeeskillsheet.model;

import java.time.LocalDate;
import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

public class ProjectExpForUpdate {
	
	private Long id;
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	private String projectName;

	private String clientName;

	private String industry;

	private String salesManager;
	
	private Boolean flageCheck;
	
	private Integer checkForUpdate;

	public Integer getCheckForUpdate() {
		return checkForUpdate;
	}

	public void setCheckForUpdate(Integer checkForUpdate) {
		this.checkForUpdate = checkForUpdate;
	}

	public Boolean getFlageCheck() {
		return flageCheck;
	}

	public void setFlageCheck(Boolean flageCheck) {
		this.flageCheck = flageCheck;
	}

	private String salesManagerId;

	public String getSalesManagerId() {
		return salesManagerId;
	}

	public void setSalesManagerId(String salesManagerId) {
		this.salesManagerId = salesManagerId;
	}
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	private Date startTimePeriod;



	public Date getStartTimePeriod() {
		return startTimePeriod;
	}

	public void setStartTimePeriod(Date startTimePeriod) {
		this.startTimePeriod = startTimePeriod;
	}

	public Date getEndTimePeriod() {
		return endTimePeriod;
	}

	public void setEndTimePeriod(Date endTimePeriod) {
		this.endTimePeriod = endTimePeriod;
	}

	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	private Date endTimePeriod;


	private String role;

	private String noOfPeople;

	private String workplace;

	private String projectDetails;

	private String techDesc;

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public String getSalesManager() {
		return salesManager;
	}

	public void setSalesManager(String salesManager) {
		this.salesManager = salesManager;
	}


	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getNoOfPeople() {
		return noOfPeople;
	}

	public void setNoOfPeople(String noOfPeople) {
		this.noOfPeople = noOfPeople;
	}

	public String getWorkplace() {
		return workplace;
	}

	public void setWorkplace(String workplace) {
		this.workplace = workplace;
	}

	public String getProjectDetails() {
		return projectDetails;
	}

	public void setProjectDetails(String projectDetails) {
		this.projectDetails = projectDetails;
	}

	public String getTechDesc() {
		return techDesc;
	}

	public void setTechDesc(String techDesc) {
		this.techDesc = techDesc;
	}


}
