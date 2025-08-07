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
@Table(name = "work_history_master")
public class WorkHistoryMaster {

	public ClientMaster getClient() {
		return client;
	}

	public void setClient(ClientMaster client) {
		this.client = client;
	}

	public Integer getClientId() {
		return clientId;
	}

	public void setClientId(Integer clientId) {
		this.clientId = clientId;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "employee_ID", referencedColumnName = "id", updatable = false, insertable = false)
	private EmployeeMaster employee;

	@Column(name = "employee_ID")
	private Long employeeId;

	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "outer_Employee_ID", referencedColumnName = "outer_Employee_ID")
	private OuterEmployeeMaster outeremp;

	@Column(name = "institute_Name", length = 50)
	private String instituteName;

	@Column(name = "major", length = 50)
	private String major;

	@Column(name = "year_Of_Passing")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date yearOfPassing;

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	@Column(name = "company_Name", length = 50)
	private String companyName;

	@Column(name = "past_Company_Name", length = 50)
	private String pastCompanyName;

	@Column(name = "past_Department", length = 50)
	private String pastDepartment;

	@Column(name = "past_Designation", length = 50)
	private String pastDesignation;

	@Column(name = "past_Date_Of_Joining")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date pastDateOfJoining;

	@Column(name = "past_Release_Date")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date pastReleaseDate;

	@Column(name = "profile_Summery", length = 1000)
	private String profileSummery;

	@Column(name = "project_Name", length = 50)
	private String projectName;

	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "client_Id", referencedColumnName = "id", updatable = false, insertable = false)
	private ClientMaster client;

	@Column(name = "client_Id")
	private Integer clientId;

	@Column(name = "industry", length = 50)
	private String industry;

	@Column(name = "sales_Manager_Id", length = 12)
	private Integer salesManagerId;

	@Column(name = "project_Time_From")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	private Date projectTimeFrom;

	@Column(name = "project_Time_From", insertable = false, updatable = false)
	private String projectTimeFrom1;

	public String getProjectTimeFrom1() {
		return projectTimeFrom1;
	}

	public void setProjectTimeFrom1(String projectTimeFrom1) {
		this.projectTimeFrom1 = projectTimeFrom1;
	}

	@Column(name = "project_Time_To")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	private Date projectTimeTo;

	@Column(name = "project_Time_To", insertable = false, updatable = false)
	private String projectTimeTo1;

	public String getProjectTimeTo1() {
		return projectTimeTo1;
	}

	public void setProjectTimeTo1(String projectTimeTo1) {
		this.projectTimeTo1 = projectTimeTo1;
	}

	@Column(name = "role", length = 50)
	private String role;
	@Column(name = "degree", length = 50)
	private String degree;

	@Column(name = "number_Of_People", length = 10)
	private Integer numberOfPeople;

	@Column(name = "work_Place", length = 30)
	private String workPlace;

	@Column(name = "project_Detail", length = 500)
	private String projectDetail;

	@Column(name = "technical_Description", length = 500)
	private String technicalDescription;

	@Column(name = "client_Name", length = 50)
	private String clientName;
	
	
	private String checkForClient;

	public String getCheckForClient() {
		return checkForClient;
	}

	public void setCheckForClient(String checkForClient) {
		this.checkForClient = checkForClient;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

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

	public OuterEmployeeMaster getOuteremp() {
		return outeremp;
	}

	public void setOuteremp(OuterEmployeeMaster outeremp) {
		this.outeremp = outeremp;
	}

	public String getInstituteName() {
		return instituteName;
	}

	public void setInstituteName(String instituteName) {
		this.instituteName = instituteName;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public Date getYearOfPassing() {
		return yearOfPassing;
	}

	public void setYearOfPassing(Date yearOfPassing) {
		this.yearOfPassing = yearOfPassing;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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

	public String getProfileSummery() {
		return profileSummery;
	}

	public void setProfileSummery(String profileSummery) {
		this.profileSummery = profileSummery;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public Integer getSalesManagerId() {
		return salesManagerId;
	}

	public void setSalesManagerId(Integer salesManagerId) {
		this.salesManagerId = salesManagerId;
	}

	public Date getProjectTimeFrom() {
		return projectTimeFrom;
	}

	public void setProjectTimeFrom(Date projectTimeFrom) {
		this.projectTimeFrom = projectTimeFrom;
	}

	public Date getProjectTimeTo() {
		return projectTimeTo;
	}

	public void setProjectTimeTo(Date projectTimeTo) {
		this.projectTimeTo = projectTimeTo;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Integer getNumberOfPeople() {
		return numberOfPeople;
	}

	public void setNumberOfPeople(Integer numberOfPeople) {
		this.numberOfPeople = numberOfPeople;
	}

	public String getWorkPlace() {
		return workPlace;
	}

	public void setWorkPlace(String workPlace) {
		this.workPlace = workPlace;
	}

	public String getProjectDetail() {
		return projectDetail;
	}

	public void setProjectDetail(String projectDetail) {
		this.projectDetail = projectDetail;
	}

	public String getTechnicalDescription() {
		return technicalDescription;
	}

	public void setTechnicalDescription(String technicalDescription) {
		this.technicalDescription = technicalDescription;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

}
