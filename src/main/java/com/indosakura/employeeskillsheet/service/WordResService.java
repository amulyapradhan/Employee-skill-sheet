package com.indosakura.employeeskillsheet.service;

import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;

@Service
public interface WordResService {

//	public ByteArrayOutputStream generateWordReport(String employeeId, boolean isOuterEmployee);
	
	public ByteArrayOutputStream generateWordReportWithTablesforNewFormat(String employeeId, boolean isOuterEmployee);

	public ByteArrayOutputStream generateWordReportWithTablesForOuterEmpforNewFormat(EmployeeMaster e);
	
	public ByteArrayOutputStream generateWordReportWithTablesforNewFormatJpns(String employeeId, boolean isOuterEmployee);

}
