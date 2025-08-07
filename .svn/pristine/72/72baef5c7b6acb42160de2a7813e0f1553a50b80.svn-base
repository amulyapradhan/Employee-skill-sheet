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
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;


	@Entity
	@Table(name = "outer_employee_master")
	public class OuterEmployeeMaster implements Serializable {

		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		@Id
		@Column(name = "outer_Employee_ID")
		private String outer_emp_id;
		
		@Column(name = "profile_status", length = 1)
		private Integer profileStatus;
		
		@Column(name = "selection_status", length = 1)
		private Integer selectionStatus;
		
		@Column(name = "personal_email", length = 250)
		private String personalEmail;
		
		@Column(name = "location", length = 30)
		private String location;
		
		@Column(name = "current_company", length = 50)
		private String currentCompany;
		
		@Column(name = "notice_period", length = 10)
		private String noticePeriod;
		
		@Column(name = "referred_by", length = 20)
		private String referredBy;
		
		@Column(name = "age_of_kids", length = 15)
		private Integer ageOfKids;
		
		@Column(name = "experience_in_japan", length = 20)
		private String experienceInJapan;
		
		@Column(name = "pref_work_location", length = 20)
		private String prefWorkLocation;
		
		@Column(name = "specialization", length = 50)
		private String specialization;
		
		@Column(name = "skype_id", length = 40)
		private String skypeId;
		
		@Column(name = "current_employer_name", length = 50)
		private String currentEmployerName;
		
		@Column(name = "like_in_current_job", length = 50)
		private String likeInCurrentJob;
		
		@Column(name = "dislike_in_current_job", length = 50)
		private String dislikeInCurrentJob;
		
		@Column(name = "expected_ctc_in_japan", length = 30)
		private String expectedCtcInJapan;
		
		@Column(name = "expected_ctc_in_india", length = 30)
		private String expectedCtcInIndia;
		
		@Column(name = "current_ctc_in_japan", length = 30)
		private String currentCtcInJapan;
		
		@Column(name = "current_ctc_in_india", length = 30)
		private String currentCtcInIndia;
		
		@Column(name = "career_aspiration", length = 50)
		private String careerAspiration;
		
		@Column(name = "future_job_profile", length = 50)
		private String futureJobProfile;
		
		
		
		@Column(name = "buyout_option", length = 15)
		private String buyoutOption;
		
		@Column(name = "offer_in_hand", length = 30)
		private String offersInHand;
		
		@Column(name = "onboard_status", length = 15)
		private Integer onboardStatus;
		
		public Integer getOnboardStatus() {
			return onboardStatus;
		}

		public void setOnboardStatus(Integer onboardStatus) {
			this.onboardStatus = onboardStatus;
		}

		public Integer getClient_interview_status() {
			return client_interview_status;
		}

		public void setClient_interview_status(Integer client_interview_status) {
			this.client_interview_status = client_interview_status;
		}

		@Column(name = "client_interview_status", length = 30)
		private Integer client_interview_status;
		
		@Column(name = "register_date")
		@CreationTimestamp
		@Temporal(TemporalType.TIMESTAMP)
		protected Date registerDate;
		
		@OneToMany(mappedBy="outeremp" ,cascade = CascadeType.ALL,fetch=FetchType.LAZY)
		private List<SkillsMaster> skillsMaster;
		
		@OneToMany(mappedBy="outeremp" ,cascade = CascadeType.ALL,fetch=FetchType.LAZY)
		private List<WorkHistoryMaster> workHistoryMaster;
			
		@OneToOne(mappedBy="outeremp",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
		private EmployeeMaster employeeMaster;

		public EmployeeMaster getEmployeeMaster() {
			return employeeMaster;
		}

		public void setEmployeeMaster(EmployeeMaster employeeMaster) {
			this.employeeMaster = employeeMaster;
		}

		public List<SkillsMaster> getSkillsMaster() {
			return skillsMaster;
		}

		public void setSkillsMaster(List<SkillsMaster> skillsMaster) {
			this.skillsMaster = skillsMaster;
		}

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

		public String getOuter_emp_id() {
			return outer_emp_id;
		}

		public void setOuter_emp_id(String outer_emp_id) {
			this.outer_emp_id = outer_emp_id;
		}

		public Integer getProfileStatus() {
			return profileStatus;
		}

		public void setProfileStatus(Integer profileStatus) {
			this.profileStatus = profileStatus;
		}

		public Integer getSelectionStatus() {
			return selectionStatus;
		}

		public void setSelectionStatus(Integer selectionStatus) {
			this.selectionStatus = selectionStatus;
		}

		public String getPersonalEmail() {
			return personalEmail;
		}

		public void setPersonalEmail(String personalEmail) {
			this.personalEmail = personalEmail;
		}

		public String getLocation() {
			return location;
		}

		public void setLocation(String location) {
			this.location = location;
		}

		public String getCurrentCompany() {
			return currentCompany;
		}

		public void setCurrentCompany(String currentCompany) {
			this.currentCompany = currentCompany;
		}

		public String getNoticePeriod() {
			return noticePeriod;
		}

		public void setNoticePeriod(String noticePeriod) {
			this.noticePeriod = noticePeriod;
		}

		public String getReferredBy() {
			return referredBy;
		}

		public void setReferredBy(String referredBy) {
			this.referredBy = referredBy;
		}

		public Integer getAgeOfKids() {
			return ageOfKids;
		}

		public void setAgeOfKids(Integer ageOfKids) {
			this.ageOfKids = ageOfKids;
		}

		public String getExperienceInJapan() {
			return experienceInJapan;
		}

		public void setExperienceInJapan(String experienceInJapan) {
			this.experienceInJapan = experienceInJapan;
		}

		public String getPrefWorkLocation() {
			return prefWorkLocation;
		}

		public void setPrefWorkLocation(String prefWorkLocation) {
			this.prefWorkLocation = prefWorkLocation;
		}

		public String getSpecialization() {
			return specialization;
		}

		public void setSpecialization(String specialization) {
			this.specialization = specialization;
		}

		public String getSkypeId() {
			return skypeId;
		}

		public void setSkypeId(String skypeId) {
			this.skypeId = skypeId;
		}

		public String getCurrentEmployerName() {
			return currentEmployerName;
		}

		public void setCurrentEmployerName(String currentEmployerName) {
			this.currentEmployerName = currentEmployerName;
		}

		public String getLikeInCurrentJob() {
			return likeInCurrentJob;
		}

		public void setLikeInCurrentJob(String likeInCurrentJob) {
			this.likeInCurrentJob = likeInCurrentJob;
		}

		public String getDislikeInCurrentJob() {
			return dislikeInCurrentJob;
		}

		public void setDislikeInCurrentJob(String dislikeInCurrentJob) {
			this.dislikeInCurrentJob = dislikeInCurrentJob;
		}

		public String getExpectedCtcInJapan() {
			return expectedCtcInJapan;
		}

		public void setExpectedCtcInJapan(String expectedCtcInJapan) {
			this.expectedCtcInJapan = expectedCtcInJapan;
		}

		public String getCurrentCtcInJapan() {
			return currentCtcInJapan;
		}

		public void setCurrentCtcInJapan(String currentCtcInJapan) {
			this.currentCtcInJapan = currentCtcInJapan;
		}

		public String getCurrentCtcInIndia() {
			return currentCtcInIndia;
		}

		public void setCurrentCtcInIndia(String currentCtcInIndia) {
			this.currentCtcInIndia = currentCtcInIndia;
		}

		public String getCareerAspiration() {
			return careerAspiration;
		}

		public void setCareerAspiration(String careerAspiration) {
			this.careerAspiration = careerAspiration;
		}

		public String getFutureJobProfile() {
			return futureJobProfile;
		}

		public void setFutureJobProfile(String futureJobProfile) {
			this.futureJobProfile = futureJobProfile;
		}

	
		public String getBuyoutOption() {
			return buyoutOption;
		}

		public void setBuyoutOption(String buyoutOption) {
			this.buyoutOption = buyoutOption;
		}

		public String getOffersInHand() {
			return offersInHand;
		}

		public void setOffersInHand(String offersInHand) {
			this.offersInHand = offersInHand;
		}

		public Date getRegisterDate() {
			return registerDate;
		}

		public void setRegisterDate(Date registerDate) {
			this.registerDate = registerDate;
		}

		public String getExpectedCtcInIndia() {
			return expectedCtcInIndia;
		}

		public void setExpectedCtcInIndia(String expectedCtcInIndia) {
			this.expectedCtcInIndia = expectedCtcInIndia;
		}
		
		

}
