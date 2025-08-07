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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "merged_emp_history")
public class MergedEmpHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@OneToOne(targetEntity = EmployeeMaster.class,cascade = CascadeType.ALL,fetch=FetchType.LAZY)
	@JoinColumn(name = "candidate_emp_id",updatable = false,insertable = false)
	private EmployeeMaster candidate;

	@Column(name = "candidate_emp_id")
	private String candidate_empId;
	
	@OneToOne(targetEntity = EmployeeMaster.class,cascade = CascadeType.ALL,fetch=FetchType.LAZY)
	@JoinColumn(name = "merged_by_emp_id",updatable = false,insertable = false)
	private EmployeeMaster mergedBy;

	@Column(name = "merged_by_emp_id")
	private String mergedByEmpId;
	
	@Column(name = "merged_date")
	@Temporal(TemporalType.TIMESTAMP)
	@DateTimeFormat(pattern = "yyyy/MM/dd HH:mm:ss")
	protected Date mergedDate;
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public EmployeeMaster getCandidate() {
		return candidate;
	}

	public void setCandidate(EmployeeMaster candidate) {
		this.candidate = candidate;
	}

	public String getCandidate_empId() {
		return candidate_empId;
	}

	public void setCandidate_empId(String candidate_empId) {
		this.candidate_empId = candidate_empId;
	}

	

	public EmployeeMaster getMergedBy() {
		return mergedBy;
	}

	public void setMergedBy(EmployeeMaster mergedBy) {
		this.mergedBy = mergedBy;
	}

	public String getMergedByEmpId() {
		return mergedByEmpId;
	}

	public void setMergedByEmpId(String mergedByEmpId) {
		this.mergedByEmpId = mergedByEmpId;
	}

	public Date getMergedDate() {
		return mergedDate;
	}

	public void setMergedDate(Date mergedDate) {
		this.mergedDate = mergedDate;
	}

	
}
