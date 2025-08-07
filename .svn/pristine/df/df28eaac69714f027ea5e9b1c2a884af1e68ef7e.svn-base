package com.indosakura.employeeskillsheet.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "employee_master")
public class EmployeeMaster implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	
	@Column(name = "employee_ID",  length = 12 ,unique = true )
	private String emp_id;
	
	@OneToOne(cascade = CascadeType.ALL,fetch=FetchType.LAZY)
	@JoinColumn(name = "outer_Employee_ID", referencedColumnName = "outer_Employee_ID")
	private OuterEmployeeMaster outeremp;
	@Column(name = "currentCompany", length = 30)
	private String currentCompany;
	public String getCurrentCompany() {
		return currentCompany;
	}

	public void setCurrentCompany(String currentCompany) {
		this.currentCompany = currentCompany;
	}

	@Column(name = "first_name", length = 30)
	private String firstName;
	
	@Column(name = "middle_name", length = 30)
	private String middleName;
	
	@Column(name = "last_name", length = 30)
	private String lastName;

	@Column(name = "password", nullable = false, length = 25)
	private String password;

	@Column(name = "gender", length = 10)
	private String gender;
	
	@Column(name = "dob")
	//@CreationTimestamp
	//@Temporal(TemporalType.TIMESTAMP)
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date dob;
	
	@Column(name = "marital_status", length = 10)
	private String maritalStatus;
	
	
	@Column(name = "mobile_number", length = 10)
	private String mobileNumber;
	
	@Column(name = "pan_Card_No", length = 10)
	private String panCardNo;
	
	public String getPanCardNo() {
		return panCardNo;
	}

	public void setPanCardNo(String panCardNo) {
		this.panCardNo = panCardNo;
	}
	
	@Column(name = "skype_id", length = 40)
	private String skypeId;

	public String getSkypeId() {
		return skypeId;
	}

	public void setSkypeId(String skypeId) {
		this.skypeId = skypeId;
	}

	@Column(name = "email_id")
	private String emailId;
	
	@Column(name = "personal_email_id")
	private String personalEmailId;
	
	@Column(name = "city", length = 30)
	private String city;
	
	@Column(name = "address")
	private String address;
	
	public String getPersonalEmailId() {
		return personalEmailId;
	}

	public void setPersonalEmailId(String personalEmailId) {
		this.personalEmailId = personalEmailId;
	}

	@Column(name = "postal_code", length = 7)
	private Integer postalCode;

	@Column(name = "qualification", length = 30)
	private String qualification;
	
	@Column(name = "current_experience", length = 15)
	private String current_experience;
	
	@Column(name = "joining_date")
	//@CreationTimestamp
	//@Temporal(TemporalType.TIMESTAMP)
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date joiningDate;

	@Column(name = "release_date")
	//@CreationTimestamp
	//@Temporal(TemporalType.TIMESTAMP)
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date releaseDate;
	
	@Column(name = "employee_type")
	private String employeeType;
	
	@Column(name = "employee_role")
	private String employeeRole;
	
	@Column(name = "isworking", length = 1)
	private int isWorking;
	
	@Column(name = "department", length = 30)
	private String department;
	
	@Lob
	@Column(name = "profile_pic")
	private byte[] profilePicPath;
	
	@Column(name = "profile_pic_name")
	private String filename;
	
	@Column(name = "profile_pic_type")
    private String contentType;
	
	@Column(name = "created_by")
	private String createdBy;
	
	@Column(name = "created_date")
	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	protected Date createdDate;
	
	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}

	public void setProfilePicPath(byte[] profilePicPath) {
		this.profilePicPath = profilePicPath;
	}

	public byte[] getProfilePicPath() {
		return profilePicPath;
	}

	@Column(name = "deleted_date")
	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	protected Date deletedDate;
	
	@Column(name = "updated_by")
	private String updatedBy;
	
	@Column(name = "updated_date")
	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	protected Date updatedDate;
	
	@Column(name = "state", length = 15)
	private String state;
	
	@Column(name = "nearest_Station", length = 30)
	private String nearestStation;
	
	@Column(name = "country", length = 15)
	private String country;
	
	@Column(name = "nationality", length = 15)
	private String nationality;
	
	@Column(name = "age", length = 15)
	private Integer age;
	
	@Column(name = "in_Japan", length = 15)
	private String inJapan;
	
	@Column(name = "available_From")
	//@CreationTimestamp
	//@Temporal(TemporalType.TIMESTAMP)
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date availableFrom;  
	
	@Column(name = "is_Outer_Employee", length = 1)
	private String isOuterEmployee;
	
	@Column(name = "current_visa_status", length = 30)
	private String currentVisaStatus;
	
	@Column(name = "visa_type", length = 30)
	private String visaType;
	
	@Column(name = "visa_Expiry")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date visaExpiry;
	
	public Date getVisaExpiry() {
		return visaExpiry;
	}

	public void setVisaExpiry(Date visaExpiry) {
		this.visaExpiry = visaExpiry;
	}

	@Column(name = "visa_valid_from")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date visaValidFrom;  
	
	@Column(name = "visa_valid_to")
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy/MM/dd")
	protected Date visaValidTo;
	
	@Column(name = "fullName_furigana")
	private String fullNameFurigana;

	public String getFullNameFurigana() {
		return fullNameFurigana;
	}

	public void setFullNameFurigana(String fullNameFurigana) {
		this.fullNameFurigana = fullNameFurigana;
	}

	@OneToMany(mappedBy="employee", cascade = CascadeType.ALL,fetch=FetchType.LAZY)
	private List<SkillsMaster> skillsMaster;
	
	
	public List<SkillsMaster> getSkillsMaster() {
		return skillsMaster;
	}

	public void setSkillsMaster(List<SkillsMaster> skillsMaster) {
		this.skillsMaster = skillsMaster;
	}
	
	@OneToMany(mappedBy="employee" , cascade = CascadeType.ALL,fetch=FetchType.LAZY)
	private List<WorkHistoryMaster> workHistoryMaster;
	
	

	public List<WorkHistoryMaster> getWorkHistoryMaster() {
		return workHistoryMaster;
	}

	public void setWorkHistoryMaster(List<WorkHistoryMaster> workHistoryMaster) {
		this.workHistoryMaster = workHistoryMaster;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(Integer postalCode) {
		this.postalCode = postalCode;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getCurrent_experience() {
		return current_experience;
	}

	public void setCurrent_experience(String current_experience) {
		this.current_experience = current_experience;
	}

	public Date getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}

	public int getIsWorking() {
		return isWorking;
	}

	public void setIsWorking(int isWorking) {
		this.isWorking = isWorking;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	
	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getDeletedDate() {
		return deletedDate;
	}

	public void setDeletedDate(Date deletedDate) {
		this.deletedDate = deletedDate;
	}

	

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public Date getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(Date joiningDate) {
		this.joiningDate = joiningDate;
	}

	public String getEmployeeType() {
		return employeeType;
	}

	public void setEmployeeType(String employeeType) {
		this.employeeType = employeeType;
	}

	public String getEmployeeRole() {
		return employeeRole;
	}

	public void setEmployeeRole(String employeeRole) {
		this.employeeRole = employeeRole;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getNearestStation() {
		return nearestStation;
	}

	public void setNearestStation(String nearestStation) {
		this.nearestStation = nearestStation;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	
	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getInJapan() {
		return inJapan; 
	}

	public void setInJapan(String inJapan) {
		this.inJapan = inJapan;
	}

	public Date getAvailableFrom() {
		return availableFrom;
	}

	public void setAvailableFrom(Date availableFrom) {
		this.availableFrom = availableFrom;
	}

	

	public OuterEmployeeMaster getOuteremp() {
		return outeremp;
	}

	public void setOuteremp(OuterEmployeeMaster outeremp) {
		this.outeremp = outeremp;
	}

	public String getIsOuterEmployee() {
		return isOuterEmployee;
	}

	public void setIsOuterEmployee(String isOuterEmployee) {
		this.isOuterEmployee = isOuterEmployee;
	}

	public String getCurrentVisaStatus() {
		return currentVisaStatus;
	}

	public void setCurrentVisaStatus(String currentVisaStatus) {
		this.currentVisaStatus = currentVisaStatus;
	}

	public String getVisaType() {
		return visaType;
	}

	public void setVisaType(String visaType) {
		this.visaType = visaType;
	}

	public Date getVisaValidFrom() {
		return visaValidFrom;
	}

	public void setVisaValidFrom(Date visaValidFrom) {
		this.visaValidFrom = visaValidFrom;
	}

	public Date getVisaValidTo() {
		return visaValidTo;
	}

	public void setVisaValidTo(Date visaValidTo) {
		this.visaValidTo = visaValidTo;
	}

	
	
}
