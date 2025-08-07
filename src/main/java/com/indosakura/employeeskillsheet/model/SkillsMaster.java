package com.indosakura.employeeskillsheet.model;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "skills_master")
public class SkillsMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY) 
    @JoinColumn(name = "employee_ID", referencedColumnName = "id",updatable = false,insertable = false)
	private EmployeeMaster employee;
	
    @Column(name = "employee_ID")
	private Long employeeId;

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	@ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY) 
	@JoinColumn(name = "outer_Employee_ID", referencedColumnName = "outer_Employee_ID")
	private OuterEmployeeMaster outeremp;

	@Column(name = "language_Type", length = 30)
	private String languageType;

	@Column(name = "speaking", length = 1)
	private Integer speaking;

	@Column(name = "reading", length = 1)
	private Integer reading;

	@Column(name = "writing", length = 1)
	private Integer writing;

	@Column(name = "degree_Certification", length = 15)
	private String degreeCertification;

	@Column(name = "year_Of_Passing")
//	@CreationTimestamp
//	@Temporal(TemporalType.TIMESTAMP)
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date yearOfpassing;

	@Column(name = "tech_Type")
	private String techType;

	@Column(name = "tech_Skill_Name", length = 25)
	private String techSkillName;

	@Column(name = "tech_Level")
	private String techLevel;

	@Column(name = "tech_Experience", length = 15)
	private String techExperienece;

	@Column(name = "tech_Degree", length = 15)
	private String techDegree;

	@Column(name = "tech_Year_Of_Passing")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date techYearOfpassing;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EmployeeMaster getEmployee() {
		return employee;
	}

	public void setEmployee(EmployeeMaster employee) {
		this.employee = employee;
	}

	public String getLanguageType() {
		return languageType;
	}

	public void setLanguageType(String languageType) {
		this.languageType = languageType;
	}

	public Integer getSpeaking() {
		return speaking;
	}

	public void setSpeaking(Integer speaking) {
		this.speaking = speaking;
	}

	public Integer getReading() {
		return reading;
	}

	public void setReading(Integer reading) {
		this.reading = reading;
	}

	public Integer getWriting() {
		return writing;
	}

	public void setWriting(Integer writing) {
		this.writing = writing;
	}

	public String getDegreeCertification() {
		return degreeCertification;
	}

	public void setDegreeCertification(String degreeCertification) {
		this.degreeCertification = degreeCertification;
	}

	public Date getYearOfpassing() {
		return yearOfpassing;
	}

	public void setYearOfpassing(Date yearOfpassing) {
		this.yearOfpassing = yearOfpassing;
	}

	public String getTechType() {
		return techType;
	}

	public void setTechType(String techType) {
		this.techType = techType;
	}

	public String getTechSkillName() {
		return techSkillName;
	}

	public void setTechSkillName(String techSkillName) {
		this.techSkillName = techSkillName;
	}

	public String getTechLevel() {
		return techLevel;
	}

	public void setTechLevel(String skillsLevel) {
		this.techLevel = skillsLevel;
	}

	public String getTechExperienece() {
		return techExperienece;
	}

	public void setTechExperienece(String techExperienece) {
		this.techExperienece = techExperienece;
	}

	public String getTechDegree() {
		return techDegree;
	}

	public void setTechDegree(String techDegree) {
		this.techDegree = techDegree;
	}

	public Date getTechYearOfpassing() {
		return techYearOfpassing;
	}

	public void setTechYearOfpassing(Date techYearOfpassing) {
		this.techYearOfpassing = techYearOfpassing;
	}

	public OuterEmployeeMaster getOuteremp() {
		return outeremp;
	}

	public void setOuteremp(OuterEmployeeMaster outeremp) {
		this.outeremp = outeremp;
	}

	
	

}
