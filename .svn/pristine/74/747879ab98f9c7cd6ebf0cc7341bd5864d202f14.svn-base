package com.indosakura.employeeskillsheet.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHeight;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHeightRule;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTextAlignment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.EducationDetailsDS;
import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.LanguageSkillsDS;
import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.model.ReportData;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.TechnicalSkillDetailsDS;
import com.indosakura.employeeskillsheet.model.WorkHistoryDetailsDS;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.indosakura.employeeskillsheet.repository.OuterEmployeeMasterRepository;
import com.indosakura.employeeskillsheet.repository.SkillsMasterRepository;
import com.indosakura.employeeskillsheet.service.ReportServiceViewProfile;
import com.itextpdf.text.BadElementException;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.parser.Path;
import com.itextpdf.text.pdf.parser.clipper.Paths;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class ReportServiceViewProfileImpl implements ReportServiceViewProfile {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public byte[] generatePdfReport(String employeeId) throws JRException {
		// Retrieve the employee data from the repository
		EmployeeMaster employee = employeeRepository.findByemployee_ID(employeeId);

		// Retrieve the skills data for the employee
		List<SkillsMaster> skillsList = employee.getSkillsMaster();

		// Retrieve the work history data for the employee
		List<WorkHistoryMaster> workHistories = employee.getWorkHistoryMaster();

		// Generate the report with the retrieved data
		JasperPrint jasperPrint = generateReport(employee, skillsList, workHistories);

		// Export the Jasper report to PDF
		byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
		return pdfBytes;
	}

	private JasperPrint generateReport(EmployeeMaster employee, List<SkillsMaster> skillsList,
			List<WorkHistoryMaster> workHistories) throws JRException {
		// Load the Jasper report template file
		String reportPath = "/templates/ResumeTemplete.jrxml";
		InputStream inputStream = getClass().getResourceAsStream(reportPath);

		// Compile the Jasper report
		JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);

		// Set up parameters for the report
		ReportData reportData = new ReportData();
		reportData.setNameFurigana(employee.getFirstName() != null ? employee.getFirstName() : "");
		reportData.setName(employee.getLastName() != null ? employee.getLastName() : "");
		reportData.setAddress(employee.getAddress() != null ? employee.getAddress() : "");
		reportData.setGender(employee.getGender() != null ? employee.getGender() : "");
		reportData.setNearestStation(employee.getNearestStation() != null ? employee.getNearestStation() : "");
		reportData.setAge(employee.getAge() != null ? employee.getAge() : 0);
		reportData.setNationality(employee.getNationality() != null ? employee.getNationality() : "");
		reportData.setAvailableFrom(employee.getAvailableFrom() != null ? employee.getAvailableFrom().toString() : "");
		reportData.setInJapan(employee.getInJapan() != null ? employee.getInJapan() : "");
		reportData.setProfileSummary(employee.getWorkHistoryMaster() != null
				&& !employee.getWorkHistoryMaster().isEmpty() && employee.getWorkHistoryMaster().get(0) != null
				&& employee.getWorkHistoryMaster().get(0).getProfileSummery() != null
						? employee.getWorkHistoryMaster().get(0).getProfileSummery()
						: "");
		reportData.setTotalExperience(
				employee.getCurrent_experience() != null ? employee.getCurrent_experience().toString() : "");
		List<EducationDetailsDS> educationDetailsDS = new ArrayList<>();
		List<WorkHistoryDetailsDS> workHistoryDetailsDS = new ArrayList<>();
		workHistories.forEach(i -> {
			if (i.getInstituteName() != null && !i.getInstituteName().isEmpty()) {
				EducationDetailsDS x = new EducationDetailsDS();
				x.setDegree(i.getDegree() != null ? i.getDegree() : "");
				x.setInstituteName(i.getInstituteName() != null ? i.getInstituteName() : "");
				x.setMajor(i.getMajor() != null ? i.getMajor() : "");
				x.setYearOfPassing(i.getYearOfPassing() != null ? i.getYearOfPassing().toString() : "");
				educationDetailsDS.add(x);
			} else if (i.getPastCompanyName() != null && !i.getPastCompanyName().isEmpty()) {
				WorkHistoryDetailsDS x = new WorkHistoryDetailsDS();
				x.setClientName(i.getClientName());
				x.setEndTimePeriod(i.getProjectTimeTo().toString());
				x.setIndustry(i.getIndustry());
				x.setNoOfPeople(i.getNumberOfPeople().toString());
				x.setProjectDetails(i.getProjectDetail());
				x.setRole(i.getRole());
				x.setStartTimePeriod(i.getProjectTimeFrom().toString());
				x.setTechnicalDesc(i.getTechnicalDescription());
				x.setWorkplace(i.getWorkPlace());
				workHistoryDetailsDS.add(x);
			}
		});

		List<LanguageSkillsDS> languageSkillsDS = new ArrayList<>();
		skillsList.forEach(i -> {
			if (i.getLanguageType() != null && !i.getLanguageType().isEmpty()) {
				LanguageSkillsDS x = new LanguageSkillsDS();
				x.setCert(i.getDegreeCertification() != null ? i.getDegreeCertification() : "");
				x.setLanguage(i.getLanguageType() != null ? i.getLanguageType() : "");
				x.setReading(i.getReading() != null ? i.getReading().toString() : "");
				x.setSpeaking(i.getSpeaking() != null ? i.getSpeaking().toString() : "");
				x.setWriting(i.getWriting() != null ? i.getWriting().toString() : "");
				x.setYearOfPassing(i.getYearOfpassing() != null ? i.getYearOfpassing().toString() : "");
				languageSkillsDS.add(x);
			}
		});
		List<TechnicalSkillDetailsDS> technicalSkillDS = new ArrayList<>();
		skillsList.forEach(i -> {
			if (i.getTechSkillName() != null && !i.getTechSkillName().isEmpty()) {
				TechnicalSkillDetailsDS x = new TechnicalSkillDetailsDS();
				x.setCert(i.getDegreeCertification() != null ? i.getDegreeCertification() : "");
				x.setExperience(i.getTechExperienece() != null ? i.getTechExperienece().toString() : "");
				x.setLevel(i.getTechLevel() != null ? i.getTechLevel().toString() : "");
				x.setSkillName(i.getTechSkillName() != null ? i.getTechSkillName().toString() : "");
				x.setType(i.getTechType() != null ? i.getTechType() : "");
				x.setYearOfPassing(i.getYearOfpassing() != null ? i.getYearOfpassing().toString() : "");
				technicalSkillDS.add(x);
			}
		});
		if (educationDetailsDS.isEmpty()) {
			EducationDetailsDS e = new EducationDetailsDS();
			e.setDegree("");
			e.setInstituteName("");
			e.setMajor("");
			e.setYearOfPassing("");
			educationDetailsDS.add(e);
		}

		if (languageSkillsDS.isEmpty()) {
			LanguageSkillsDS l = new LanguageSkillsDS();
			l.setCert("");
			l.setLanguage("");
			l.setReading("");
			l.setSpeaking("");
			l.setWriting("");
			l.setYearOfPassing("");
			languageSkillsDS.add(l);
		}

		if (technicalSkillDS.isEmpty()) {
			TechnicalSkillDetailsDS t = new TechnicalSkillDetailsDS();
			t.setCert("");
			t.setExperience("");
			t.setLevel("");
			t.setSkillName("");
			t.setType("");
			t.setYearOfPassing("");
			technicalSkillDS.add(t);
		}

		if (workHistoryDetailsDS.isEmpty()) {
			workHistoryDetailsDS.add(new WorkHistoryDetailsDS());
		}
		JRBeanCollectionDataSource dataSource1 = new JRBeanCollectionDataSource(educationDetailsDS, false);
		JRBeanCollectionDataSource dataSource2 = new JRBeanCollectionDataSource(languageSkillsDS, false);
		JRBeanCollectionDataSource dataSource3 = new JRBeanCollectionDataSource(technicalSkillDS, false);
		// JRBeanCollectionDataSource dataSource4 = new
		// JRBeanCollectionDataSource(workHistoryDetailsDS, false);
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("EducationDetailsDS", dataSource1);
		parameters.put("LanguageSkillsDS", dataSource2);
		parameters.put("TechnicalSkillDetailsDS", dataSource3);
		// parameters.put("WorkHistoryDetailsDS", dataSource4);
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(reportData), false);

		// Fill the Jasper report with data
		return JasperFillManager.fillReport(jasperReport, parameters, dataSource);
	}

	@Autowired
	OuterEmployeeMasterRepository outerEmployeeMasterRepository;

	@Override
	public byte[] generatePdfReportForOutemp(String outemployeeId) throws JRException {
		// Retrieve the employee data from the repository
		OuterEmployeeMaster employee = outerEmployeeMasterRepository.findByOutId(outemployeeId);

		// Retrieve the skills data for the employee
		List<SkillsMaster> skillsList = employee.getSkillsMaster();

		// Retrieve the work history data for the employee
		List<WorkHistoryMaster> workHistories = employee.getWorkHistoryMaster();

		// Generate the report with the retrieved data
		JasperPrint jasperPrint = generateReportForOutEmp(employee, skillsList, workHistories);

		// Export the Jasper report to PDF
		byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
		return pdfBytes;
	}

	private JasperPrint generateReportForOutEmp(OuterEmployeeMaster employee, List<SkillsMaster> skillsList,
			List<WorkHistoryMaster> workHistories) throws JRException {
		// Load the Jasper report template file
		String reportPath = "/templates/ResumeTemplete.jrxml";
		InputStream inputStream = getClass().getResourceAsStream(reportPath);

		// Compile the Jasper report
		JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);

		// Set up parameters for the report
		ReportData reportData = new ReportData();
		reportData.setNameFurigana(
				employee.getEmployeeMaster().getFirstName() != null ? employee.getEmployeeMaster().getFirstName() : "");
		reportData.setName(
				employee.getEmployeeMaster().getLastName() != null ? employee.getEmployeeMaster().getLastName() : "");
		reportData.setAddress(
				employee.getEmployeeMaster().getAddress() != null ? employee.getEmployeeMaster().getAddress() : "");
		reportData.setGender(
				employee.getEmployeeMaster().getGender() != null ? employee.getEmployeeMaster().getGender() : "");
		reportData.setNearestStation(employee.getEmployeeMaster().getNearestStation() != null
				? employee.getEmployeeMaster().getNearestStation()
				: "");
		reportData.setAge(employee.getEmployeeMaster().getAge() != null ? employee.getEmployeeMaster().getAge() : 0);
		reportData.setNationality(
				employee.getEmployeeMaster().getNationality() != null ? employee.getEmployeeMaster().getNationality()
						: "");
		reportData.setAvailableFrom(employee.getEmployeeMaster().getAvailableFrom() != null
				? employee.getEmployeeMaster().getAvailableFrom().toString()
				: "");
		reportData.setTotalExperience(employee.getEmployeeMaster().getCurrent_experience() != null
				? employee.getEmployeeMaster().getCurrent_experience()
				: "");
		reportData.setInJapan(
				employee.getEmployeeMaster().getInJapan() != null ? employee.getEmployeeMaster().getInJapan() : "");
		reportData.setProfileSummary(employee.getWorkHistoryMaster() != null
				&& !employee.getWorkHistoryMaster().isEmpty() && employee.getWorkHistoryMaster().get(0) != null
				&& employee.getWorkHistoryMaster().get(0).getProfileSummery() != null
						? employee.getWorkHistoryMaster().get(0).getProfileSummery()
						: "");
		List<EducationDetailsDS> educationDetailsDS = new ArrayList<>();
		List<WorkHistoryDetailsDS> workHistoryDetailsDS = new ArrayList<>();
		workHistories.forEach(i -> {
			if (i.getInstituteName() != null && !i.getInstituteName().isEmpty()) {
				EducationDetailsDS x = new EducationDetailsDS();
				x.setDegree(i.getDegree() != null ? i.getDegree() : "");
				x.setInstituteName(i.getInstituteName() != null ? i.getInstituteName() : "");
				x.setMajor(i.getMajor() != null ? i.getMajor() : "");
				x.setYearOfPassing(i.getYearOfPassing() != null ? i.getYearOfPassing().toString() : "");
				educationDetailsDS.add(x);
			} else if (i.getPastCompanyName() != null && !i.getPastCompanyName().isEmpty()) {
				WorkHistoryDetailsDS x = new WorkHistoryDetailsDS();
				x.setClientName(reportPath);
				x.setEndTimePeriod(reportPath);
				x.setIndustry(reportPath);
				x.setNoOfPeople(reportPath);
				x.setProjectDetails(reportPath);
				x.setRole(reportPath);
				x.setStartTimePeriod(reportPath);
				x.setTechnicalDesc(reportPath);
				x.setWorkplace(reportPath);
				workHistoryDetailsDS.add(x);
			}
		});

		List<LanguageSkillsDS> languageSkillsDS = new ArrayList<>();
		skillsList.forEach(i -> {
			if (i.getLanguageType() != null && !i.getLanguageType().isEmpty()) {
				LanguageSkillsDS x = new LanguageSkillsDS();
				x.setCert(i.getDegreeCertification() != null ? i.getDegreeCertification() : "");
				x.setLanguage(i.getLanguageType() != null ? i.getLanguageType() : "");
				x.setReading(i.getReading() != null ? i.getReading().toString() : "");
				x.setSpeaking(i.getSpeaking() != null ? i.getSpeaking().toString() : "");
				x.setWriting(i.getWriting() != null ? i.getWriting().toString() : "");
				x.setYearOfPassing(i.getYearOfpassing() != null ? i.getYearOfpassing().toString() : "");
				languageSkillsDS.add(x);
			}
		});
		List<TechnicalSkillDetailsDS> technicalSkillDS = new ArrayList<>();
		skillsList.forEach(i -> {
			if (i.getTechSkillName() != null && !i.getTechSkillName().isEmpty()) {
				TechnicalSkillDetailsDS x = new TechnicalSkillDetailsDS();
				x.setCert(i.getDegreeCertification() != null ? i.getDegreeCertification() : "");
				x.setExperience(i.getTechExperienece() != null ? i.getTechExperienece().toString() : "");
				x.setLevel(i.getTechLevel() != null ? i.getTechLevel().toString() : "");
				x.setSkillName(i.getTechSkillName() != null ? i.getTechSkillName().toString() : "");
				x.setType(i.getTechType() != null ? i.getTechType() : "");
				x.setYearOfPassing(i.getYearOfpassing() != null ? i.getYearOfpassing().toString() : "");
				technicalSkillDS.add(x);
			}
		});
		if (educationDetailsDS.isEmpty()) {
			EducationDetailsDS e = new EducationDetailsDS();
			e.setDegree("");
			e.setInstituteName("");
			e.setMajor("");
			e.setYearOfPassing("");
			educationDetailsDS.add(e);
		}

		if (languageSkillsDS.isEmpty()) {
			LanguageSkillsDS l = new LanguageSkillsDS();
			l.setCert("");
			l.setLanguage("");
			l.setReading("");
			l.setSpeaking("");
			l.setWriting("");
			l.setYearOfPassing("");
			languageSkillsDS.add(l);
		}

		if (technicalSkillDS.isEmpty()) {
			TechnicalSkillDetailsDS t = new TechnicalSkillDetailsDS();
			t.setCert("");
			t.setExperience("");
			t.setLevel("");
			t.setSkillName("");
			t.setType("");
			t.setYearOfPassing("");
			technicalSkillDS.add(t);
		}

		if (workHistoryDetailsDS.isEmpty()) {
			workHistoryDetailsDS.add(new WorkHistoryDetailsDS());
		}
		JRBeanCollectionDataSource dataSource1 = new JRBeanCollectionDataSource(educationDetailsDS, false);
		JRBeanCollectionDataSource dataSource2 = new JRBeanCollectionDataSource(languageSkillsDS, false);
		JRBeanCollectionDataSource dataSource3 = new JRBeanCollectionDataSource(technicalSkillDS, false);
		JRBeanCollectionDataSource dataSource4 = new JRBeanCollectionDataSource(workHistoryDetailsDS, false);
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("EducationDetailsDS", dataSource1);
		parameters.put("LanguageSkillsDS", dataSource2);
		parameters.put("TechnicalSkillDetailsDS", dataSource3);
		parameters.put("WorkHistoryDetailsDS", dataSource4);
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(reportData), false);

		// Fill the Jasper report with data
		return JasperFillManager.fillReport(jasperReport, parameters, dataSource);
	}

	@Override
	public byte[] loadTemplate(String outemployeeId) throws IOException {
		byte[] b;
		InputStream templateFile = getClass().getResourceAsStream("/HRreport.docx");
		XWPFDocument document = new XWPFDocument(templateFile);
		Map<String, String> dataMap = new HashMap<>();

		// EmployeeMaster empMaster = new EmployeeMaster();

		// employeeId = empMaster.getEmp_id();
		Optional<EmployeeMaster> employeeDetails = employeeRepository.findByOuterEmployeeId(outemployeeId);
		if (employeeDetails.isPresent()) {
			EmployeeMaster employeeMaster = employeeDetails.get();
			dataMap.put("Name", employeeMaster.getFirstName() != null ? employeeMaster.getFirstName().toString() : "");
			dataMap.put("Location", employeeMaster.getCity() != null ? employeeMaster.getCity().toString() : "");
			dataMap.put("Gender", employeeMaster.getGender() != null ? employeeMaster.getGender().toString() : "");
			dataMap.put("dob", employeeMaster.getDob() != null ? employeeMaster.getDob().toString() : "");
			dataMap.put("Age", employeeMaster.getAge() != null ? employeeMaster.getAge().toString() : "");
			dataMap.put("Email", employeeMaster.getEmailId() != null ? employeeMaster.getEmailId().toString() : "");
			dataMap.put("Exp",
					employeeMaster.getCurrent_experience() != null ? employeeMaster.getCurrent_experience().toString()
							: "");
			dataMap.put("MaritalStatus",
					employeeMaster.getMaritalStatus() != null ? employeeMaster.getMaritalStatus().toString() : "");
			dataMap.put("MobileNo",
					employeeMaster.getMobileNumber() != null ? employeeMaster.getMobileNumber().toString() : "");
			dataMap.put("CurrentVisa",
					employeeMaster.getCurrentVisaStatus() != null ? employeeMaster.getCurrentVisaStatus().toString()
							: "");
			dataMap.put("VisaType",
					employeeMaster.getVisaType() != null ? employeeMaster.getVisaType().toString() : "");
			dataMap.put("AvailableFrom",
					employeeMaster.getAvailableFrom() != null ? employeeMaster.getAvailableFrom().toString() : "");
			dataMap.put("ValidUpTo",
					employeeMaster.getVisaValidTo() != null ? employeeMaster.getVisaValidTo().toString() : "");
			dataMap.put("Education",
					employeeMaster.getQualification() != null ? employeeMaster.getQualification().toString() : " ");

		}

		//
		Optional<OuterEmployeeMaster> outerEmployeeDetails = outerEmployeeMasterRepository
				.findByOuterEmployeeId(outemployeeId);
		dataMap.put("WorkLocation",
				outerEmployeeDetails.get().getPrefWorkLocation() != null
						? outerEmployeeDetails.get().getPrefWorkLocation().toString()
						: "");
		dataMap.put("ReasonForRelocation", "   ");
		dataMap.put("Specialization",
				outerEmployeeDetails.get().getSpecialization() != null
						? outerEmployeeDetails.get().getSpecialization().toString()
						: "");
		dataMap.put("SkypeID",
				outerEmployeeDetails.get().getSkypeId() != null ? outerEmployeeDetails.get().getSkypeId().toString()
						: "");
		dataMap.put("ExpInJapan",
				outerEmployeeDetails.get().getExperienceInJapan() != null
						? outerEmployeeDetails.get().getExperienceInJapan().toString()
						: "");

		dataMap.put("CurrentEmployer",
				outerEmployeeDetails.get().getCurrentEmployerName() != null
						? outerEmployeeDetails.get().getCurrentEmployerName().toString()
						: "");
		dataMap.put("LikesInCurrentJob",
				outerEmployeeDetails.get().getLikeInCurrentJob() != null
						? outerEmployeeDetails.get().getLikeInCurrentJob().toString()
						: "");
		dataMap.put("CareerAspiration",
				outerEmployeeDetails.get().getCareerAspiration() != null
						? outerEmployeeDetails.get().getCareerAspiration().toString()
						: "");
		dataMap.put("NoticePeriod",
				outerEmployeeDetails.get().getNoticePeriod() != null
						? outerEmployeeDetails.get().getNoticePeriod().toString()
						: "");
		dataMap.put("CurrentCTCinIndia",
				outerEmployeeDetails.get().getCurrentCtcInIndia() != null
						? outerEmployeeDetails.get().getCurrentCtcInIndia().toString()
						: "");
		dataMap.put("CurrentCTCinJapan",
				outerEmployeeDetails.get().getCurrentCtcInJapan() != null
						? outerEmployeeDetails.get().getCurrentCtcInJapan().toString()
						: "");
		dataMap.put("DislikesInCurrentJob",
				outerEmployeeDetails.get().getDislikeInCurrentJob() != null
						? outerEmployeeDetails.get().getDislikeInCurrentJob().toString()
						: "");
		dataMap.put("FutureJobProfile",
				outerEmployeeDetails.get().getFutureJobProfile() != null
						? outerEmployeeDetails.get().getFutureJobProfile().toString()
						: "");
		dataMap.put("BuyoutOption",
				outerEmployeeDetails.get().getBuyoutOption() != null
						? outerEmployeeDetails.get().getBuyoutOption().toString()
						: "");
		dataMap.put("ECTCindia",
				outerEmployeeDetails.get().getExpectedCtcInIndia() != null
						? outerEmployeeDetails.get().getExpectedCtcInIndia().toString()
						: "");
		dataMap.put("ECTCjapan",
				outerEmployeeDetails.get().getExpectedCtcInJapan() != null
						? outerEmployeeDetails.get().getExpectedCtcInJapan().toString()
						: "");
		dataMap.put("OffersInHand",
				outerEmployeeDetails.get().getOffersInHand() != null
						? outerEmployeeDetails.get().getOffersInHand().toString()
						: "");
		dataMap.put("ReferedBy",
				outerEmployeeDetails.get().getReferredBy() != null
						? outerEmployeeDetails.get().getReferredBy().toString()
						: "");
//		dataMap.put("Date", LocalDate.now().toString());
		Integer KidsAge = outerEmployeeDetails.get().getAgeOfKids();
		if (KidsAge != null) {
			dataMap.put("KidsAge", String.valueOf(KidsAge));

		} else {
			dataMap.put("KidsAge", "");
		}
		for (XWPFParagraph paragraph : document.getParagraphs()) {
			for (XWPFRun run : paragraph.getRuns()) {
				String text = run.getText(0);
				if (text != null && text.contains("<Date>")) {
					text = text.replace("<Date>", LocalDate.now().toString());
					run.setText(text, 0);
				}
			}
		}
		for (XWPFTable table : document.getTables()) {
			for (XWPFTableRow row : table.getRows()) {
				for (XWPFTableCell cell : row.getTableCells()) {
					for (XWPFParagraph paragraph : cell.getParagraphs()) {
						for (XWPFRun run : paragraph.getRuns()) {
							String text = run.text();
							System.out.println(text);
							dataMap.forEach((i, j) -> {
								if (text != null && text.equals("<" + i + ">")) {
									// Replace the placeholder with the actual data

									run.setText(text.replace("<" + i + ">", j), 0);
									System.out.println(j);

								}
								// Replace the date placeholder
//                                String replacementText = dataMap.get("Name");
//                                run.setText(text.replace("<Name>", replacementText), 0);
							});
						}
					}
				}
			}
		}

		XWPFTable table = createTableForLanguageSkill(document, outemployeeId);

		document.createParagraph().createRun().addBreak();

		XWPFTable table1 = createTableForTechnicalSkill(document, outemployeeId);

		document.createParagraph().createRun().addBreak();

		ByteArrayOutputStream os = new ByteArrayOutputStream();
		document.write(os);
		document.close();
		b = os.toByteArray();
		os.close();

		return b;
	}

	@Autowired
	SkillsMasterRepository skillsMasterRepository;

	/**
	 * 
	 * @param document
	 * @return
	 * 
	 */
	private XWPFTable createTableForTechnicalSkill(XWPFDocument document, String outemployeeId) {
		int numRows = 1;
		int numCols = 3;
		XWPFTable table = document.createTable(numRows, numCols);

		// Create the technical skills rating legend
		XWPFParagraph legendParagraph = document.createParagraph();
		XWPFRun legendRun = legendParagraph.createRun();

		String ratingLegend = "Rating for technical skills : 5-Exceptional, 4-Advance, 3-Intermediate, 2-Satisfactory, 1-Basic, 0-N.A.";
		legendRun.setText(ratingLegend);

		// Set alignment for the legend paragraph to right
		legendParagraph.setAlignment(ParagraphAlignment.RIGHT);

		// Set position of the legend paragraph to the right
		CTP ctp = legendParagraph.getCTP();
		CTPPr ctppr = ctp.getPPr();
		if (ctppr == null)
			ctppr = ctp.addNewPPr();
		ctppr.addNewRPr().addNewRFonts().setAscii("Arial");
		ctppr.addNewTextAlignment().setVal(STTextAlignment.BOTTOM);

		// Add a line break after the legend
		legendParagraph.createRun().addBreak();

		CTTblPr tblPr = table.getCTTbl().getTblPr();
		CTTblWidth tblWidth = tblPr.addNewTblW();
		tblWidth.setType(STTblWidth.PCT);
		tblWidth.setW(BigInteger.valueOf(50 * 40));

		int cellHeightTwentieths = 345; // 0.53cm in twentieths of a point

		int textSize = 9;
		String fontFamily = "Meiryo UI";

		for (int row = 0; row < numRows; row++) {
			XWPFTableRow tableRow = table.getRow(row);
			tableRow.setHeight(cellHeightTwentieths);

			for (row = 0; row < numRows; row++) {
				for (int col = 0; col < numCols; col++) {
					XWPFTableCell cell = table.getRow(row).getCell(col);
					XWPFParagraph paragraph = cell.addParagraph();
					XWPFRun run = paragraph.createRun();

					// Set text size and font
					run.setFontSize(textSize);
					run.setFontFamily(fontFamily);

					cell.setColor("D2EAF1");
					run.setBold(false);

					if (row == 0 && col == 0) {
						run.setText("Technical skills");
					} else if (row == 0 && col == 1) {
						run.setText("Experience");
					} else if (row == 0 && col == 2) {
						run.setText("Rating");
					} else {
						run.setText(" ");
					}

					// Set text alignment to center both vertically and horizontally
					paragraph.setAlignment(ParagraphAlignment.CENTER);
					cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
				}
			}

			List<SkillsMaster> skills = skillsMasterRepository.findByOuterEmployeeId(outemployeeId);
			for (SkillsMaster skill : skills) {
				if (skill.getTechSkillName() != null && !skill.getTechSkillName().isEmpty()) {
					tableRow = table.createRow();

					for (int col = 0; col < numCols; col++) {
						XWPFTableCell cell = tableRow.getCell(col);
						XWPFParagraph paragraph = cell.getParagraphs().get(0);
						XWPFRun run = paragraph.createRun();

						String cellValue = "";

						if (col == 0) {
							cellValue = skill.getTechSkillName();
						} else if (col == 1) {
							cellValue = skill.getTechExperienece() != null ? skill.getTechExperienece().toString() + ""
									: "";
						} else if (col == 2) {
							cellValue = skill.getTechLevel() != null ? skill.getTechLevel().toString() : "";
						} else {

							// Set text size and font
							run.setFontSize(textSize);
							run.setFontFamily(fontFamily);

							run.setText(cellValue);
						}
						run.setText(cellValue);
						// Set text alignment to center both vertically and horizontally
						paragraph.setAlignment(ParagraphAlignment.CENTER);
						cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
					}
					// Set row height
					CTTrPr rowProperties = tableRow.getCtRow().addNewTrPr();
					CTHeight rowHeight = rowProperties.addNewTrHeight();
					rowHeight.setVal(BigInteger.valueOf(cellHeightTwentieths)); // Set the desired row height
					rowHeight.setHRule(STHeightRule.EXACT);
				}
			}
		}

		return table;
	}

	/**
	 * 
	 * 
	 * @param document
	 * @return
	 * 
	 * 
	 */
	private XWPFTable createTableForLanguageSkill(XWPFDocument document, String outemployeeId) {
		int numRows = 1;
		int numCols = 5;
		XWPFTable table = document.createTable(numRows, numCols);

		// Create the language skills rating legend
		XWPFParagraph legendParagraph = document.createParagraph();
		XWPFRun legendRun = legendParagraph.createRun();

		String ratingLegend = "Rating for language skills : 5-Business level, 4-Advance, 3-Intermediate, 2-Satisfactory, 1-Basic, 0-N.A.";
		legendRun.setText(ratingLegend);

		// Set alignment for the legend paragraph to right
		legendParagraph.setAlignment(ParagraphAlignment.RIGHT);

		// Set position of the legend paragraph to the right
		CTP ctp = legendParagraph.getCTP();
		CTPPr ctppr = ctp.getPPr();
		if (ctppr == null)
			ctppr = ctp.addNewPPr();
		ctppr.addNewRPr().addNewRFonts().setAscii("Arial");
		ctppr.addNewTextAlignment().setVal(STTextAlignment.BOTTOM);

		// Add a line break after the legend
		legendParagraph.createRun().addBreak();

		CTTblPr tblPr = table.getCTTbl().getTblPr();
		CTTblWidth tblWidth = tblPr.addNewTblW();
		tblWidth.setType(STTblWidth.PCT);
		tblWidth.setW(BigInteger.valueOf(100 * 50));

		int cellHeightTwentieths = 345; // 0.53cm in twentieths of a point

		int textSize = 9;
		String fontFamily = "Meiryo UI";

		for (int row = 0; row < numRows; row++) {
			XWPFTableRow tableRow = table.getRow(row);
			tableRow.setHeight(cellHeightTwentieths);

			for (row = 0; row < numRows; row++) {
				for (int col = 0; col < numCols; col++) {
					XWPFTableCell cell = table.getRow(row).getCell(col);
					XWPFParagraph paragraph = cell.addParagraph();
					XWPFRun run = paragraph.createRun();

					// Set text size and font
					run.setFontSize(textSize);
					run.setFontFamily(fontFamily);

					cell.setColor("D2EAF1");
					run.setBold(false);

					if (row == 0 && col == 0) {
						run.setText("Language skills");
					} else if (row == 0 && col == 1) {
						run.setText("Speaking");
					} else if (row == 0 && col == 2) {
						run.setText("Reading");
					} else if (row == 0 && col == 3) {
						run.setText("Writing");
					} else if (row == 0 && col == 4) {
						run.setText("Certification (if any) and passing year");
					} else {
						run.setText(" ");
					}

					// Set text alignment to center both vertically and horizontally
					paragraph.setAlignment(ParagraphAlignment.CENTER);
					cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
				}
			}

			List<SkillsMaster> skills = skillsMasterRepository.findByOuterEmployeeId(outemployeeId);
			for (SkillsMaster skill : skills) {
				if (skill.getLanguageType() != null && !skill.getLanguageType().isEmpty()) {
					tableRow = table.createRow();

					for (int col = 0; col < numCols; col++) {

						XWPFTableCell cell = tableRow.getCell(col);
						XWPFParagraph paragraph = cell.getParagraphs().get(0);
						XWPFRun run = paragraph.createRun();

						String cellValue = "";

						if (col == 0) {
							cellValue = skill.getLanguageType();
						} else if (col == 1) {
							cellValue = skill.getSpeaking() != null ? skill.getSpeaking().toString() : "";
						} else if (col == 2) {
							cellValue = skill.getReading() != null ? skill.getReading().toString() : "";
						} else if (col == 3) {
							cellValue = skill.getWriting() != null ? skill.getWriting().toString() : "";
						} else if (col == 4) {
							String degreeCert = skill.getDegreeCertification() != null
									&& !skill.getDegreeCertification().isEmpty() ? skill.getDegreeCertification() : "";
							String yop = skill.getTechYearOfpassing() != null
									? skill.getTechYearOfpassing().toString()
									: "";
							cellValue = degreeCert + "     " + yop;
						}

						// Set text size and font
						run.setFontSize(textSize);
						run.setFontFamily(fontFamily);

						run.setText(cellValue);

						// Set text alignment to center both vertically and horizontally
						paragraph.setAlignment(ParagraphAlignment.CENTER);
						cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
					}

					// Set row height
					CTTrPr rowProperties = tableRow.getCtRow().addNewTrPr();
					CTHeight rowHeight = rowProperties.addNewTrHeight();
					rowHeight.setVal(BigInteger.valueOf(345)); // 0.53cm in twentieths of a point
					rowHeight.setHRule(STHeightRule.EXACT);
				}
			}

		}
		return table;
	}

	@Override
	public void generatePDF() throws DocumentException, URISyntaxException, IOException {
		Document document = new Document();
		PdfWriter.getInstance(document, new FileOutputStream("src/main/resources/iTextHelloWorld.pdf"));

		document.open();
		Font font = FontFactory.getFont(FontFactory.COURIER, 16, BaseColor.BLACK);
		Chunk chunk = new Chunk("Hello World", font);

		PdfPTable table = new PdfPTable(3);
		addTableHeader(table);
		addRows(table);
		addCustomRows(table);

		document.add(chunk);
		document.close();
	}

	private void addTableHeader(PdfPTable table) {
		Stream.of("column header 1", "column header 2", "column header 3").forEach(columnTitle -> {
			PdfPCell header = new PdfPCell();
			header.setBackgroundColor(BaseColor.LIGHT_GRAY);
			header.setBorderWidth(2);
			header.setPhrase(new Phrase(columnTitle));
			table.addCell(header);
		});
	}

	private void addRows(PdfPTable table) {
		table.addCell("row 1, col 1");
		table.addCell("row 1, col 2");
		table.addCell("row 1, col 3");
	}

	private void addCustomRows(PdfPTable table) throws URISyntaxException, BadElementException, IOException {

		PdfPCell horizontalAlignCell = new PdfPCell(new Phrase("row 2, col 2"));
		horizontalAlignCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.addCell(horizontalAlignCell);

		PdfPCell verticalAlignCell = new PdfPCell(new Phrase("row 2, col 3"));
		verticalAlignCell.setVerticalAlignment(Element.ALIGN_BOTTOM);
		table.addCell(verticalAlignCell);
	}
}
