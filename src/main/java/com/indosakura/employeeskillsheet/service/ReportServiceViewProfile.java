package com.indosakura.employeeskillsheet.service;

import java.io.IOException;
import java.net.URISyntaxException;

import com.itextpdf.text.DocumentException;

import net.sf.jasperreports.engine.JRException;

public interface ReportServiceViewProfile {

	public byte[] generatePdfReport(String employeeId) throws JRException;

	byte[] generatePdfReportForOutemp(String outemployeeId) throws JRException;

	byte[] loadTemplate(String outemployeeId) throws IOException;

	void generatePDF() throws DocumentException, URISyntaxException, IOException;

}
