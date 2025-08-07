package com.indosakura.employeeskillsheet.model;

import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

public class PastEmployeerForUpdate {
	
	public Long id;
	
	public String pastCompanyName;
	
	public String pastDepartment;
	
	public String pastDesignation;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	public Date pastDateOfJoining;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	public Date pastReleaseDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPastCompanyName() {
		return pastCompanyName;
	}

	public void setPastCompanyName(String pastCompanyName) {
		this.pastCompanyName = pastCompanyName;
	}

	public String getPastDepartment() {
		return pastDepartment;
	}

	public void setPastDepartment(String pastDepartment) {
		this.pastDepartment = pastDepartment;
	}

	public String getPastDesignation() {
		return pastDesignation;
	}

	public void setPastDesignation(String pastDesignation) {
		this.pastDesignation = pastDesignation;
	}

	public Date getPastDateOfJoining() {
		return pastDateOfJoining;
	}

	public void setPastDateOfJoining(Date pastDateOfJoining) {
		this.pastDateOfJoining = pastDateOfJoining;
	}

	public Date getPastReleaseDate() {
		return pastReleaseDate;
	}

	public void setPastReleaseDate(Date pastReleaseDate) {
		this.pastReleaseDate = pastReleaseDate;
	}
	
	

}
