package com.indosakura.employeeskillsheet.model;

import java.time.LocalDate;
import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

public class ProjectExpForView {

	private String id;
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	private String projectName;

	private String clientName;
	private String clientId;

	private String industry;

	private String salesManager;
	private String salesManagerId;

	private LocalDate startTimePeriod;
	
	private Boolean flageCheck;
	
	public Boolean getFlageCheck() {
		return flageCheck;
	}

	public void setFlageCheck(Boolean flageCheck) {
		this.flageCheck = flageCheck;
	}

	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	private Date startTimePeriodString;
	private String startTimePeriodString1;
	private LocalDate endTimePeriod;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	private Date endTimePeriodString;
	private String endTimePeriodString1;
	public String getStartTimePeriodString1() {
		return startTimePeriodString1;
	}

	public void setStartTimePeriodString1(String startTimePeriodString1) {
		this.startTimePeriodString1 = startTimePeriodString1;
	}

	public String getEndTimePeriodString1() {
		return endTimePeriodString1;
	}

	public void setEndTimePeriodString1(String endTimePeriodString1) {
		this.endTimePeriodString1 = endTimePeriodString1;
	}

	private String role;

	private String noOfPeople;

	private String workplace;



	public Date getStartTimePeriodString() {
		return startTimePeriodString;
	}

	public void setStartTimePeriodString(Date startTimePeriodString) {
		this.startTimePeriodString = startTimePeriodString;
	}

	public Date getEndTimePeriodString() {
		return endTimePeriodString;
	}

	public void setEndTimePeriodString(Date endTimePeriodString) {
		this.endTimePeriodString = endTimePeriodString;
	}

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

	public LocalDate getStartTimePeriod() {
		return startTimePeriod;
	}

	public void setStartTimePeriod(LocalDate startTimePeriod) {
		this.startTimePeriod = startTimePeriod;
	}

	public LocalDate getEndTimePeriod() {
		return endTimePeriod;
	}

	public void setEndTimePeriod(LocalDate endTimePeriod) {
		this.endTimePeriod = endTimePeriod;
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

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getSalesManagerId() {
		return salesManagerId;
	}

	public void setSalesManagerId(String salesManagerId) {
		this.salesManagerId = salesManagerId;
	}

}
