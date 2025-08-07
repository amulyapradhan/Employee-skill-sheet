package com.indosakura.employeeskillsheet.model;

import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

public class TechnicalSkillForUpdate {
	
    private String type;
    
    private Long id;
	
	private String skillName;
	
	private String level;
	
	private String experience;
	
	private String cert;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	public Date yearOfPassingTech;
	


	public Date getYearOfPassingTech() {
		return yearOfPassingTech;
	}

	public void setYearOfPassingTech(Date yearOfPassingTech) {
		this.yearOfPassingTech = yearOfPassingTech;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public String getCert() {
		return cert;
	}

	public void setCert(String cert) {
		this.cert = cert;
	}




}
