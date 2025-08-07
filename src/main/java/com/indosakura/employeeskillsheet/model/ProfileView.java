package com.indosakura.employeeskillsheet.model;

import java.util.List;

public class ProfileView {
	public String emp_id;

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String nameFurigana;

	public String name;

	public List<String> listClient;

	public List<String> getListClient() {
		return listClient;
	}

	public void setListClient(List<String> listClient) {
		this.listClient = listClient;
	}

	public List<String> salesManager;

	public List<String> getSalesManager() {
		return salesManager;
	}

	public void setSalesManager(List<String> salesManager) {
		this.salesManager = salesManager;
	}

	public String nationality;

	public Integer age;

	public String Address;

	public String inJapan;

	public String experience;

	public String availableFrom;

	public String nearestStation;

	public String profileSummary;

	public String gender;
	
	public Long id;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public List<EduationalDetailsForView> educationalDetails;

	public List<LanguageSkillsForView> languageSkills;

	public List<TechnicalSkillsForView> technicalSkills;

	public List<ProjectExpForView> projectViewExp;

	public List<EduationalDetailsForView> getEducationalDetails() {
		return educationalDetails;
	}

	public void setEducationalDetails(List<EduationalDetailsForView> educationalDetails) {
		this.educationalDetails = educationalDetails;
	}

	public List<LanguageSkillsForView> getLanguageSkills() {
		return languageSkills;
	}

	public void setLanguageSkills(List<LanguageSkillsForView> languageSkills) {
		this.languageSkills = languageSkills;
	}

	public List<TechnicalSkillsForView> getTechnicalSkills() {
		return technicalSkills;
	}

	public void setTechnicalSkills(List<TechnicalSkillsForView> technicalSkills) {
		this.technicalSkills = technicalSkills;
	}

	public List<ProjectExpForView> getProjectViewExp() {
		return projectViewExp;
	}

	public void setProjectViewExp(List<ProjectExpForView> projectViewExp) {
		this.projectViewExp = projectViewExp;
	}

	public String getNameFurigana() {
		return nameFurigana;
	}

	public void setNameFurigana(String nameFurigana) {
		this.nameFurigana = nameFurigana;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getInJapan() {
		return inJapan;
	}

	public void setInJapan(String inJapan) {
		this.inJapan = inJapan;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public String getAvailableFrom() {
		return availableFrom;
	}

	public void setAvailableFrom(String availableFrom) {
		this.availableFrom = availableFrom;
	}

	public String getNearestStation() {
		return nearestStation;
	}

	public void setNearestStation(String nearestStation) {
		this.nearestStation = nearestStation;
	}

	public String getProfileSummary() {
		return profileSummary;
	}

	public void setProfileSummary(String profileSummary) {
		this.profileSummary = profileSummary;
	}

}
