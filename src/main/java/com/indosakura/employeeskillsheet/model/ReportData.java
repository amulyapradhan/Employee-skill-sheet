package com.indosakura.employeeskillsheet.model;

import java.util.Date;
import java.util.List;

public class ReportData {
	private String name;
	private String nameFurigana;
	private String gender;
	private int age;
	private String nationality;
	private String inJapan;
	private String availableFrom;
	private String address;
	private String nearestStation;
	private String totalExperience;
	private String profileSummary;

	private String[] instituteName;
	public String getTotalExperience() {
		return totalExperience;
	}

	public void setTotalExperience(String totalExperience) {
		this.totalExperience = totalExperience;
	}

	private String[] degree;
	private String[] major;
	private String[] speaking;
	private String[] reading;
	private String[] writting;
	private String[] degreeCertification;
	private String[] yearOfPassing;

	private String[] skillName;
	private String[] level;
	private String[] experience;

//	private List<SkillsData> skills; // List to store skills data
//	private List<WorkHistoryData> workHistories; // List to store work history data

	// Constructors, getters, and setters

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String[] getDegree() {
		return degree;
	}

	public void setDegree(String[] degree) {
		this.degree = degree;
	}

	public String[] getMajor() {
		return major;
	}

	public void setMajor(String[] major) {
		this.major = major;
	}

	public String[] getSpeaking() {
		return speaking;
	}

	public void setSpeaking(String[] speaking) {
		this.speaking = speaking;
	}

	public String[] getReading() {
		return reading;
	}

	public void setReading(String[] reading) {
		this.reading = reading;
	}

	public String[] getWritting() {
		return writting;
	}

	public void setWritting(String[] writting) {
		this.writting = writting;
	}

	public String[] getDegreeCertification() {
		return degreeCertification;
	}

	public void setDegreeCertification(String[] degreeCertification) {
		this.degreeCertification = degreeCertification;
	}

	public String[] getYearOfPassing() {
		return yearOfPassing;
	}

	public void setYearOfPassing(String[] yearOfPassing) {
		this.yearOfPassing = yearOfPassing;
	}

	public String[] getSkillName() {
		return skillName;
	}

	public void setSkillName(String[] skillName) {
		this.skillName = skillName;
	}

	public String[] getLevel() {
		return level;
	}

	public void setLevel(String[] level) {
		this.level = level;
	}

	public void setExperience(String[] experience) {
		this.experience = experience;
	}

	public String getNameFurigana() {
		return nameFurigana;
	}

	public void setNameFurigana(String nameFurigana) {
		this.nameFurigana = nameFurigana;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String[] getExperience() {
		return experience;
	}

	public String getInJapan() {
		return inJapan;
	}

	public void setInJapan(String inJapan) {
		this.inJapan = inJapan;
	}

	public String getAvailableFrom() {
		return availableFrom;
	}

	public void setAvailableFrom(String availableFrom) {
		this.availableFrom = availableFrom;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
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

	public String[] getInstituteName() {
		return instituteName;
	}

	public void setInstituteName(String[] instituteName) {
		this.instituteName = instituteName;
	}

//	public List<SkillsData> getSkills() {
//		return skills;
//	}
//
//	public void setSkills(List<SkillsData> skills) {
//		this.skills = skills;
//	}
//
//	public List<WorkHistoryData> getWorkHistories() {
//		return workHistories;
//	}
//
//	public void setWorkHistories(List<WorkHistoryData> workHistories) {
//		this.workHistories = workHistories;
//	}
}