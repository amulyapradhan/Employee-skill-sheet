package com.indosakura.employeeskillsheet.model;

public class MergedEmpDataForView {

	public String slNo;

	public String candidateId;

	public String candidateName;

	public String mergedByEmpId;

	public String mergedByEmpName;

	public String mergedDate;

	public String getSlNo() {
		return slNo;
	}

	public String getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(String candidateId) {
		this.candidateId = candidateId;
	}

	public String getCandidateName() {
		return candidateName;
	}

	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}

	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}

	public String getMergedByEmpId() {
		return mergedByEmpId;
	}

	public void setMergedByEmpId(String mergedByEmpId) {
		this.mergedByEmpId = mergedByEmpId;
	}

	public String getMergedByEmpName() {
		return mergedByEmpName;
	}

	public void setMergedByEmpName(String mergedByEmpName) {
		this.mergedByEmpName = mergedByEmpName;
	}

	public String getMergedDate() {
		return mergedDate;
	}

	public void setMergedDate(String mergedDate) {
		this.mergedDate = mergedDate;
	}

}
