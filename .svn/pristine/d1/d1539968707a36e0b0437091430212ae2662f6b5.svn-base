package com.indosakura.employeeskillsheet.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.indosakura.employeeskillsheet.repository.OuterEmployeeMasterRepository;
import com.indosakura.employeeskillsheet.repository.SkillsMasterRepository;
import com.indosakura.employeeskillsheet.repository.WorkHistoryMasterRepository;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPTableEvent;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class NewReport {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	OuterEmployeeMasterRepository outerEmployeeMasterRepository;
	
	@Autowired
	SkillsMasterRepository skillRepo;
	
	@Autowired
	WorkHistoryMasterRepository workHistRepo;

	static class BorderEvent implements PdfPTableEvent {
		@Override
		public void tableLayout(PdfPTable table, float[][] widths, float[] heights, int headerRows, int rowStart,
				PdfContentByte[] canvases) {
			// Get the position of the last row's bottom
			float bottomPosition = heights[heights.length - 1];

			// Get the PdfContentByte for the background
			PdfContentByte canvas = canvases[PdfPTable.BASECANVAS];

			// Draw a border at the bottom of the last row
			canvas.rectangle(widths[0][0], bottomPosition, widths[0][2] - widths[0][0], 1);
		}
	}

	public ByteArrayOutputStream generatePdfReportWithTablesforNewFormat(String employeeId,boolean isOuterEmp) {
		try {
			//BaseColor customColor = new BaseColor(0xF2, 0xF2, 0xF2);
			BaseColor customColor = new BaseColor(255, 240, 250);
			System.out.println(employeeId);
			EmployeeMaster employeeMaster = null;
			
//			OuterEmployeeMaster outemployeeMaster = outerEmployeeMasterRepository.findByOutId(employeeId);
			if(isOuterEmp) {
//				employeeMaster = employeeRepository.findByEmpId(employeeId);
				employeeMaster = outerEmployeeMasterRepository.findByOutId(employeeId).getEmployeeMaster();
			}else {
				employeeMaster = employeeRepository.findByEmpId(employeeId);
			}
			if (employeeMaster == null) {
				throw new Exception("Unable to find employee");
			}
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

			Document document = new Document();

			PdfWriter writer = PdfWriter.getInstance(document, outputStream);
			writer.open();
			document.open();
			InputStream fs = getClass().getResourceAsStream("/static/assets/font/NotoSansJP-Regular.ttf");
			InputStream fs1 = getClass().getResourceAsStream("/static/assets/font/NotoSansJP-Bold.ttf");

			byte[] byteArray = fs.readAllBytes();
			Font customFont9 = new Font(BaseFont.createFont("NotoSansJP-Regular.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, byteArray, null), 9, Font.NORMAL);

			// Font customFont9 = new Font(Font.FontFamily.TIMES_ROMAN, 9, Font.NORMAL);

			Font customFontBold9 = new Font(BaseFont.createFont("NotoSansJP-Bold.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, fs1.readAllBytes(), null), 9, Font.NORMAL);

			Font customFont10 = new Font(BaseFont.createFont("NotoSansJP-Regular.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, byteArray, null), 10, Font.BOLD);

			Font customFont12 = new Font(BaseFont.createFont("NotoSansJP-Regular.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, byteArray, null), 12, Font.BOLD);
			float threshold = 100; // Adjust this value as needed

			Paragraph title = new Paragraph("RESUME", customFont12);
			title.setAlignment(Element.ALIGN_CENTER);
			document.add(title);
			threshold += 1f;
			Paragraph areaBreak = new Paragraph("     ");
			document.add(areaBreak);

			PdfPTable pdfPTable1 = new PdfPTable(11);
			pdfPTable1.setWidthPercentage(100);
			pdfPTable1.setWidths(new float[] { 8.58f, 4f, 6f, 3f, 3f, 5f, 4f, 5f, 4f, 3f, 4f });

			Paragraph profile = new Paragraph("PROFILE", customFont10);
			PdfPCell pdfPCell1 = new PdfPCell(profile);
			pdfPCell1.setBackgroundColor(customColor);
			pdfPCell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell1.setBorder(0);
			pdfPCell1.setRowspan(2);
			pdfPCell1.setBorderWidthTop(0.6f);
			pdfPCell1.setBorderWidthRight(0.6f);
			pdfPCell1.setBorderWidthLeft(0.6f);
			pdfPCell1.setBorderWidthBottom(0.3f);

			Paragraph name = new Paragraph("NAME: ", customFontBold9);
			PdfPCell pdfPCell2 = new PdfPCell(name);

			pdfPCell2.setBorder(0);
			pdfPCell2.setPaddingLeft(6f);
			pdfPCell2.setPaddingTop(4f);
			pdfPCell2.setBorderWidthTop(0.5f);

			String firstName = employeeMaster.getFirstName();
			String middleName = employeeMaster.getMiddleName() != null && !employeeMaster.getMiddleName().isEmpty()
					? " " + employeeMaster.getMiddleName()
					: "";
			String lastName = employeeMaster.getLastName() != null && !employeeMaster.getLastName().isEmpty()
					? " " + employeeMaster.getLastName()
					: "";

			Paragraph name1 = new Paragraph(firstName + middleName + lastName, customFont9);
			PdfPCell pdfPCell3 = new PdfPCell(name1);
			pdfPCell3.setBorder(0);
			pdfPCell3.setPaddingTop(4f);
			pdfPCell3.setBorderWidthTop(0.5f);

			Paragraph age = new Paragraph("AGE: ", customFontBold9);
			PdfPCell pdfPCell4 = new PdfPCell(age);

			pdfPCell4.setBorder(0);
			pdfPCell4.setPaddingTop(4f);
			pdfPCell4.setBorderWidthTop(0.5f); // Top border

			Paragraph age1 = new Paragraph(employeeMaster.getAge() != null ? employeeMaster.getAge().toString() : "",
					customFont9);
			PdfPCell pdfPCell5 = new PdfPCell(age1);
			pdfPCell5.setPaddingTop(4f);
			pdfPCell5.setBorder(0);
			pdfPCell5.setBorderWidthTop(0.5f); // Top border

			Paragraph gender = new Paragraph("GENDER: ", customFontBold9);
			PdfPCell pdfPCell6 = new PdfPCell(gender);
			pdfPCell6.setPaddingTop(4f);
			pdfPCell6.setBorder(0);
			pdfPCell6.setBorderWidthTop(0.5f); // Top border

			Paragraph gender1 = new Paragraph(
					employeeMaster.getGender() != null && !employeeMaster.getGender().isEmpty()
							? employeeMaster.getGender()
							: "",
					customFont9);
			PdfPCell pdfPCell7 = new PdfPCell(gender1);
			pdfPCell7.setPaddingTop(4f);
			pdfPCell7.setBorder(0);
			pdfPCell7.setBorderWidthTop(0.5f); // Top border
			Paragraph nationality = new Paragraph("NATIONALITY:", customFontBold9);
			PdfPCell pdfPCell8 = new PdfPCell(nationality);
			pdfPCell8.setBorder(0);
			pdfPCell8.setColspan(2);
			pdfPCell8.setPaddingTop(4f);
			pdfPCell8.setBorderWidthTop(0.5f); // Top border
			
			
			Paragraph nationality1 = new Paragraph(
					employeeMaster.getNationality() != null && !employeeMaster.getNationality().isEmpty()
							? employeeMaster.getNationality()
							: "",
					customFont9);
			PdfPCell pdfPCell9 = new PdfPCell(nationality1);
			pdfPCell9.setColspan(2);
			pdfPCell9.setBorder(0);
			pdfPCell9.setPaddingTop(4f);
			pdfPCell9.setBorderWidthTop(0.5f); // Top border
			pdfPCell9.setBorderWidthRight(0.5f);

			Paragraph add = new Paragraph("ADD: ", customFontBold9);
			PdfPCell pdfPCell10 = new PdfPCell(add);
			pdfPCell10.setBorder(0);
			pdfPCell10.setPaddingBottom(8f);
		    pdfPCell10.setBorderWidthBottom(0.3f);
			pdfPCell10.setPaddingLeft(6f);
			pdfPCell10.setPaddingTop(4f);

			String outerEmpAdd = employeeMaster.getAddress();
			String postalCode = employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode().toString() : "";
			String city = employeeMaster.getCity() != null ? ", " + employeeMaster.getCity() : "";
			String state = employeeMaster.getState() != null ? ", " + employeeMaster.getState() : "";
			
			
			//Paragraph add1 = new Paragraph(postalCode + city + state, customFont9);
			Paragraph add1 =null;			
			if(isOuterEmp)
			{
				add1=new Paragraph(outerEmpAdd,customFont9);
			}else {
				add1=new Paragraph(postalCode + city + state, customFont9);
			}			
			PdfPCell pdfPCell11 = new PdfPCell(add1);
			pdfPCell11.setBorder(0);
			pdfPCell11.setColspan(5);
		    pdfPCell11.setBorderWidthBottom(0.3f);
			pdfPCell11.setPaddingTop(4f);

			Paragraph nearStn = new Paragraph("NEAREST STATION: ", customFontBold9);
			PdfPCell pdfPCell12 = new PdfPCell(nearStn);
			pdfPCell12.setBorder(0);
			pdfPCell12.setColspan(2);
			pdfPCell12.setPaddingBottom(8f);
		    pdfPCell12.setBorderWidthBottom(0.3f);
			pdfPCell12.setPaddingTop(4f);

			Paragraph nearStn1 = new Paragraph(
					employeeMaster.getNearestStation() != null && !employeeMaster.getNearestStation().isEmpty()
							? employeeMaster.getNearestStation()
							: "",
					customFont9);
			PdfPCell pdfPCell13 = new PdfPCell(nearStn1);
			pdfPCell13.setBorder(0);
			pdfPCell13.setColspan(2);
			pdfPCell13.setPaddingBottom(8f);
			pdfPCell13.setBorderWidthBottom(0.3f);
			pdfPCell13.setBorderWidthRight(0.5f);

			// Add cells to table
			pdfPTable1.addCell(pdfPCell1);
			pdfPTable1.addCell(pdfPCell2);
			pdfPTable1.addCell(pdfPCell3);
			pdfPTable1.addCell(pdfPCell4);
			pdfPTable1.addCell(pdfPCell5);
			pdfPTable1.addCell(pdfPCell6);
			pdfPTable1.addCell(pdfPCell7);
			pdfPTable1.addCell(pdfPCell8);
			pdfPTable1.addCell(pdfPCell9);
			pdfPTable1.addCell(pdfPCell10);
			pdfPTable1.addCell(pdfPCell11);
			pdfPTable1.addCell(pdfPCell12);
			pdfPTable1.addCell(pdfPCell13);

			document.add(pdfPTable1);
			threshold += 2f;

			PdfPTable pdfPTable2 = new PdfPTable(4);
			pdfPTable2.setWidthPercentage(100);
			pdfPTable2.setWidths(new float[] { 5.02f, 8f, 8f, 8f });

			Paragraph certification = new Paragraph("CERTIFICATION", customFont10);
			PdfPCell pdfPCell20 = new PdfPCell(certification);
			pdfPCell20.setBackgroundColor(customColor);
			pdfPCell20.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell20.setBorder(0);
			pdfPCell20.setBorderWidthRight(0.6f);
			pdfPCell20.setBorderWidthLeft(0.6f);
			pdfPCell20.setBorderWidthBottom(0.3f);
			pdfPCell20.setBorderWidthTop(0.3f);

			pdfPCell20.setRowspan(2);
			pdfPTable2.addCell(pdfPCell20);
			//List<SkillsMaster> skills = employeeMaster.getSkillsMaster();
			
			List<SkillsMaster> skills;
			if(isOuterEmp) {
				skills = skillRepo.findByOuterEmployeeId(employeeId);
			}else {
				skills = employeeMaster.getSkillsMaster();
			}
			
			if (skills != null && !skills.isEmpty()) {
				List<String> langcert = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty()
								&& i.getDegreeCertification() != null && !i.getDegreeCertification().isEmpty())
						.map(i -> i.getLanguageType()+" = "+i.getDegreeCertification()).collect(Collectors.toList());

				Paragraph space = new Paragraph(" ");

				List<String> techcert = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty() && i.getTechDegree() != null
								&& !i.getTechDegree().isEmpty())
						.map(i -> i.getTechSkillName() + " = " +  i.getTechDegree() ).collect(Collectors.toList());
				if (techcert != null && !techcert.isEmpty()) {
					Paragraph techCert = new Paragraph("TECHNICAL CERTIFICATION: ", customFontBold9);
					PdfPCell pdfPCell23 = new PdfPCell(techCert);
					pdfPCell23.setBorder(0);
					pdfPCell23.setPaddingTop(8f);
					pdfPCell23.setColspan(1);
					pdfPCell23.setMinimumHeight(30f);
					pdfPCell23.setPaddingLeft(6f);
					pdfPCell23.setBorderWidthTop(0.3f);
					

					String tccert = techcert.get(0);
					for (int i = 1; i < techcert.size(); i++)
						tccert += ", " + techcert.get(i);

					Paragraph techCertinfo = new Paragraph(tccert, customFont9);
					PdfPCell pdfPCell24 = new PdfPCell(techCertinfo);
					pdfPCell24.setBorder(0);
					pdfPCell24.setColspan(2);
					pdfPCell24.setPaddingTop(8f);
					pdfPCell24.setBorderWidthTop(0.3f);
					pdfPCell24.setBorderWidthRight(0.5f);
					pdfPTable2.addCell(pdfPCell23);
					pdfPTable2.addCell(pdfPCell24);
				}

				if (langcert != null && !langcert.isEmpty()) {
					Paragraph jpCert = new Paragraph("LANGUAGE CERTIFICATION: ", customFontBold9);
					PdfPCell pdfPCell21 = new PdfPCell(jpCert);
					pdfPCell21.setBorder(0);
					pdfPCell21.setColspan(1);
					pdfPCell21.setMinimumHeight(26f);
					pdfPCell21.setBorderWidthBottom(0.3f);

					pdfPCell21.setPaddingLeft(6f);
					String lgcert = langcert.get(0);
					for (int i = 1; i < langcert.size(); i++)
						lgcert += ", " + langcert.get(i);

					Paragraph jpCertinfo = new Paragraph(lgcert, customFont9);
					PdfPCell pdfPCell22 = new PdfPCell(jpCertinfo);
					pdfPCell22.setBorder(0);
					pdfPCell22.setColspan(2);
					pdfPCell22.setBorderWidthBottom(0.3f);
					pdfPCell22.setBorderWidthRight(0.5f);
					pdfPTable2.addCell(pdfPCell21);
					pdfPTable2.addCell(pdfPCell22);
				}

			}

			document.add(pdfPTable2);
			threshold += 5f;

			PdfPTable pdfPTable3 = new PdfPTable(2);
			pdfPTable3.setWidthPercentage(100);
			pdfPTable3.setWidths(new float[] { 6.28f, 30f });

			Paragraph exp = new Paragraph("EXPERIENCE", customFont10);
			PdfPCell pdfPCell31 = new PdfPCell(exp);
			pdfPCell31.setMinimumHeight(30f);
			pdfPCell31.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell31.setBackgroundColor(customColor);
			pdfPCell31.setBorder(0);
			pdfPCell31.setBorderWidthRight(0.6f);
			pdfPCell31.setBorderWidthLeft(0.6f);
			pdfPCell31.setBorderWidthBottom(0.3f);
			pdfPCell31.setBorderWidthTop(0.3f);
			pdfPCell31.setColspan(1);

			String exp1 = "";
			Long jpnExpYears = 0l;
			Long indExpYears = 0l;
			Long jpnExpMonths = 0l;
			Long indExpMonths = 0l;
			
			List<WorkHistoryMaster> whml;
			if(isOuterEmp) {
				 whml = workHistRepo.getOuterEmployeeWorkHistory(employeeId);
			}else {
				 whml = employeeMaster.getWorkHistoryMaster();
			}
			
			for (WorkHistoryMaster i : whml) {
			    if (i.getWorkPlace() != null && !i.getWorkPlace().isEmpty() && i.getProjectTimeFrom() != null
			            && i.getProjectTimeTo() != null) {

			        long diffInMillies = Math.abs(i.getProjectTimeTo().getTime() - i.getProjectTimeFrom().getTime());
			        long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

			        // Convert days into years and months
			        long years = diff / 365;  // Approximate 365 days per year
			        long remainingDays = diff % 365;
			        long months = remainingDays / 30;  // Approximate 30 days per month

			        if (i.getWorkPlace().equalsIgnoreCase("India")) {
			            indExpYears += years;
			            indExpMonths += months;
			            
			          
			            if (indExpMonths >= 12) {
			                indExpYears += indExpMonths / 12; 
			                indExpMonths = indExpMonths % 12; 
			            }
			        } else if (i.getWorkPlace().equalsIgnoreCase("Japan")) {
			            jpnExpYears += years;
			            jpnExpMonths += months;
			            
			            if (jpnExpMonths >= 12) {
			                jpnExpYears += jpnExpMonths / 12;
			                jpnExpMonths = jpnExpMonths % 12;
			            }
			        }

			    }
			}
			
			// First, calculate the total experience by summing the years and months for Japan and India
			long totalYears = jpnExpYears + indExpYears; 
			long totalMonths = jpnExpMonths + indExpMonths;

			// If the total months exceed 12 (i.e., more than a year), convert it to years and months
			if (totalMonths >= 12) {
			    totalYears += totalMonths / 12;  // Convert extra months into years
			    totalMonths = totalMonths % 12;  // Get the remaining months
			}

			System.out.println("EXPJPN: " + jpnExpYears + " years, " + jpnExpMonths + " months");
			System.out.println("EXPIND: " + indExpYears + " years, " + indExpMonths + " months");
			
			exp1 += totalYears+ " Years "+ totalMonths + " Months" + " （ JAPAN EXP ： " + jpnExpYears + " Years " + jpnExpMonths + " Months； INDIA EXP ： " + indExpYears + " Years " + indExpMonths + " Months ）";

			// Create a Paragraph with the formatted experience string
			Paragraph expInfo = new Paragraph(exp1, customFont9);
			PdfPCell pdfPCell32 = new PdfPCell(expInfo);
			pdfPCell32.setBorder(0);
			pdfPCell32.setBorderWidthBottom(0.3f);
			pdfPCell32.setBorderWidthTop(0.3f);
			pdfPCell32.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell32.setColspan(2);
			pdfPCell32.setPaddingLeft(6f);
			pdfPCell32.setBorderWidthRight(0.5f);
			pdfPTable3.addCell(pdfPCell31);
			pdfPTable3.addCell(pdfPCell32);
			document.add(pdfPTable3);
			threshold += 2f;

			if (skills != null && !skills.isEmpty()) {

				List<SkillsMaster> langcertObj = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty())
						.collect(Collectors.toList());

				if (langcertObj != null && !langcertObj.isEmpty()) {
					PdfPTable pdfPTable4 = new PdfPTable(4);
					pdfPTable4.setWidthPercentage(100);
					pdfPTable4.setWidths(new float[] { 15.69f, 25f, 25f, 25f });

					Paragraph languages = new Paragraph("LANGUAGES 	", customFont10);
					PdfPCell pdfPCell41 = new PdfPCell(languages);
					pdfPCell41.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell41.setBackgroundColor(customColor);
					pdfPCell41.setBorder(0);
					pdfPCell41.setBorderWidthRight(0.6f);
					pdfPCell41.setBorderWidthLeft(0.6f);
					pdfPCell41.setBorderWidthTop(0.3f);
					pdfPCell41.setBorderWidthBottom(0.3f);
					pdfPCell41.setRowspan(langcertObj.size() + 1);

					Paragraph langName = new Paragraph("LANGUAGE NAME", customFontBold9);
					PdfPCell pdfPCell42 = new PdfPCell(langName);
					pdfPCell42.setBorder(0);
					pdfPCell42.setBackgroundColor(customColor);
					pdfPCell42.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell42.setMinimumHeight(15f);
					pdfPCell42.setBorderWidthTop(0.3f);

					Paragraph langCert = new Paragraph("CERTIFICATION", customFontBold9);
					PdfPCell pdfPCell43 = new PdfPCell(langCert);
					pdfPCell43.setBorder(0);
					pdfPCell43.setBackgroundColor(customColor);
					pdfPCell43.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell43.setMinimumHeight(15f);
					pdfPCell43.setBorderWidthTop(0.3f);

					Paragraph langSkillLvl = new Paragraph("SKILL LEVEL", customFontBold9);
					PdfPCell pdfPCell44 = new PdfPCell(langSkillLvl);
					pdfPCell44.setBorder(0);
					pdfPCell44.setBackgroundColor(customColor);
					pdfPCell44.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell44.setMinimumHeight(15f);
					pdfPCell44.setBorderWidthTop(0.3f);
					pdfPCell44.setBorderWidthRight(0.5f);
					pdfPTable4.addCell(pdfPCell41);
					pdfPTable4.addCell(pdfPCell42);
					pdfPTable4.addCell(pdfPCell43);
					pdfPTable4.addCell(pdfPCell44);
					threshold += 1f;

					for (int i = 0; i < langcertObj.size(); i++) {
						threshold += 1f;
						Paragraph eng = new Paragraph(langcertObj.get(i).getLanguageType(), customFont9);
						PdfPCell pdfPCell45 = new PdfPCell(eng);
						pdfPCell45.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell45.setBorderWidthBottom(0.3f);
						pdfPCell45.setHorizontalAlignment(Element.ALIGN_CENTER);
						// pdfPCell45.setPaddingTop(4f);
						pdfPCell45.setVerticalAlignment(Element.ALIGN_MIDDLE);

						pdfPCell45.setMinimumHeight(23f);
						pdfPTable4.addCell(pdfPCell45);

						Paragraph eng1 = new Paragraph(langcertObj.get(i).getDegreeCertification() != null
								&& !langcertObj.get(i).getDegreeCertification().isEmpty()
										? langcertObj.get(i).getDegreeCertification()
										: "N.A",
								customFont9);
						PdfPCell pdfPCell46 = new PdfPCell(eng1);
						pdfPCell46.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell46.setBorderWidthBottom(0.3f);
						// pdfPCell46.setPaddingTop(4f);
						pdfPCell46.setVerticalAlignment(Element.ALIGN_MIDDLE);

						pdfPCell46.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell46.setMinimumHeight(23f);
						pdfPTable4.addCell(pdfPCell46);

						Integer reading = langcertObj.get(i).getReading() != null ? langcertObj.get(i).getReading() : 0;
						Integer writing = langcertObj.get(i).getWriting() != null ? langcertObj.get(i).getWriting() : 0;
						Integer speaking = langcertObj.get(i).getSpeaking() != null ? langcertObj.get(i).getSpeaking()
								: 0;

						Integer avg = (reading + writing + speaking) / 3;
						
						String languageLevel = "";
						if(avg == 0 ) {
							languageLevel = "N.A";
						}
						else if(avg == 1) {
							languageLevel = "Beginner";
						}
						else if(avg == 2) {
							languageLevel = "Intermediate";
						}
						else if(avg == 3) {
							languageLevel = "Advanced";
						}else {
							languageLevel = "N.A";
						}

						Paragraph eng2 = new Paragraph(languageLevel, customFont9);
						PdfPCell pdfPCell47 = new PdfPCell(eng2);
						pdfPCell47.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell47.setBorderWidthBottom(0.3f);
						// pdfPCell47.setPaddingTop(4f);
						pdfPCell47.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell47.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell47.setMinimumHeight(23f);
						pdfPCell47.setBorderWidthRight(0.5f);
						pdfPTable4.addCell(pdfPCell47);
					}

					document.add(pdfPTable4);

				}

				List<SkillsMaster> techObj = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty())
						.collect(Collectors.toList());

				if (techObj != null && !techObj.isEmpty()) {
					PdfPTable pdfPTable5 = new PdfPTable(4);
					pdfPTable5.setWidthPercentage(100);
					pdfPTable5.setWidths(new float[] { 20.1f, 32f, 32f, 32f });

					Paragraph techSkillsHead = new Paragraph("TECH SKILLS", customFont10);
					PdfPCell pdfPCell51 = new PdfPCell(techSkillsHead);
					pdfPCell51.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell51.setBackgroundColor(customColor);
					pdfPCell51.setBorder(0);
					pdfPCell51.setBorderWidthRight(0.6f);
					pdfPCell51.setBorderWidthLeft(0.6f);
					pdfPCell51.setBorderWidthBottom(0.3f);
					pdfPCell51.setBorderWidthTop(0.3f);
					pdfPCell51.setRowspan(techObj.size() + 1);

					Paragraph technology = new Paragraph("TECHNOLOGY", customFontBold9);
					PdfPCell pdfPCell52 = new PdfPCell(technology);
					pdfPCell52.setBorder(0);
					pdfPCell52.setBackgroundColor(customColor);
					pdfPCell52.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell52.setMinimumHeight(15f);
					pdfPCell52.setBorderWidthTop(0.3f);

					Paragraph techSkills = new Paragraph("SKILLS", customFontBold9);
					PdfPCell pdfPCell53 = new PdfPCell(techSkills);
					pdfPCell53.setBorder(0);
					pdfPCell53.setBackgroundColor(customColor);
					pdfPCell53.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell53.setMinimumHeight(15f);
					pdfPCell53.setBorderWidthTop(0.3f);

					Paragraph techExp = new Paragraph("EXP", customFontBold9);
					PdfPCell pdfPCell54 = new PdfPCell(techExp);
					pdfPCell54.setBorder(0);
					pdfPCell54.setBackgroundColor(customColor);
					pdfPCell54.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell54.setMinimumHeight(15f);
					pdfPCell54.setBorderWidthTop(0.3f);
					pdfPCell54.setBorderWidthRight(0.5f);

					pdfPTable5.addCell(pdfPCell51);
					pdfPTable5.addCell(pdfPCell52);
					pdfPTable5.addCell(pdfPCell53);
					pdfPTable5.addCell(pdfPCell54);

					threshold += 1f;

					for (int i = 0; i < techObj.size(); i++) {
						PdfPCell pdfPCell56 = new PdfPCell(new Paragraph(techObj.get(i).getTechType(), customFont9));
						pdfPCell56.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell56.setBorderWidthBottom(0.3f);
						pdfPCell56.setMinimumHeight(23f);
						pdfPCell56.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell56.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPTable5.addCell(pdfPCell56);

						PdfPCell pdfPCell57 = new PdfPCell(new Paragraph(techObj.get(i).getTechSkillName() != null
								&& !techObj.get(i).getTechSkillName().isEmpty() ? techObj.get(i).getTechSkillName()
										: "",
								customFont9));
						pdfPCell57.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell57.setBorderWidthBottom(0.3f);
						pdfPCell57.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell57.setMinimumHeight(23f);
						pdfPCell57.setVerticalAlignment(Element.ALIGN_MIDDLE);						
						pdfPTable5.addCell(pdfPCell57);

						PdfPCell pdfPCell58 = new PdfPCell(new Paragraph(techObj.get(i).getTechExperienece() != null
								&& !techObj.get(i).getTechExperienece().isEmpty() ? techObj.get(i).getTechExperienece()
										: "",
								customFont9));
						pdfPCell58.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell58.setBorderWidthBottom(0.3f);
						pdfPCell58.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell58.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell58.setMinimumHeight(23f);
						pdfPCell58.setBorderWidthRight(0.5f);						
						pdfPTable5.addCell(pdfPCell58);
						threshold += 2f;
					}

					document.add(pdfPTable5);
//					for (int i = 0; i < 4; i++) {
//						if (pdfPTable5.getRow(i) != null)
//							for (int j = 0; j < 4; j++) {
//								if (pdfPTable5.getRow(i).getCells()[j] != null) {
//									System.out.println(pdfPTable5.getRow(i).getCells()[j].getBottom() + " "
//											+ pdfPTable5.getRow(i).getCells()[j].getPhrase());
//								} else
//									continue;
//							}
//					}
//				}

			}

			List<WorkHistoryMaster> whm;
			if(isOuterEmp) {
				 whm = workHistRepo.getOuterEmployeeWorkHistory(employeeId);
			}else {
				 whm = employeeMaster.getWorkHistoryMaster();
			}
		//	List<WorkHistoryMaster> whm = employeeMaster.getWorkHistoryMaster();
			List<String> profSum = whm.stream()
					.filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
					.map(i -> i.getProfileSummery()).collect(Collectors.toList());
			if (whm != null && !whm.isEmpty()) {
				if (profSum != null && !profSum.isEmpty()) {
					PdfPTable pdfPTable7 = new PdfPTable(2);
					pdfPTable7.setWidthPercentage(100);
					pdfPTable7.setWidths(new float[] { 10.47f, 50f });
					PdfPCell pdfPCell71 = new PdfPCell(new Paragraph("SELF PROFILE", customFont10));
					pdfPCell71.setBackgroundColor(customColor);
					pdfPCell71.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell71.setBorder(0);
					pdfPCell71.setBorderWidthRight(0.6f);
					pdfPCell71.setBorderWidthBottom(0.3f);
					pdfPCell71.setMinimumHeight(60f);
					pdfPCell71.setBorderWidthTop(0.3f);
				    pdfPCell71.setBorderWidthLeft(0.6f);

					String x = null;
					if (profSum != null && !profSum.isEmpty()) {
						x = whm.stream().filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
								.map(i -> i.getProfileSummery()).collect(Collectors.toList()).get(0);
					} else {
						x = "";
					}
					PdfPCell pdfPCell72 = new PdfPCell(new Paragraph(x, customFont9));
					pdfPCell72.setBorder(0);
					pdfPCell72.setBorderWidthTop(0.3f);
					pdfPCell72.setBorderWidthBottom(0.6f);
					pdfPCell72.setBorderWidthRight(0.5f);
					pdfPTable7.addCell(pdfPCell71);
					pdfPTable7.addCell(pdfPCell72);
					document.add(pdfPTable7);
				}
				document.add(Chunk.NEWLINE);

				List<WorkHistoryMaster> whm1 = whm.stream()
						.filter(i -> i.getProjectName() != null && !i.getProjectName().isEmpty())
						.collect(Collectors.toList());

				whm1.sort(Comparator.nullsLast(Comparator
						.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
				Collections.reverse(whm1);
				if (whm1 != null && !whm1.isEmpty()) {
					Paragraph title1 = new Paragraph("PROFESSIONAL EXPERIENCE", customFont12);
					title1.setAlignment(Element.ALIGN_CENTER);
					document.add(title1);

					Paragraph space = new Paragraph(" ", customFont9);
					space.setAlignment(Element.ALIGN_CENTER);
					document.add(space);

					PdfPTable pdfPTable8 = new PdfPTable(4);
					pdfPTable8.setTableEvent(new BorderEvent());
					pdfPTable8.setWidthPercentage(100);
					pdfPTable8.setWidths(new float[] { 18f, 30f, 30f, 30f });
					PdfPCell pdfPCell801 = new PdfPCell(new Paragraph("DURATION", customFont10));
					pdfPCell801.setBackgroundColor(customColor);
					pdfPCell801.setMinimumHeight(20f);
					pdfPCell801.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell801.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell801.setBorderWidthRight(0.2f);

					PdfPCell pdfPCell802 = new PdfPCell(new Paragraph("EXPERIENCE DETAILS", customFont10));
					pdfPCell802.setBackgroundColor(customColor);
					pdfPCell802.setBorderWidthLeft(0.2f);
					pdfPCell802.setColspan(3);
					pdfPCell802.setMinimumHeight(20f);
					pdfPCell802.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell802.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPTable8.addCell(pdfPCell801);
					pdfPTable8.addCell(pdfPCell802);
					for (int i = 0; i < whm1.size(); i++) {
						PdfPCell pdfPCell811 = new PdfPCell(new Paragraph(whm1.get(i).getProjectTimeFrom1() != null
								&& !whm1.get(i).getProjectTimeFrom1().isEmpty() ? whm1.get(i).getProjectTimeFrom1()
										: "",
								customFont9));

						pdfPCell811.setBorder(0);
						pdfPCell811.setMinimumHeight(15f);
						pdfPCell811.setBorderWidthLeft(0.4f);
						pdfPCell811.setBorderWidthRight(0.2f);
						pdfPCell811.setBorderWidthTop(0.25f);
						pdfPCell811.setBorderWidthBottom(0);
						pdfPCell811.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell811.setHorizontalAlignment(Element.ALIGN_CENTER);
//						pdfPCell811.setBackgroundColor(customColor);
						Paragraph paragraph1 = new Paragraph();
						paragraph1.add(new Chunk("PROJECT NAME: ", customFontBold9));
						paragraph1.add(new Chunk(whm1.get(i).getProjectName(), customFont9));
						PdfPCell pdfPCell812 = new PdfPCell(paragraph1);
						pdfPCell812.setBorder(0);
						pdfPCell812.setBorderWidthTop(0.25f);
						pdfPCell812.setColspan(2);
						pdfPCell812.setMinimumHeight(20f);
						pdfPCell812.setBorderWidthLeft(0.2f);

						String clientName = whm1.get(i).getClientId() != null ? whm1.get(i).getClient().getClientname()
								: whm1.get(i).getClientName() != null ? whm1.get(i).getClientName() : "";
						Paragraph paragraph7 = new Paragraph();
						paragraph7.add(new Chunk("CLIENT NAME: ", customFontBold9));
						paragraph7.add(new Chunk(clientName, customFont9));
						PdfPCell pdfPCell813 = new PdfPCell(paragraph7);
						pdfPCell813.setBorder(0);
						pdfPCell813.setColspan(2);
						pdfPCell813.setBorderWidthTop(0.25f);
						pdfPCell813.setBorderWidthRight(0.5f);
						pdfPCell813.setMinimumHeight(20f);

						PdfPCell pdfPCell821 = new PdfPCell(new Paragraph("~", customFont9));
						pdfPCell821.setBorderWidthLeft(0.4f);
						pdfPCell821.setBorderWidthRight(0.2f);
						pdfPCell821.setBorderWidthBottom(0);
						pdfPCell821.setBorderWidthTop(0);
						pdfPCell821.setMinimumHeight(20f);
						pdfPCell821.setHorizontalAlignment(Element.ALIGN_CENTER);

						Paragraph paragraph2 = new Paragraph();
						paragraph2.add(new Chunk("OUTLINE: ", customFontBold9));
						String projectDetails = whm1.get(i).getProjectDetail() != null ? whm1.get(i).getProjectDetail()
								: "";
						paragraph2.add(new Chunk(projectDetails, customFont9));
						PdfPCell pdfPCell822 = new PdfPCell(paragraph2);
						pdfPCell822.setBorder(0);
						pdfPCell822.setColspan(3);
						pdfPCell822.setRowspan(2);
						pdfPCell822.setBorderWidthRight(0.5f);
						pdfPCell822.setMinimumHeight(20f);
						pdfPCell822.setBorderWidthLeft(0.2f);

						PdfPCell pdfPCell831 = new PdfPCell(new Paragraph(
								whm1.get(i).getProjectTimeTo1() != null && !whm1.get(i).getProjectTimeTo1().isEmpty()
										? whm1.get(i).getProjectTimeTo1()
										: "",
								customFont9));
						pdfPCell831.setBorderWidthLeft(0.4f);
						pdfPCell831.setBorderWidthRight(0.2f);
						pdfPCell831.setBorderWidthBottom(0);
						pdfPCell831.setBorderWidthTop(0);
						pdfPCell831.setRowspan(2);
						pdfPCell831.setMinimumHeight(15f);
						pdfPCell831.setHorizontalAlignment(Element.ALIGN_CENTER);

						String technologies = whm1.get(i).getTechnicalDescription() != null
								? whm1.get(i).getTechnicalDescription()
								: "";

						Paragraph paragraph3 = new Paragraph();
						paragraph3.add(new Chunk("TECHNOLOGIES: ", customFontBold9));
						paragraph3.add(new Chunk(technologies, customFont9));
						PdfPCell pdfPCell842 = new PdfPCell(paragraph3);
						pdfPCell842.setBorder(0);
						pdfPCell842.setColspan(3);
						pdfPCell842.setBorderWidthRight(0.5f);
						pdfPCell842.setMinimumHeight(20f);
						pdfPCell842.setBorderWidthLeft(0.2f);

						Date joining = whm1.get(i).getProjectTimeFrom();
						Date release = whm1.get(i).getProjectTimeTo();

						if (release == null )
							release = new Date();
						long diffInMillies = Math.abs(release.getTime() - joining.getTime());
						long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
						long year = diff / 365;
						long m = diff % 365;
						m = m / 30;
						m += year * 12;

						PdfPCell pdfPCell851 = new PdfPCell(new Paragraph(m + " Months", customFont9));
						pdfPCell851.setBorderWidthTop(0);
						pdfPCell851.setMinimumHeight(15f);
						pdfPCell851.setBorderWidthLeft(0.4f);
						pdfPCell851.setBorderWidthRight(0.2f);
						pdfPCell851.setBorderWidthBottom(0.25f);
						pdfPCell851.setHorizontalAlignment(Element.ALIGN_CENTER);

						String teamNo = whm1.get(i).getNumberOfPeople() != null
								? whm1.get(i).getNumberOfPeople().toString()
								: "";
						Paragraph paragraph4 = new Paragraph();
						paragraph4.add(new Chunk("TEAM: ", customFontBold9));
						paragraph4.add(new Chunk(teamNo, customFont9));

						PdfPCell pdfPCell852 = new PdfPCell(paragraph4);
						pdfPCell852.setBorder(0);
						pdfPCell852.setBorderWidthBottom(0.25f);
						pdfPCell852.setMinimumHeight(15f);
						pdfPCell852.setBorderWidthLeft(0.2f);

						String role = whm1.get(i).getRole() != null ? whm1.get(i).getRole() : "";
						Paragraph paragraph5 = new Paragraph();
						paragraph5.add(new Chunk("POSITION: ", customFontBold9));
						paragraph5.add(new Chunk(role, customFont9));
						PdfPCell pdfPCell853 = new PdfPCell(paragraph5);
						pdfPCell853.setBorder(0);
						pdfPCell853.setBorderWidthBottom(0.25f);
						pdfPCell853.setMinimumHeight(15f);

						String loc = whm1.get(i).getWorkPlace() != null ? whm1.get(i).getWorkPlace() : "";

						Paragraph paragraph6 = new Paragraph();
						paragraph6.add(new Chunk("LOCATION: ", customFontBold9));
						paragraph6.add(new Chunk(loc, customFont9));
						PdfPCell pdfPCell854 = new PdfPCell(paragraph6);
						pdfPCell854.setBorder(0);
						pdfPCell854.setBorderWidthBottom(0.25f);
						pdfPCell854.setBorderWidthRight(0.5f);
						pdfPCell854.setMinimumHeight(15f);

						pdfPTable8.addCell(pdfPCell811);
						pdfPTable8.addCell(pdfPCell812);
						pdfPTable8.addCell(pdfPCell813);
						pdfPTable8.addCell(pdfPCell821);
						pdfPTable8.addCell(pdfPCell822);
						pdfPTable8.addCell(pdfPCell831);
						pdfPTable8.addCell(pdfPCell842);
						pdfPTable8.addCell(pdfPCell851);
						pdfPTable8.addCell(pdfPCell852);
						pdfPTable8.addCell(pdfPCell853);
						pdfPTable8.addCell(pdfPCell854);

					}
					document.add(pdfPTable8);
//					for (int i = 0; i < 20; i++) {
//						if (pdfPTable8.getRow(i) != null)
//							for (int j = 0; j < 4; j++) {
//								if (pdfPTable8.getRow(i).getCells()[j] != null)
//									System.out.println(pdfPTable8.getRow(i).getCells()[j].getBottom() + " "
//											+ pdfPTable8.getRow(i).getCells()[j].getPhrase());
//								else
//									continue;
//							}
					}
				}

			}
			document.close();
			return outputStream;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	

	public ByteArrayOutputStream generatePdfReportWithTablesforNewFormatForOuterEmployee(String employeeId) {
		try {
			System.out.println(employeeId);
			OuterEmployeeMaster outemployeeMaster = outerEmployeeMasterRepository.findByOutId(employeeId);

			if (outemployeeMaster == null) {
				throw new Exception("Unable to find employee");
			}
			EmployeeMaster employeeMaster = outemployeeMaster.getEmployeeMaster();			

			BaseColor customColor = new BaseColor(255, 240, 250);
			System.out.println(employeeId);
			if (employeeMaster == null) {
				throw new Exception("Unable to find employee");
			}
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

			Document document = new Document();

			// Create PDFWriter instance.
			PdfWriter.getInstance(document, outputStream);

			document.open();

			// "D:\NotoSansJP-VariableFont_wght.ttf"

//				String fontPath = "\"C:\\EmployeeSkillSheet\\src\\main\\resources\\static\\assets\\font\\NotoSansJP-VariableFont_wght.ttf\"";
			//
//				BaseFont notoSansJPBaseFont = BaseFont.createFont(fontPath, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);

			// Create a Font object with Noto Sans JP
			// Font customFont9 = new Font(notoSansJPBaseFont, 9, Font.NORMAL);

			Font customFont9 = new Font(Font.FontFamily.TIMES_ROMAN, 9, Font.NORMAL);

			Font customFontBold9 = new Font(Font.FontFamily.TIMES_ROMAN, 9, Font.BOLD);

			Font customFont10 = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.BOLD);

			Font customFont12 = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);

			Paragraph title = new Paragraph("RESUME", customFont12);
			title.setAlignment(Element.ALIGN_CENTER);
			document.add(title);

			Paragraph areaBreak = new Paragraph("     ");
			document.add(areaBreak);

			PdfPTable pdfPTable1 = new PdfPTable(11);
			pdfPTable1.setWidthPercentage(100);
			pdfPTable1.setWidths(new float[] { 8.58f, 4f, 6f, 3f, 3f, 5f, 4f, 5f, 4f, 3f, 4f });

			Paragraph profile = new Paragraph("PROFILE", customFont10);
			PdfPCell pdfPCell1 = new PdfPCell(profile);
			pdfPCell1.setBackgroundColor(customColor);
			pdfPCell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell1.setBorder(0);
			pdfPCell1.setRowspan(2);
			pdfPCell1.setBorderWidthTop(0.6f);
			pdfPCell1.setBorderWidthRight(0.6f);
			pdfPCell1.setBorderWidthLeft(0.6f);
			pdfPCell1.setBorderWidthBottom(0.3f);

			Paragraph name = new Paragraph("NAME: ", customFontBold9);
			PdfPCell pdfPCell2 = new PdfPCell(name);

			pdfPCell2.setBorder(0);
			pdfPCell2.setPaddingLeft(6f);
			pdfPCell2.setPaddingTop(4f);
			pdfPCell2.setBorderWidthTop(0.5f);
			

			String firstName = employeeMaster.getFirstName();
			String middleName = employeeMaster.getMiddleName() != null && !employeeMaster.getMiddleName().isEmpty()
					? " " + employeeMaster.getMiddleName()
					: "";
			String lastName = employeeMaster.getLastName() != null && !employeeMaster.getLastName().isEmpty()
					? " " + employeeMaster.getLastName()
					: "";

			Paragraph name1 = new Paragraph(firstName + middleName + lastName, customFont9);
			PdfPCell pdfPCell3 = new PdfPCell(name1);
			pdfPCell3.setBorder(0);
			pdfPCell3.setPaddingLeft(6f);
			pdfPCell3.setPaddingTop(4f);
			pdfPCell3.setBorderWidthTop(0.5f);
			
    
			
			Paragraph age = new Paragraph("AGE: ", customFontBold9);
			PdfPCell pdfPCell4 = new PdfPCell(age);

			pdfPCell4.setBorder(0);
			pdfPCell4.setPaddingLeft(6f);
			pdfPCell4.setPaddingTop(4f);
			pdfPCell4.setBorderWidthTop(0.5f);

			Paragraph age1 = new Paragraph(employeeMaster.getAge() != null ? employeeMaster.getAge().toString() : "",
					customFont9);
			PdfPCell pdfPCell5 = new PdfPCell(age1);

			pdfPCell5.setBorder(0);
			pdfPCell5.setPaddingLeft(6f);
			pdfPCell5.setPaddingTop(4f);
			pdfPCell5.setBorderWidthTop(0.5f);

			Paragraph gender = new Paragraph("GENDER: ", customFontBold9);
			PdfPCell pdfPCell6 = new PdfPCell(gender);

			pdfPCell6.setBorder(0);
			pdfPCell6.setPaddingLeft(6f);
			pdfPCell6.setPaddingTop(4f);
			pdfPCell6.setBorderWidthTop(0.5f);

			Paragraph gender1 = new Paragraph(
					employeeMaster.getGender() != null && !employeeMaster.getGender().isEmpty()
							? employeeMaster.getGender()
							: "",
					customFont9);
			PdfPCell pdfPCell7 = new PdfPCell(gender1);

			pdfPCell7.setBorder(0);
			pdfPCell7.setPaddingLeft(6f);
			pdfPCell7.setPaddingTop(4f);
			pdfPCell7.setBorderWidthTop(0.5f);

//			Paragraph nationality = new Paragraph("NATIONALITY:", customFontBold9);
//			PdfPCell pdfPCell8 = new PdfPCell(nationality);
//			pdfPCell8.setBorder(0);
//			pdfPCell8.setColspan(2);
//			pdfPCell8.setPaddingTop(4f);
//			pdfPCell8.setPaddingLeft(6f);			
//			pdfPCell8.setBorderWidthTop(0.5f);
			

//			// Nationality value
//			Paragraph nationality1 = new Paragraph(
//			    employeeMaster.getNationality() != null && !employeeMaster.getNationality().isEmpty()
//			        ? employeeMaster.getNationality()
//			        : "",
//			    customFont9
//			);
//
//			// Adjust line spacing for the Paragraph
//			nationality1.setLeading(12f, 1.5f); 
//
//			// Create the PdfPCell for nationality value
//			PdfPCell pdfPCell9 = new PdfPCell(nationality1);
//			pdfPCell9.setBorder(0);
//			pdfPCell9.setPaddingTop(6f); 
//			pdfPCell9.setPaddingLeft(6f);
//			pdfPCell9.setPaddingBottom(6f); 
//			pdfPCell9.setBorderWidthTop(0.5f); 
//
//			// Empty cell for additional space or layout balance
//			Paragraph nationality2 = new Paragraph("\u00A0", customFont9); 
//			PdfPCell pdfPCell91 = new PdfPCell(nationality2);
//			pdfPCell91.setBorder(0); 
//			pdfPCell91.setPaddingTop(6f); 
//			pdfPCell91.setPaddingLeft(6f);
//			pdfPCell91.setPaddingBottom(6f); 
//			pdfPCell91.setBorderWidthTop(0.5f); 
//
//			// Add cells to the table
//			PdfPTable table = new PdfPTable(2); 
//			table.addCell(pdfPCell8); 
//			table.addCell(pdfPCell9); 
//			table.addCell(pdfPCell91); 

			
			
			Paragraph nationality = new Paragraph("NATIONALITY:", customFontBold9);
			PdfPCell pdfPCell8 = new PdfPCell(nationality);
			pdfPCell8.setBorder(0);
			pdfPCell8.setColspan(2);
			pdfPCell8.setPaddingTop(4f);
			pdfPCell8.setBorderWidthTop(0.5f); // Top border
			
			
			Paragraph nationality1 = new Paragraph(
					employeeMaster.getNationality() != null && !employeeMaster.getNationality().isEmpty()
							? employeeMaster.getNationality()
							: "",
					customFont9);
			PdfPCell pdfPCell9 = new PdfPCell(nationality1);
			pdfPCell9.setColspan(2);
			pdfPCell9.setBorder(0);
			pdfPCell9.setPaddingTop(4f);
			pdfPCell9.setBorderWidthTop(0.5f); // Top border
			pdfPCell9.setBorderWidthRight(0.5f);
			

			Paragraph add = new Paragraph("ADD: ", customFontBold9);
			PdfPCell pdfPCell10 = new PdfPCell(add);
			pdfPCell10.setBorder(0);
			pdfPCell10.setBorderWidthBottom(0.6f);

			Paragraph add1 = new Paragraph(employeeMaster.getAddress() != null && !employeeMaster.getAddress().isEmpty()
					? employeeMaster.getAddress()
					: "", customFont9);
			PdfPCell pdfPCell11 = new PdfPCell(add1);
			pdfPCell11.setBorder(0);
			pdfPCell11.setColspan(5);
			pdfPCell11.setBorderWidthBottom(0.6f);

			Paragraph nearStn = new Paragraph("NEAREST STATION: ", customFontBold9);
			PdfPCell pdfPCell12 = new PdfPCell(nearStn);
			pdfPCell12.setBorder(0);
			pdfPCell12.setColspan(2);
			pdfPCell12.setBorderWidthBottom(0.6f);

			Paragraph nearStn1 = new Paragraph(
					employeeMaster.getNearestStation() != null && !employeeMaster.getNearestStation().isEmpty()
							? employeeMaster.getNearestStation()
							: "",
					customFont9);
			PdfPCell pdfPCell13 = new PdfPCell(nearStn1);
			pdfPCell13.setBorder(0);
			pdfPCell13.setColspan(2);
			pdfPCell13.setBorderWidthBottom(0.6f);
			pdfPCell13.setPaddingBottom(8f);
			pdfPCell13.setBorderWidthBottom(0.3f);
			pdfPCell13.setBorderWidthRight(0.5f);

			// Add cells to table
			pdfPTable1.addCell(pdfPCell1);
			pdfPTable1.addCell(pdfPCell2);
			pdfPTable1.addCell(pdfPCell3);
			pdfPTable1.addCell(pdfPCell4);
			pdfPTable1.addCell(pdfPCell5);
			pdfPTable1.addCell(pdfPCell6);
			pdfPTable1.addCell(pdfPCell7);
			pdfPTable1.addCell(pdfPCell8);
			pdfPTable1.addCell(pdfPCell9);
			//pdfPTable1.addCell(pdfPCell91);
			pdfPTable1.addCell(pdfPCell10);
			pdfPTable1.addCell(pdfPCell11);
			pdfPTable1.addCell(pdfPCell12);
			pdfPTable1.addCell(pdfPCell13);

			document.add(pdfPTable1);

			PdfPTable pdfPTable2 = new PdfPTable(4);
			pdfPTable2.setWidthPercentage(100);
			pdfPTable2.setWidths(new float[] { 5.02f, 8f, 8f, 8f });

			Paragraph certification = new Paragraph("CERTIFICATION", customFont10);
			PdfPCell pdfPCell20 = new PdfPCell(certification);
			pdfPCell20.setBackgroundColor(customColor);
			pdfPCell20.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell20.setBorder(0);
			pdfPCell20.setBorderWidthRight(0.6f);
            pdfPCell20.setBorderWidthLeft(0.6f);
			pdfPCell20.setBorderWidthBottom(0.6f);
			pdfPCell20.setBorderWidthTop(0.3f);
			pdfPCell20.setRowspan(2);
			pdfPTable2.addCell(pdfPCell20);			
			//List<SkillsMaster> skills = employeeMaster.getSkillsMaster();
			List<SkillsMaster> skills = skillRepo.findByOuterEmployeeId(employeeId);
			if (skills != null && !skills.isEmpty()) {
				List<String> langcert = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty()
								&& i.getDegreeCertification() != null && !i.getDegreeCertification().isEmpty())
						.map(i -> i.getLanguageType() + " = " + i.getDegreeCertification()).collect(Collectors.toList());

				Paragraph space = new Paragraph(" ");

				List<String> techcert = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty() && i.getTechDegree() != null
								&& !i.getTechDegree().isEmpty())
						.map(i -> i.getTechSkillName() + " = " + i.getTechDegree()).collect(Collectors.toList());
				if (techcert != null && !techcert.isEmpty()) {
					Paragraph techCert = new Paragraph("TECHNICAL CERTIFICATION: ", customFontBold9);
					PdfPCell pdfPCell23 = new PdfPCell(techCert);
					pdfPCell23.setBorder(0);
					pdfPCell23.setColspan(1);
					pdfPCell23.setMinimumHeight(30f);
					pdfPCell23.setPaddingLeft(6f);
					pdfPCell23.setPaddingTop(8f);
					pdfPCell23.setBorderWidthTop(0.3f);

					String tccert = techcert.get(0);
					for (int i = 1; i < techcert.size(); i++)
						tccert += " ," + techcert.get(i);

					Paragraph techCertinfo = new Paragraph(tccert, customFont9);
					PdfPCell pdfPCell24 = new PdfPCell(techCertinfo);
					pdfPCell24.setBorder(0);
					pdfPCell24.setColspan(2);
					pdfPCell24.setPaddingTop(8f);
					pdfPCell24.setBorderWidthTop(0.3f);
					pdfPCell24.setBorderWidthRight(0.5f);

					pdfPTable2.addCell(pdfPCell23);
					pdfPTable2.addCell(pdfPCell24);
				}

				if (langcert != null && !langcert.isEmpty()) {
					Paragraph jpCert = new Paragraph("LANGUAGE CERTIFICATION: ", customFontBold9);
					PdfPCell pdfPCell21 = new PdfPCell(jpCert);
					pdfPCell21.setBorder(0);
					pdfPCell21.setColspan(1);
					pdfPCell21.setMinimumHeight(30f);
					pdfPCell21.setBorderWidthBottom(0.6f);
					pdfPCell21.setPaddingLeft(6f);
					String lgcert = langcert.get(0);
					for (int i = 1; i < langcert.size(); i++)
						lgcert += " ," + langcert.get(i);

					Paragraph jpCertinfo = new Paragraph(lgcert, customFont9);
					PdfPCell pdfPCell22 = new PdfPCell(jpCertinfo);
					pdfPCell22.setBorder(0);
					pdfPCell22.setColspan(2);
					pdfPCell22.setBorderWidthBottom(0.3f);
					pdfPCell22.setBorderWidthRight(0.5f);

					pdfPTable2.addCell(pdfPCell21);
					pdfPTable2.addCell(pdfPCell22);
				}

			}

			document.add(pdfPTable2);

			PdfPTable pdfPTable3 = new PdfPTable(2);
			pdfPTable3.setWidthPercentage(100);
			pdfPTable3.setWidths(new float[] { 6.27f, 30f });

			Paragraph exp = new Paragraph("EXPERIENCE", customFont10);
			PdfPCell pdfPCell31 = new PdfPCell(exp);
			pdfPCell31.setMinimumHeight(30f);
			pdfPCell31.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell31.setBackgroundColor(customColor);
			pdfPCell31.setBorder(0);
			pdfPCell31.setBorderWidthRight(0.6f);
            pdfPCell31.setBorderWidthLeft(0.6f);
            pdfPCell31.setBorderWidthBottom(0.3f);			
            pdfPCell31.setBorderWidthTop(0.3f);
			pdfPCell31.setColspan(1);

//			String exp1 = employeeMaster.getCurrent_experience() != null ? employeeMaster.getCurrent_experience() : "0";
//			if (exp1.contains("YEARS") || exp1.contains("years") || exp1.contains("Years"))
//				exp1 += " （JAPAN EXP：＿＿＿＿Yrs；　INDIA EXP：＿＿＿Yrs）";
//			else
//				exp1 += " YEARS （JAPAN EXP：＿＿＿＿Yrs；　INDIA EXP：＿＿＿Yrs）";  
//			Paragraph expInfo = new Paragraph(exp1, customFont9);
//			PdfPCell pdfPCell32 = new PdfPCell(expInfo);
//			pdfPCell32.setBorder(0);
//			pdfPCell32.setBorderWidthBottom(0.6f);
//			pdfPCell32.setVerticalAlignment(Element.ALIGN_MIDDLE);
//			pdfPCell32.setColspan(2);
//
//			pdfPTable3.addCell(pdfPCell31);
//			pdfPTable3.addCell(pdfPCell32);
//			document.add(pdfPTable3);
			
			String exp1 = "";
			Long jpnExpYears = 0l;
			Long indExpYears = 0l;
			Long jpnExpMonths = 0l;
			Long indExpMonths = 0l;
			Long outerEmpId=Long.parseLong(employeeId);
			for (WorkHistoryMaster i : workHistRepo.getOuterEmployee(outerEmpId)) {
			    if (i.getWorkPlace() != null && !i.getWorkPlace().isEmpty() && i.getProjectTimeFrom() != null
			            && i.getProjectTimeTo() != null) {

			        long diffInMillies = Math.abs(i.getProjectTimeTo().getTime() - i.getProjectTimeFrom().getTime());
			        long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

			        // Convert days into years and months
			        long years = diff / 365;  // Approximate 365 days per year
			        long remainingDays = diff % 365;
			        long months = remainingDays / 30;  // Approximate 30 days per month

			        if (i.getWorkPlace().equalsIgnoreCase("India")) {
			            indExpYears += years;
			            indExpMonths += months;
			            
			          
			            if (indExpMonths >= 12) {
			                indExpYears += indExpMonths / 12; 
			                indExpMonths = indExpMonths % 12; 
			            }
			        } else if (i.getWorkPlace().equalsIgnoreCase("Japan")) {
			            jpnExpYears += years;
			            jpnExpMonths += months;
			            
			            if (jpnExpMonths >= 12) {
			                jpnExpYears += jpnExpMonths / 12;
			                jpnExpMonths = jpnExpMonths % 12;
			            }
			        }

			    }
			}
			
			// First, calculate the total experience by summing the years and months for Japan and India
			long totalYears = jpnExpYears + indExpYears; 
			long totalMonths = jpnExpMonths + indExpMonths;

			// If the total months exceed 12 (i.e., more than a year), convert it to years and months
			if (totalMonths >= 12) {
			    totalYears += totalMonths / 12;  // Convert extra months into years
			    totalMonths = totalMonths % 12;  // Get the remaining months
			}

			System.out.println("EXPJPN: " + jpnExpYears + " years, " + jpnExpMonths + " months");
			System.out.println("EXPIND: " + indExpYears + " years, " + indExpMonths + " months");
			
			exp1 += totalYears+ " Years "+ totalMonths + " Months" + " ( JAPAN EXP ： " + jpnExpYears + " Years " + jpnExpMonths + " Months；   , INDIA EXP ： " + indExpYears + " Years " + indExpMonths + " Months )";

			  // Create a Paragraph with the formatted experience string
			Paragraph expInfo = new Paragraph(exp1, customFont9);
			PdfPCell pdfPCell32 = new PdfPCell(expInfo);
			pdfPCell32.setBorder(0);
			pdfPCell32.setBorderWidthBottom(0.3f);
			pdfPCell32.setBorderWidthTop(0.3f);
			pdfPCell32.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell32.setColspan(2);
			pdfPCell32.setPaddingLeft(6f);
			pdfPCell32.setBorderWidthRight(0.5f);
			pdfPTable3.addCell(pdfPCell31);
			pdfPTable3.addCell(pdfPCell32);
			document.add(pdfPTable3);
		//	threshold += 2f;
			
			if (skills != null && !skills.isEmpty()) {

				List<SkillsMaster> langcertObj = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty())
						.collect(Collectors.toList());

				if (langcertObj != null && !langcertObj.isEmpty()) {
					PdfPTable pdfPTable4 = new PdfPTable(4);
					pdfPTable4.setWidthPercentage(100);
					pdfPTable4.setWidths(new float[] { 15.7f, 25f, 25f, 25f });

					Paragraph languages = new Paragraph("LANGUAGES 	", customFont10);
					PdfPCell pdfPCell41 = new PdfPCell(languages);
					pdfPCell41.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell41.setBackgroundColor(customColor);
					pdfPCell41.setBorder(0);
					pdfPCell41.setBorderWidthRight(0.6f);
					pdfPCell41.setBorderWidthLeft(0.6f);
					pdfPCell41.setBorderWidthBottom(0.6f);
					pdfPCell41.setBorderWidthTop(0.3f);
					pdfPCell41.setRowspan(langcertObj.size() + 1);

					Paragraph langName = new Paragraph("LANGUAGE NAME", customFontBold9);
					PdfPCell pdfPCell42 = new PdfPCell(langName);
					pdfPCell42.setBorder(0);
					pdfPCell42.setBackgroundColor(customColor);
					pdfPCell42.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell42.setMinimumHeight(15f);
					pdfPCell42.setBorderWidthTop(0.3f);

					Paragraph langCert = new Paragraph("CERTIFICATION", customFontBold9);
					PdfPCell pdfPCell43 = new PdfPCell(langCert);
					pdfPCell43.setBorder(0);
					pdfPCell43.setBackgroundColor(customColor);
					pdfPCell43.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell43.setMinimumHeight(15f);
					pdfPCell43.setBorderWidthTop(0.3f);

					Paragraph langSkillLvl = new Paragraph("SKILL LEVEL", customFontBold9);
					PdfPCell pdfPCell44 = new PdfPCell(langSkillLvl);
					pdfPCell44.setBorder(0);
					pdfPCell44.setBackgroundColor(customColor);
					pdfPCell44.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell44.setMinimumHeight(15f);
					pdfPCell44.setBorderWidthTop(0.3f);
					pdfPCell44.setBorderWidthRight(0.5f);

					pdfPTable4.addCell(pdfPCell41);
					pdfPTable4.addCell(pdfPCell42);
					pdfPTable4.addCell(pdfPCell43);
					pdfPTable4.addCell(pdfPCell44);

					for (int i = 0; i < langcertObj.size(); i++) {
						Paragraph eng = new Paragraph(langcertObj.get(i).getLanguageType(), customFont9);
						PdfPCell pdfPCell45 = new PdfPCell(eng);
						pdfPCell45.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell45.setBorderWidthBottom(0.6f);
						pdfPCell45.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell45.setMinimumHeight(30f);
						pdfPTable4.addCell(pdfPCell45);
						pdfPCell45.setVerticalAlignment(Element.ALIGN_MIDDLE);

						Paragraph eng1 = new Paragraph(langcertObj.get(i).getDegreeCertification() != null
								&& !langcertObj.get(i).getDegreeCertification().isEmpty()
										? langcertObj.get(i).getDegreeCertification()
										: "",
								customFont9);
						PdfPCell pdfPCell46 = new PdfPCell(eng1);
						pdfPCell46.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell46.setBorderWidthBottom(0.6f);
						pdfPCell46.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell46.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell46.setMinimumHeight(30f);
						pdfPTable4.addCell(pdfPCell46);

						Integer reading = langcertObj.get(i).getReading() != null ? langcertObj.get(i).getReading() : 0;
						Integer writing = langcertObj.get(i).getWriting() != null ? langcertObj.get(i).getWriting() : 0;
						Integer speaking = langcertObj.get(i).getSpeaking() != null ? langcertObj.get(i).getSpeaking()
								: 0;

						Integer avg = (reading + writing + speaking) / 3;

						Paragraph eng2 = new Paragraph(avg.toString(), customFont9);
						PdfPCell pdfPCell47 = new PdfPCell(eng2);
						pdfPCell47.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell47.setBorderWidthBottom(0.6f);
						pdfPCell47.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell47.setMinimumHeight(30f);
						pdfPCell47.setBorderWidthRight(0.5f);
						pdfPTable4.addCell(pdfPCell47);
					}

					document.add(pdfPTable4);

				}

				List<SkillsMaster> techObj = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty())
						.collect(Collectors.toList());

				if (techObj != null && !techObj.isEmpty()) {
					PdfPTable pdfPTable5 = new PdfPTable(4);
					pdfPTable5.setWidthPercentage(100);
					pdfPTable5.setWidths(new float[] { 20.1f, 32f, 32f, 32f});

					Paragraph techSkillsHead = new Paragraph("TECH SKILLS", customFont10);
					PdfPCell pdfPCell51 = new PdfPCell(techSkillsHead);
					pdfPCell51.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell51.setBackgroundColor(customColor);
					pdfPCell51.setBorder(0);
					pdfPCell51.setBorderWidthRight(0.6f);
                    pdfPCell51.setBorderWidthLeft(0.6f);
					pdfPCell51.setBorderWidthBottom(0.3f);
					pdfPCell51.setBorderWidthTop(0.3f);
					pdfPCell51.setRowspan(techObj.size() + 1);

					Paragraph technology = new Paragraph("TECHNOLOGY", customFontBold9);
					PdfPCell pdfPCell52 = new PdfPCell(technology);
					pdfPCell52.setBorder(0);
					pdfPCell52.setBackgroundColor(customColor);
					pdfPCell52.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell52.setBorderWidthTop(0.3f);
					pdfPCell52.setMinimumHeight(15f);
					

					Paragraph techSkills = new Paragraph("SKILLS", customFontBold9);
					PdfPCell pdfPCell53 = new PdfPCell(techSkills);
					pdfPCell53.setBorder(0);
					pdfPCell53.setBackgroundColor(customColor);
					pdfPCell53.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell53.setMinimumHeight(15f);
					pdfPCell53.setBorderWidthTop(0.3f);

					Paragraph techExp = new Paragraph("EXPERIENCE", customFontBold9);
					PdfPCell pdfPCell54 = new PdfPCell(techExp);
					pdfPCell54.setBorder(0);
					pdfPCell54.setBackgroundColor(customColor);
					pdfPCell54.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell54.setMinimumHeight(15f);
					pdfPCell54.setBorderWidthTop(0.3f);
					pdfPCell54.setBorderWidthRight(0.5f);

					pdfPTable5.addCell(pdfPCell51);
					pdfPTable5.addCell(pdfPCell52);
					pdfPTable5.addCell(pdfPCell53);
					pdfPTable5.addCell(pdfPCell54);
					for (int i = 0; i < techObj.size(); i++) {
						PdfPCell pdfPCell56 = new PdfPCell(new Paragraph(techObj.get(i).getTechType(), customFont9));
						pdfPCell56.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell56.setBorderWidthBottom(0.6f);
						pdfPCell56.setMinimumHeight(30f);
						pdfPCell56.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell56.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPTable5.addCell(pdfPCell56);

						PdfPCell pdfPCell57 = new PdfPCell(new Paragraph(techObj.get(i).getTechSkillName() != null
								&& !techObj.get(i).getTechSkillName().isEmpty() ? techObj.get(i).getTechSkillName()
										: "",
								customFont9));
						pdfPCell57.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell57.setBorderWidthBottom(0.6f);
						pdfPCell57.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell57.setMinimumHeight(30f);
						pdfPCell57.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPTable5.addCell(pdfPCell57);

						PdfPCell pdfPCell58 = new PdfPCell(new Paragraph(techObj.get(i).getTechExperienece() != null
								&& !techObj.get(i).getTechExperienece().isEmpty() ? techObj.get(i).getTechExperienece()
										: "",
								customFont9));
						pdfPCell58.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell58.setBorderWidthBottom(0.6f);
						pdfPCell58.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell58.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell58.setMinimumHeight(30f);
						pdfPCell58.setBorderWidthRight(0.5f);
						pdfPTable5.addCell(pdfPCell58);
					}

					document.add(pdfPTable5);
				}
			}

			
			
			//List<WorkHistoryMaster> whm = employeeMaster.getWorkHistoryMaster();
			List<WorkHistoryMaster> whm=workHistRepo.getOuterEmployee(outerEmpId);
			if (whm != null && !whm.isEmpty()) {
				PdfPTable pdfPTable7 = new PdfPTable(2);
				pdfPTable7.setWidthPercentage(100);
				pdfPTable7.setWidths(new float[] { 10.45f, 50f });
				PdfPCell pdfPCell71 = new PdfPCell(new Paragraph("SELF PROFILE", customFont10));
				pdfPCell71.setBackgroundColor(customColor);
				pdfPCell71.setVerticalAlignment(Element.ALIGN_MIDDLE);
				pdfPCell71.setBorder(0);
				pdfPCell71.setBorderWidthRight(0.6f);
				pdfPCell71.setBorderWidthBottom(0.6f);
				pdfPCell71.setMinimumHeight(60f);
                pdfPCell71.setBorderWidthLeft(0.6f);
                pdfPCell71.setBorderWidthTop(0.3f);

                
				List<String> profSum = whm.stream()
						.filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
						.map(i -> i.getProfileSummery()).collect(Collectors.toList());
				String x = null;
				if (profSum != null && !profSum.isEmpty()) {
					x = whm.stream().filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
							.map(i -> i.getProfileSummery()).collect(Collectors.toList()).get(0);
				} else {
					x = "";
				}
				PdfPCell pdfPCell72 = new PdfPCell(new Paragraph(x, customFont9));
				pdfPCell72.setBorder(0);
				pdfPCell72.setBorderWidthTop(0.3f);
				pdfPCell72.setBorderWidthBottom(0.6f);
				pdfPCell72.setBorderWidthRight(0.5f);
				pdfPTable7.addCell(pdfPCell71);
				pdfPTable7.addCell(pdfPCell72);
				document.add(pdfPTable7);

				document.add(Chunk.NEWLINE);

				List<WorkHistoryMaster> whm1 = whm.stream()
						.filter(i -> i.getProjectName() != null && !i.getProjectName().isEmpty())
						.collect(Collectors.toList());

				whm1.sort(Comparator.nullsLast(Comparator
						.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
				Collections.reverse(whm1);
				if (whm1 != null && !whm1.isEmpty()) {
					Paragraph title1 = new Paragraph("PROFESSIONAL EXPERIENCE", customFont12);
					title1.setAlignment(Element.ALIGN_CENTER);
					document.add(title1);

					Paragraph space = new Paragraph(" ", customFont9);
					space.setAlignment(Element.ALIGN_CENTER);
					document.add(space);

					PdfPTable pdfPTable8 = new PdfPTable(4);
					//pdfPTable8.keepRowsTogether(0, 100);
					pdfPTable8.setWidthPercentage(100);
					pdfPTable8.setWidths(new float[] { 18f, 30f, 30f, 30f });

					PdfPCell pdfPCell801 = new PdfPCell(new Paragraph("DURATION", customFont10));
					pdfPCell801.setBackgroundColor(customColor);
					pdfPCell801.setMinimumHeight(20f);
					pdfPCell801.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell801.setHorizontalAlignment(Element.ALIGN_CENTER);

					PdfPCell pdfPCell802 = new PdfPCell(new Paragraph("EXPERIENCE DETAILS", customFont10));
					pdfPCell802.setBackgroundColor(customColor);
					pdfPCell802.setColspan(3);
					pdfPCell802.setMinimumHeight(20f);
					pdfPCell802.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell802.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPTable8.addCell(pdfPCell801);
					pdfPTable8.addCell(pdfPCell802);
					for (int i = 0; i < whm1.size(); i++) {
						PdfPCell pdfPCell811 = new PdfPCell(new Paragraph(whm1.get(i).getProjectTimeFrom1() != null
								&& !whm1.get(i).getProjectTimeFrom1().isEmpty() ? whm1.get(i).getProjectTimeFrom1()
										: "",
								customFont9));
//						pdfPCell811.setBorderWidthTop(0.6f);
						pdfPCell811.setMinimumHeight(15f);

						pdfPCell811.setBorderWidthBottom(0.6f);
//							pdfPCell811.setBackgroundColor(customColor);
						Paragraph paragraph1 = new Paragraph();
						paragraph1.add(new Chunk("PROJECT NAME: ", customFontBold9));
						paragraph1.add(new Chunk(whm1.get(i).getProjectName(), customFont9));
						PdfPCell pdfPCell812 = new PdfPCell(paragraph1);
						pdfPCell812.setBorder(0);
						pdfPCell812.setColspan(2);
						pdfPCell812.setMinimumHeight(20f);

						String clientName = whm1.get(i).getClientId() != null ? whm1.get(i).getClient().getClientname()
								: whm1.get(i).getClientName() != null ? whm1.get(i).getClientName() : "";
						Paragraph paragraph7 = new Paragraph();
						paragraph7.add(new Chunk("CLIENT NAME: ", customFontBold9));
						paragraph7.add(new Chunk(clientName, customFont9));
						PdfPCell pdfPCell813 = new PdfPCell(paragraph7);
						pdfPCell813.setBorder(0);
						pdfPCell813.setColspan(2);
						pdfPCell813.setBorderWidthRight(0.5f);
						pdfPCell813.setMinimumHeight(20f);

						PdfPCell pdfPCell821 = new PdfPCell(new Paragraph("~", customFont9));
//							pdfPCell821.setBackgroundColor(customColor);
						pdfPCell821.setBorderWidthBottom(0);
						pdfPCell821.setBorderWidthTop(0);
						pdfPCell821.setMinimumHeight(20f);

						Paragraph paragraph2 = new Paragraph();
						paragraph2.add(new Chunk("OUTLINE: ", customFontBold9));
						String projectDetails = whm1.get(i).getProjectDetail() != null ? whm1.get(i).getProjectDetail()
								: "";
						paragraph2.add(new Chunk(projectDetails, customFont9));
						PdfPCell pdfPCell822 = new PdfPCell(paragraph2);
						pdfPCell822.setBorder(0);
						pdfPCell822.setColspan(3);
						pdfPCell822.setRowspan(2);
						pdfPCell822.setBorderWidthRight(0.5f);
						pdfPCell822.setMinimumHeight(20f);

						ArrayList<Integer> arr = new ArrayList<Integer>();
						int n = 0;
						int k = 0;

						PdfPCell pdfPCell831 = new PdfPCell(new Paragraph(
								whm1.get(i).getProjectTimeTo1() != null && !whm1.get(i).getProjectTimeTo1().isEmpty()
										? whm1.get(i).getProjectTimeTo1()
										: "IN PROGRESS",
								customFont9));
//							pdfPCell831.setBackgroundColor(customColor);
						pdfPCell831.setBorderWidthBottom(0);
						pdfPCell831.setBorderWidthTop(0);
						pdfPCell831.setRowspan(2);
						pdfPCell831.setMinimumHeight(15f);

						String technologies = whm1.get(i).getTechnicalDescription() != null
								? whm1.get(i).getTechnicalDescription()
								: "";

						Paragraph paragraph3 = new Paragraph();
						paragraph3.add(new Chunk("TECHNOLOGIES: ", customFontBold9));
						paragraph3.add(new Chunk(technologies, customFont9));
						PdfPCell pdfPCell842 = new PdfPCell(paragraph3);
						pdfPCell842.setBorder(0);
						pdfPCell842.setColspan(3);
						pdfPCell842.setBorderWidthRight(0.5f);
						pdfPCell842.setMinimumHeight(20f);

						Date joining = whm1.get(i).getProjectTimeFrom();
						Date release = whm1.get(i).getProjectTimeTo();

						if (release == null)
							release = new Date();
						long diffInMillies = Math.abs(release.getTime() - joining.getTime());
						long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
						long year = diff / 365;
						long m = diff % 365;
						m = m / 30;
						m += year * 12;

						PdfPCell pdfPCell851 = new PdfPCell(new Paragraph(m + " Months", customFont9));
						pdfPCell851.setBorderWidthTop(0);
//							pdfPCell851.setBackgroundColor(customColor);
						pdfPCell851.setMinimumHeight(15f);

						String teamNo = whm1.get(i).getNumberOfPeople() != null
								? whm1.get(i).getNumberOfPeople().toString()
								: "";
						Paragraph paragraph4 = new Paragraph();
						paragraph4.add(new Chunk("TEAM: ", customFontBold9));
						paragraph4.add(new Chunk(teamNo, customFont9));

						PdfPCell pdfPCell852 = new PdfPCell(paragraph4);
						pdfPCell852.setBorder(0);
						pdfPCell852.setBorderWidthBottom(0.5f);
						pdfPCell852.setMinimumHeight(15f);

						String role = whm1.get(i).getRole() != null ? whm1.get(i).getRole() : "";
						Paragraph paragraph5 = new Paragraph();
						paragraph5.add(new Chunk("POSITION: ", customFontBold9));
						paragraph5.add(new Chunk(role, customFont9));
						PdfPCell pdfPCell853 = new PdfPCell(paragraph5);
						pdfPCell853.setBorder(0);
						pdfPCell853.setBorderWidthBottom(0.5f);
						pdfPCell853.setMinimumHeight(15f);

						String loc = whm1.get(i).getWorkPlace() != null ? whm1.get(i).getWorkPlace() : "";

						Paragraph paragraph6 = new Paragraph();
						paragraph6.add(new Chunk("LOCATION: ", customFontBold9));
						paragraph6.add(new Chunk(loc, customFont9));
						PdfPCell pdfPCell854 = new PdfPCell(paragraph6);
						pdfPCell854.setBorder(0);
						pdfPCell854.setBorderWidthBottom(0.5f);
						pdfPCell854.setBorderWidthRight(0.5f);
						pdfPCell854.setMinimumHeight(15f);

						pdfPTable8.addCell(pdfPCell811);
						pdfPTable8.addCell(pdfPCell812);
						pdfPTable8.addCell(pdfPCell813);
						pdfPTable8.addCell(pdfPCell821);
						pdfPTable8.addCell(pdfPCell822);
						pdfPTable8.addCell(pdfPCell831);
						pdfPTable8.addCell(pdfPCell842);
						pdfPTable8.addCell(pdfPCell851);
						pdfPTable8.addCell(pdfPCell852);
						pdfPTable8.addCell(pdfPCell853);
						pdfPTable8.addCell(pdfPCell854);

					}
					document.add(pdfPTable8);
				}

			}
			document.close();
			return outputStream;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	public ByteArrayOutputStream generatePdfReportWithTablesforNewFormatJapanese(String employeeId,boolean isOuterEmp) {
		try {
			//BaseColor customColor = new BaseColor(0xF2, 0xF2, 0xF2);
			BaseColor customColor = new BaseColor(255, 240, 250);
			System.out.println(employeeId);
			EmployeeMaster employeeMaster = null;
			if(isOuterEmp) {
//				employeeMaster = employeeRepository.findByEmpId(employeeId);
				employeeMaster = outerEmployeeMasterRepository.findByOutId(employeeId).getEmployeeMaster();
			}else {
				employeeMaster = employeeRepository.findByEmpId(employeeId);
			}
			if (employeeMaster == null) {
				throw new Exception("Unable to find employee");
			}
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

			Document document = new Document();

			PdfWriter writer = PdfWriter.getInstance(document, outputStream);
			writer.open();
			document.open();
			InputStream fs = getClass().getResourceAsStream("/static/assets/font/NotoSansJP-Regular.ttf");
			InputStream fs1 = getClass().getResourceAsStream("/static/assets/font/NotoSansJP-Bold.ttf");

			byte[] byteArray = fs.readAllBytes();
			Font customFont9 = new Font(BaseFont.createFont("NotoSansJP-Regular.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, byteArray, null), 9, Font.NORMAL);

			// Font customFont9 = new Font(Font.FontFamily.TIMES_ROMAN, 9, Font.NORMAL);

			Font customFontBold9 = new Font(BaseFont.createFont("NotoSansJP-Bold.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, fs1.readAllBytes(), null), 9, Font.NORMAL);

			Font customFont10 = new Font(BaseFont.createFont("NotoSansJP-Regular.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, byteArray, null), 10, Font.BOLD);

			Font customFont12 = new Font(BaseFont.createFont("NotoSansJP-Regular.ttf", BaseFont.IDENTITY_H,
					BaseFont.EMBEDDED, true, byteArray, null), 12, Font.BOLD);
			float threshold = 100; // Adjust this value as needed

			Paragraph title = new Paragraph("職務経歴書", customFont12);
			title.setAlignment(Element.ALIGN_CENTER);
			document.add(title);
			threshold += 1f;
			Paragraph areaBreak = new Paragraph("     ");
			document.add(areaBreak);

			PdfPTable pdfPTable1 = new PdfPTable(11);
			pdfPTable1.setWidthPercentage(100);
			pdfPTable1.setWidths(new float[] { 8.58f, 4f, 6f, 3f, 3f, 5f, 4f, 5f, 4f, 3f, 4f });

			Paragraph profile = new Paragraph("縦断", customFont10);
			PdfPCell pdfPCell1 = new PdfPCell(profile);
			pdfPCell1.setBackgroundColor(customColor);
			pdfPCell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell1.setBorder(0);
			pdfPCell1.setRowspan(2);
			pdfPCell1.setBorderWidthTop(0.6f);
			pdfPCell1.setBorderWidthRight(0.6f);
			pdfPCell1.setBorderWidthLeft(0.6f);
			pdfPCell1.setBorderWidthBottom(0.3f);

			Paragraph name = new Paragraph("氏名: ", customFontBold9);
			PdfPCell pdfPCell2 = new PdfPCell(name);

			pdfPCell2.setBorder(0);
			pdfPCell2.setPaddingLeft(6f);
			pdfPCell2.setPaddingTop(4f);
			pdfPCell2.setBorderWidthTop(0.5f);

			String firstName = employeeMaster.getFirstName();
			String middleName = employeeMaster.getMiddleName() != null && !employeeMaster.getMiddleName().isEmpty()
					? " " + employeeMaster.getMiddleName()
					: "";
			String lastName = employeeMaster.getLastName() != null && !employeeMaster.getLastName().isEmpty()
					? " " + employeeMaster.getLastName()
					: "";

			Paragraph name1 = new Paragraph(firstName + middleName + lastName, customFont9);
			PdfPCell pdfPCell3 = new PdfPCell(name1);
			pdfPCell3.setBorder(0);
			pdfPCell3.setPaddingTop(4f);
			//pdfPCell3.setHorizontalAlignment(Element.ALIGN_LEFT);
			pdfPCell3.setBorderWidthTop(0.5f);

			Paragraph age = new Paragraph("年齢: ", customFontBold9);
			PdfPCell pdfPCell4 = new PdfPCell(age);

			pdfPCell4.setBorder(0);
			pdfPCell4.setPaddingTop(4f);
			pdfPCell4.setBorderWidthTop(0.5f); // Top border

			Paragraph age1 = new Paragraph(employeeMaster.getAge() != null ? employeeMaster.getAge().toString() : "",
					customFont9);
			PdfPCell pdfPCell5 = new PdfPCell(age1);
			pdfPCell5.setPaddingTop(4f);
			pdfPCell5.setBorder(0);
			pdfPCell5.setBorderWidthTop(0.5f); // Top border

			Paragraph gender = new Paragraph("性別: ", customFontBold9);
			PdfPCell pdfPCell6 = new PdfPCell(gender);
			pdfPCell6.setPaddingTop(4f);
			pdfPCell6.setBorder(0);
			pdfPCell6.setBorderWidthTop(0.5f); // Top border

			Paragraph gender1 = new Paragraph(
					employeeMaster.getGender() != null && !employeeMaster.getGender().isEmpty()
							? employeeMaster.getGender()
							: "",
					customFont9);			
			PdfPCell pdfPCell7 = new PdfPCell(gender1);
			pdfPCell7.setPaddingTop(4f);
			pdfPCell7.setBorder(0);
			pdfPCell7.setBorderWidthTop(0.5f); // Top border
			Paragraph nationality = new Paragraph("国籍:", customFontBold9);
			PdfPCell pdfPCell8 = new PdfPCell(nationality);
			pdfPCell8.setBorder(0);
			pdfPCell8.setColspan(2);
			pdfPCell8.setPaddingTop(4f);
			pdfPCell8.setBorderWidthTop(0.5f); // Top border
			
			
			Paragraph nationality1 = new Paragraph(
					employeeMaster.getNationality() != null && !employeeMaster.getNationality().isEmpty()
							? employeeMaster.getNationality()
							: "",
					customFont9);
			PdfPCell pdfPCell9 = new PdfPCell(nationality1);
			pdfPCell9.setColspan(2);
			pdfPCell9.setBorder(0);
			pdfPCell9.setPaddingTop(4f);
			pdfPCell9.setBorderWidthTop(0.5f); // Top border
			pdfPCell9.setBorderWidthRight(0.5f);

			Paragraph add = new Paragraph("住所: ", customFontBold9);
			PdfPCell pdfPCell10 = new PdfPCell(add);
			pdfPCell10.setBorder(0);
			pdfPCell10.setPaddingBottom(8f);
		    pdfPCell10.setBorderWidthBottom(0.3f);
			pdfPCell10.setPaddingLeft(6f);
			pdfPCell10.setPaddingTop(4f);

			String postalCode = employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode().toString() : "";
			String city = employeeMaster.getCity() != null ? " ," + employeeMaster.getCity() : "";
			String state = employeeMaster.getState() != null ? " ," + employeeMaster.getState() : "";
			//Paragraph add1 = new Paragraph(postalCode + city + state, customFont9);
			String outerEmpAdd = employeeMaster.getAddress();
			Paragraph add1 =null;			
			if(isOuterEmp)
			{
				add1=new Paragraph(outerEmpAdd,customFont9);
			}else {
				add1=new Paragraph(postalCode + city + state, customFont9);
			}	
			PdfPCell pdfPCell11 = new PdfPCell(add1);
			pdfPCell11.setBorder(0);
			pdfPCell11.setColspan(5);
		    pdfPCell11.setBorderWidthBottom(0.3f);
			pdfPCell11.setPaddingTop(4f);

			Paragraph nearStn = new Paragraph("最寄駅: ", customFontBold9);
			PdfPCell pdfPCell12 = new PdfPCell(nearStn);
			pdfPCell12.setBorder(0);
			pdfPCell12.setColspan(2);
			pdfPCell12.setPaddingBottom(8f);
		    pdfPCell12.setBorderWidthBottom(0.3f);
			pdfPCell12.setPaddingTop(4f);

			Paragraph nearStn1 = new Paragraph(
					employeeMaster.getNearestStation() != null && !employeeMaster.getNearestStation().isEmpty()
							? employeeMaster.getNearestStation()
							: "",
					customFont9);
			PdfPCell pdfPCell13 = new PdfPCell(nearStn1);
			pdfPCell13.setBorder(0);
			pdfPCell13.setColspan(2);
			pdfPCell13.setPaddingBottom(8f);
			pdfPCell13.setBorderWidthBottom(0.3f);
			pdfPCell13.setBorderWidthRight(0.5f);

			// Add cells to table
			pdfPTable1.addCell(pdfPCell1);
			pdfPTable1.addCell(pdfPCell2);
			pdfPTable1.addCell(pdfPCell3);
			pdfPTable1.addCell(pdfPCell4);
			pdfPTable1.addCell(pdfPCell5);
			pdfPTable1.addCell(pdfPCell6);
			pdfPTable1.addCell(pdfPCell7);
			pdfPTable1.addCell(pdfPCell8);
			pdfPTable1.addCell(pdfPCell9);
			pdfPTable1.addCell(pdfPCell10);
			pdfPTable1.addCell(pdfPCell11);
			pdfPTable1.addCell(pdfPCell12);
			pdfPTable1.addCell(pdfPCell13);

			document.add(pdfPTable1);
			threshold += 2f;

			PdfPTable pdfPTable2 = new PdfPTable(4);
			pdfPTable2.setWidthPercentage(100);
			pdfPTable2.setWidths(new float[] { 5.02f, 8f, 8f, 8f });

			Paragraph certification = new Paragraph("証明", customFont10);
			PdfPCell pdfPCell20 = new PdfPCell(certification);
			pdfPCell20.setBackgroundColor(customColor);
			pdfPCell20.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell20.setBorder(0);
			pdfPCell20.setBorderWidthRight(0.6f);
			pdfPCell20.setBorderWidthLeft(0.6f);
			pdfPCell20.setBorderWidthBottom(0.3f);
			pdfPCell20.setBorderWidthTop(0.3f);

			pdfPCell20.setRowspan(2);
			pdfPTable2.addCell(pdfPCell20);
					
			List<SkillsMaster> skills;
			if(isOuterEmp) {
				skills = skillRepo.findByOuterEmployeeId(employeeId);
			}else {
				skills = employeeMaster.getSkillsMaster();
			}			
			if (skills != null && !skills.isEmpty()) {
				List<String> langcert = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty()
								&& i.getDegreeCertification() != null && !i.getDegreeCertification().isEmpty())
						.map(i -> i.getLanguageType() + " = " + i.getDegreeCertification()).collect(Collectors.toList());

				Paragraph space = new Paragraph(" ");

				List<String> techcert = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty() && i.getTechDegree() != null
								&& !i.getTechDegree().isEmpty())
						.map(i -> i.getTechSkillName() + " = " + i.getTechDegree()).collect(Collectors.toList());
				if (techcert != null && !techcert.isEmpty()) {
					Paragraph techCert = new Paragraph("技術認証: ", customFontBold9);
					PdfPCell pdfPCell23 = new PdfPCell(techCert);
					pdfPCell23.setBorder(0);
					pdfPCell23.setPaddingTop(8f);
					pdfPCell23.setColspan(1);
					pdfPCell23.setMinimumHeight(30f);
					pdfPCell23.setPaddingLeft(6f);
					pdfPCell23.setBorderWidthTop(0.3f);
					

					String tccert = techcert.get(0);
					for (int i = 1; i < techcert.size(); i++)
						tccert += " ," + techcert.get(i);

					Paragraph techCertinfo = new Paragraph(tccert, customFont9);
					PdfPCell pdfPCell24 = new PdfPCell(techCertinfo);
					pdfPCell24.setBorder(0);
					pdfPCell24.setColspan(2);
					pdfPCell24.setPaddingTop(8f);
					pdfPCell24.setBorderWidthTop(0.3f);
					pdfPCell24.setBorderWidthRight(0.5f);
					pdfPTable2.addCell(pdfPCell23);
					pdfPTable2.addCell(pdfPCell24);
				}

				if (langcert != null && !langcert.isEmpty()) {
					Paragraph jpCert = new Paragraph("言語認定: ", customFontBold9);
					PdfPCell pdfPCell21 = new PdfPCell(jpCert);
					pdfPCell21.setBorder(0);
					pdfPCell21.setColspan(1);
					pdfPCell21.setMinimumHeight(26f);
					pdfPCell21.setBorderWidthBottom(0.3f);

					pdfPCell21.setPaddingLeft(6f);
					String lgcert = langcert.get(0);
					for (int i = 1; i < langcert.size(); i++)
						lgcert += " ," + langcert.get(i);

					Paragraph jpCertinfo = new Paragraph(lgcert, customFont9);
					PdfPCell pdfPCell22 = new PdfPCell(jpCertinfo);
					pdfPCell22.setBorder(0);
					pdfPCell22.setColspan(2);
					pdfPCell22.setBorderWidthBottom(0.3f);
					pdfPCell22.setBorderWidthRight(0.5f);
					pdfPTable2.addCell(pdfPCell21);
					pdfPTable2.addCell(pdfPCell22);
				}

			}

			document.add(pdfPTable2);
			threshold += 5f;

			PdfPTable pdfPTable3 = new PdfPTable(2);
			pdfPTable3.setWidthPercentage(100);
			pdfPTable3.setWidths(new float[] { 6.28f, 30f });

			Paragraph exp = new Paragraph("経験", customFont10);
			PdfPCell pdfPCell31 = new PdfPCell(exp);
			pdfPCell31.setMinimumHeight(30f);
			pdfPCell31.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell31.setBackgroundColor(customColor);
			pdfPCell31.setBorder(0);
			pdfPCell31.setBorderWidthRight(0.6f);
			pdfPCell31.setBorderWidthLeft(0.6f);
			pdfPCell31.setBorderWidthBottom(0.3f);
			pdfPCell31.setBorderWidthTop(0.3f);
			pdfPCell31.setColspan(1);

			String exp1 = "";
			Long jpnExpYears = 0l;
			Long indExpYears = 0l;
			Long jpnExpMonths = 0l;
			Long indExpMonths = 0l;
			
			List<WorkHistoryMaster> whml;
			if(isOuterEmp) {
				 whml = workHistRepo.getOuterEmployeeWorkHistory(employeeId);
			}else {
				 whml = employeeMaster.getWorkHistoryMaster();
			}			
			for (WorkHistoryMaster i : whml) {
			    if (i.getWorkPlace() != null && !i.getWorkPlace().isEmpty() && i.getProjectTimeFrom() != null
			            && i.getProjectTimeTo() != null) {

			        long diffInMillies = Math.abs(i.getProjectTimeTo().getTime() - i.getProjectTimeFrom().getTime());
			        long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

			        // Convert days into years and months
			        long years = diff / 365;  // Approximate 365 days per year
			        long remainingDays = diff % 365;
			        long months = remainingDays / 30;  // Approximate 30 days per month

			        if (i.getWorkPlace().equalsIgnoreCase("India")) {
			            indExpYears += years;
			            indExpMonths += months;
			            
			            if (indExpMonths >= 12) {
			                indExpYears += indExpMonths / 12; 
			                indExpMonths = indExpMonths % 12; 
			            }
			        } else if (i.getWorkPlace().equalsIgnoreCase("Japan")) {
			            jpnExpYears += years;
			            jpnExpMonths += months;
			            if (jpnExpMonths >= 12) {
			                jpnExpYears += jpnExpMonths / 12;
			                jpnExpMonths = jpnExpMonths % 12;
			            }
			        }
			    }
			}
			
			// First, calculate the total experience by summing the years and months for Japan and India
			long totalYears = jpnExpYears + indExpYears; 
			long totalMonths = jpnExpMonths + indExpMonths;

			// If the total months exceed 12 (i.e., more than a year), convert it to years and months
			if (totalMonths >= 12) {
			    totalYears += totalMonths / 12;  // Convert extra months into years
			    totalMonths = totalMonths % 12;  // Get the remaining months
			}

			System.out.println("EXPJPN: " + jpnExpYears + " years, " + jpnExpMonths + " months");
			System.out.println("EXPIND: " + indExpYears + " years, " + indExpMonths + " months");
			
			exp1 += totalYears + " 年 " + totalMonths + " ヶ月" + " （ 日本での経験 ： " + jpnExpYears + " 年 " + jpnExpMonths
					+ " ヶ月； インドでの経験 ： " + indExpYears + " 年 " + indExpMonths + " ヶ月 ）";

			// Create a Paragraph with the formatted experience string
			Paragraph expInfo = new Paragraph(exp1, customFont9);
			PdfPCell pdfPCell32 = new PdfPCell(expInfo);
			pdfPCell32.setBorder(0);
			pdfPCell32.setBorderWidthBottom(0.3f);
			pdfPCell32.setBorderWidthTop(0.3f);
			pdfPCell32.setVerticalAlignment(Element.ALIGN_MIDDLE);
			pdfPCell32.setColspan(2);
			pdfPCell32.setPaddingLeft(6f);
			pdfPCell32.setBorderWidthRight(0.5f);
			pdfPTable3.addCell(pdfPCell31);
			pdfPTable3.addCell(pdfPCell32);
			document.add(pdfPTable3);
			threshold += 2f;

			if (skills != null && !skills.isEmpty()) {

				List<SkillsMaster> langcertObj = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty())
						.collect(Collectors.toList());

				if (langcertObj != null && !langcertObj.isEmpty()) {
					PdfPTable pdfPTable4 = new PdfPTable(4);
					pdfPTable4.setWidthPercentage(100);
					pdfPTable4.setWidths(new float[] { 15.69f, 25f, 25f, 25f });

					Paragraph languages = new Paragraph("語学力 	", customFont10);
					PdfPCell pdfPCell41 = new PdfPCell(languages);
					pdfPCell41.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell41.setBackgroundColor(customColor);
					pdfPCell41.setBorder(0);
					pdfPCell41.setBorderWidthRight(0.6f);
					pdfPCell41.setBorderWidthLeft(0.6f);
					pdfPCell41.setBorderWidthTop(0.3f);
					pdfPCell41.setBorderWidthBottom(0.3f);
					pdfPCell41.setRowspan(langcertObj.size() + 1);

					Paragraph langName = new Paragraph("言語名", customFontBold9);
					PdfPCell pdfPCell42 = new PdfPCell(langName);
					pdfPCell42.setBorder(0);
					pdfPCell42.setBackgroundColor(customColor);
					pdfPCell42.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell42.setMinimumHeight(15f);
					pdfPCell42.setBorderWidthTop(0.3f);

					Paragraph langCert = new Paragraph("証明", customFontBold9);
					PdfPCell pdfPCell43 = new PdfPCell(langCert);
					pdfPCell43.setBorder(0);
					pdfPCell43.setBackgroundColor(customColor);
					pdfPCell43.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell43.setMinimumHeight(15f);
					pdfPCell43.setBorderWidthTop(0.3f);

					Paragraph langSkillLvl = new Paragraph("技術レベル", customFontBold9);
					PdfPCell pdfPCell44 = new PdfPCell(langSkillLvl);
					pdfPCell44.setBorder(0);
					pdfPCell44.setBackgroundColor(customColor);
					pdfPCell44.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell44.setMinimumHeight(15f);
					pdfPCell44.setBorderWidthTop(0.3f);
					pdfPCell44.setBorderWidthRight(0.5f);
					pdfPTable4.addCell(pdfPCell41);
					pdfPTable4.addCell(pdfPCell42);
					pdfPTable4.addCell(pdfPCell43);
					pdfPTable4.addCell(pdfPCell44);
					threshold += 1f;

					for (int i = 0; i < langcertObj.size(); i++) {
						threshold += 1f;
						Paragraph eng = new Paragraph(langcertObj.get(i).getLanguageType(), customFont9);
						PdfPCell pdfPCell45 = new PdfPCell(eng);
						pdfPCell45.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell45.setBorderWidthBottom(0.3f);
						pdfPCell45.setHorizontalAlignment(Element.ALIGN_CENTER);
						// pdfPCell45.setPaddingTop(4f);
						pdfPCell45.setVerticalAlignment(Element.ALIGN_MIDDLE);

						pdfPCell45.setMinimumHeight(23f);
						pdfPTable4.addCell(pdfPCell45);

						Paragraph eng1 = new Paragraph(langcertObj.get(i).getDegreeCertification() != null
								&& !langcertObj.get(i).getDegreeCertification().isEmpty()
										? langcertObj.get(i).getDegreeCertification()
										: "N.A",
								customFont9);
						PdfPCell pdfPCell46 = new PdfPCell(eng1);
						pdfPCell46.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell46.setBorderWidthBottom(0.3f);
						// pdfPCell46.setPaddingTop(4f);
						pdfPCell46.setVerticalAlignment(Element.ALIGN_MIDDLE);

						pdfPCell46.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell46.setMinimumHeight(23f);
						pdfPTable4.addCell(pdfPCell46);

						Integer reading = langcertObj.get(i).getReading() != null ? langcertObj.get(i).getReading() : 0;
						Integer writing = langcertObj.get(i).getWriting() != null ? langcertObj.get(i).getWriting() : 0;
						Integer speaking = langcertObj.get(i).getSpeaking() != null ? langcertObj.get(i).getSpeaking()
								: 0;

						Integer avg = (reading + writing + speaking) / 3;
						
						String languageLevel = "";
						if (avg == 0) {
							languageLevel = "該当なし"; // "N.A" in Japanese
						} else if (avg == 1) {
							languageLevel = "初級"; // "Beginner" in Japanese
						} else if (avg == 2) {
							languageLevel = "中級"; // "Intermediate" in Japanese
						} else if (avg == 3) {
							languageLevel = "上級"; // "Advanced" in Japanese
						} else {
							languageLevel = "該当なし"; // "N.A" in Japanese
						}

						Paragraph eng2 = new Paragraph(languageLevel, customFont9);
						PdfPCell pdfPCell47 = new PdfPCell(eng2);
						pdfPCell47.setBorder(0);
						if (langcertObj.size() - 1 == i)
							pdfPCell47.setBorderWidthBottom(0.3f);
						// pdfPCell47.setPaddingTop(4f);
						pdfPCell47.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell47.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell47.setMinimumHeight(23f);
						pdfPCell47.setBorderWidthRight(0.5f);
						pdfPTable4.addCell(pdfPCell47);
					}

					document.add(pdfPTable4);

				}

				List<SkillsMaster> techObj = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty())
						.collect(Collectors.toList());

				if (techObj != null && !techObj.isEmpty()) {
					PdfPTable pdfPTable5 = new PdfPTable(4);
					pdfPTable5.setWidthPercentage(100);
					pdfPTable5.setWidths(new float[] { 20.1f, 32f, 32f, 32f });

					Paragraph techSkillsHead = new Paragraph("技術スキル", customFont10);
					PdfPCell pdfPCell51 = new PdfPCell(techSkillsHead);
					pdfPCell51.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell51.setBackgroundColor(customColor);
					pdfPCell51.setBorder(0);
					pdfPCell51.setBorderWidthRight(0.6f);
					pdfPCell51.setBorderWidthLeft(0.6f);
					pdfPCell51.setBorderWidthBottom(0.3f);
					pdfPCell51.setBorderWidthTop(0.3f);
					pdfPCell51.setRowspan(techObj.size() + 1);

					Paragraph technology = new Paragraph("技術", customFontBold9);
					PdfPCell pdfPCell52 = new PdfPCell(technology);
					pdfPCell52.setBorder(0);
					pdfPCell52.setBackgroundColor(customColor);
					pdfPCell52.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell52.setMinimumHeight(15f);
					pdfPCell52.setBorderWidthTop(0.3f);

					Paragraph techSkills = new Paragraph("スキル", customFontBold9);
					PdfPCell pdfPCell53 = new PdfPCell(techSkills);
					pdfPCell53.setBorder(0);
					pdfPCell53.setBackgroundColor(customColor);
					pdfPCell53.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell53.setMinimumHeight(15f);
					pdfPCell53.setBorderWidthTop(0.3f);

					Paragraph techExp = new Paragraph("経験 (年数)", customFontBold9);
					PdfPCell pdfPCell54 = new PdfPCell(techExp);
					pdfPCell54.setBorder(0);
					pdfPCell54.setBackgroundColor(customColor);
					pdfPCell54.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell54.setMinimumHeight(15f);
					pdfPCell54.setBorderWidthTop(0.3f);
					pdfPCell54.setBorderWidthRight(0.5f);

					pdfPTable5.addCell(pdfPCell51);
					pdfPTable5.addCell(pdfPCell52);
					pdfPTable5.addCell(pdfPCell53);
					pdfPTable5.addCell(pdfPCell54);

					threshold += 1f;

					for (int i = 0; i < techObj.size(); i++) {
						PdfPCell pdfPCell56 = new PdfPCell(new Paragraph(techObj.get(i).getTechType(), customFont9));
						pdfPCell56.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell56.setBorderWidthBottom(0.3f);
						pdfPCell56.setMinimumHeight(23f);
						pdfPCell56.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell56.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPTable5.addCell(pdfPCell56);

						PdfPCell pdfPCell57 = new PdfPCell(new Paragraph(techObj.get(i).getTechSkillName() != null
								&& !techObj.get(i).getTechSkillName().isEmpty() ? techObj.get(i).getTechSkillName()
										: "",
								customFont9));
						pdfPCell57.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell57.setBorderWidthBottom(0.3f);
						pdfPCell57.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell57.setMinimumHeight(23f);
						pdfPCell57.setVerticalAlignment(Element.ALIGN_MIDDLE);						
						pdfPTable5.addCell(pdfPCell57);

						PdfPCell pdfPCell58 = new PdfPCell(new Paragraph(techObj.get(i).getTechExperienece() != null
								&& !techObj.get(i).getTechExperienece().isEmpty() ? techObj.get(i).getTechExperienece()
										: "",
								customFont9));
						pdfPCell58.setBorder(0);
						if (i == techObj.size() - 1)
							pdfPCell58.setBorderWidthBottom(0.3f);
						pdfPCell58.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell58.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell58.setMinimumHeight(23f);
						pdfPCell58.setBorderWidthRight(0.5f);						
						pdfPTable5.addCell(pdfPCell58);
						threshold += 2f;
					}

					document.add(pdfPTable5);
//					for (int i = 0; i < 4; i++) {
//						if (pdfPTable5.getRow(i) != null)
//							for (int j = 0; j < 4; j++) {
//								if (pdfPTable5.getRow(i).getCells()[j] != null) {
//									System.out.println(pdfPTable5.getRow(i).getCells()[j].getBottom() + " "
//											+ pdfPTable5.getRow(i).getCells()[j].getPhrase());
//								} else
//									continue;
//							}
//					}
//				}

			}

			List<WorkHistoryMaster> whm;
			if(isOuterEmp) {
				 whm = workHistRepo.getOuterEmployeeWorkHistory(employeeId);
			}else {
				 whm = employeeMaster.getWorkHistoryMaster();
			}
			List<String> profSum = whm.stream()
					.filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
					.map(i -> i.getProfileSummery()).collect(Collectors.toList());
			if (whm != null && !whm.isEmpty()) {
				if (profSum != null && !profSum.isEmpty()) {
					PdfPTable pdfPTable7 = new PdfPTable(2);
					pdfPTable7.setWidthPercentage(100);
					pdfPTable7.setWidths(new float[] { 10.47f, 50f });
					PdfPCell pdfPCell71 = new PdfPCell(new Paragraph("特記事項", customFont10));
					pdfPCell71.setBackgroundColor(customColor);
					pdfPCell71.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell71.setBorder(0);
					pdfPCell71.setBorderWidthRight(0.6f);
					pdfPCell71.setBorderWidthBottom(0.3f);
					pdfPCell71.setMinimumHeight(60f);
					pdfPCell71.setBorderWidthTop(0.3f);
				    pdfPCell71.setBorderWidthLeft(0.6f);

					String x = null;
					if (profSum != null && !profSum.isEmpty()) {
						x = whm.stream().filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
								.map(i -> i.getProfileSummery()).collect(Collectors.toList()).get(0);
					} else {
						x = "";
					}
					PdfPCell pdfPCell72 = new PdfPCell(new Paragraph(x, customFont9));
					pdfPCell72.setBorder(0);
					pdfPCell72.setBorderWidthTop(0.3f);
					pdfPCell72.setBorderWidthBottom(0.6f);
					pdfPCell72.setBorderWidthRight(0.5f);
					pdfPTable7.addCell(pdfPCell71);
					pdfPTable7.addCell(pdfPCell72);
					document.add(pdfPTable7);
				}
				document.add(Chunk.NEWLINE);

				List<WorkHistoryMaster> whm1 = whm.stream()
						.filter(i -> i.getProjectName() != null && !i.getProjectName().isEmpty())
						.collect(Collectors.toList());

				whm1.sort(Comparator.nullsLast(Comparator
						.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
				Collections.reverse(whm1);
				if (whm1 != null && !whm1.isEmpty()) {
					Paragraph title1 = new Paragraph("業務経歴（No.1から新しい順番で記載）", customFont12);
					title1.setAlignment(Element.ALIGN_CENTER);
					document.add(title1);

					Paragraph space = new Paragraph(" ", customFont9);
					space.setAlignment(Element.ALIGN_CENTER);
					document.add(space);

					PdfPTable pdfPTable8 = new PdfPTable(4);
					pdfPTable8.setTableEvent(new BorderEvent());
					pdfPTable8.setWidthPercentage(100);
					pdfPTable8.setWidths(new float[] { 18f, 30f, 30f, 30f });
					PdfPCell pdfPCell801 = new PdfPCell(new Paragraph("期間", customFont10));
					pdfPCell801.setBackgroundColor(customColor);
					pdfPCell801.setMinimumHeight(20f);
					pdfPCell801.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell801.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPCell801.setBorderWidthRight(0.2f);

					PdfPCell pdfPCell802 = new PdfPCell(new Paragraph("作業内容", customFont10));
					pdfPCell802.setBackgroundColor(customColor);
					pdfPCell802.setBorderWidthLeft(0.2f);
					pdfPCell802.setColspan(3);
					pdfPCell802.setMinimumHeight(20f);
					pdfPCell802.setVerticalAlignment(Element.ALIGN_MIDDLE);
					pdfPCell802.setHorizontalAlignment(Element.ALIGN_CENTER);
					pdfPTable8.addCell(pdfPCell801);
					pdfPTable8.addCell(pdfPCell802);
					for (int i = 0; i < whm1.size(); i++) {
						PdfPCell pdfPCell811 = new PdfPCell(new Paragraph(whm1.get(i).getProjectTimeFrom1() != null
								&& !whm1.get(i).getProjectTimeFrom1().isEmpty() ? whm1.get(i).getProjectTimeFrom1()
										: "",
								customFont9));

						pdfPCell811.setBorder(0);
						pdfPCell811.setMinimumHeight(15f);
						pdfPCell811.setBorderWidthLeft(0.4f);
						pdfPCell811.setBorderWidthRight(0.2f);
						pdfPCell811.setBorderWidthTop(0.25f);
						pdfPCell811.setBorderWidthBottom(0);
						pdfPCell811.setVerticalAlignment(Element.ALIGN_MIDDLE);
						pdfPCell811.setHorizontalAlignment(Element.ALIGN_CENTER);
						pdfPCell811.setBackgroundColor(customColor);
						Paragraph paragraph1 = new Paragraph();
						paragraph1.add(new Chunk("事業名: ", customFontBold9));
						paragraph1.add(new Chunk(whm1.get(i).getProjectName(), customFont9));
						PdfPCell pdfPCell812 = new PdfPCell(paragraph1);
						pdfPCell812.setBorder(0);
						pdfPCell812.setBorderWidthTop(0.25f);
						pdfPCell812.setColspan(2);
						pdfPCell812.setMinimumHeight(20f);
						pdfPCell812.setBorderWidthLeft(0.2f);

						String clientName = whm1.get(i).getClientId() != null ? whm1.get(i).getClient().getClientname()
								: whm1.get(i).getClientName() != null ? whm1.get(i).getClientName() : "";
						Paragraph paragraph7 = new Paragraph();
						paragraph7.add(new Chunk("顧客名: ", customFontBold9));
						paragraph7.add(new Chunk(clientName, customFont9));
						PdfPCell pdfPCell813 = new PdfPCell(paragraph7);
						pdfPCell813.setBorder(0);
						pdfPCell813.setColspan(2);
						pdfPCell813.setBorderWidthTop(0.25f);
						pdfPCell813.setBorderWidthRight(0.5f);
						pdfPCell813.setMinimumHeight(20f);

						PdfPCell pdfPCell821 = new PdfPCell(new Paragraph("~", customFont9));
						pdfPCell821.setBorderWidthLeft(0.4f);
						pdfPCell821.setBorderWidthRight(0.2f);
						pdfPCell821.setBorderWidthBottom(0);
						pdfPCell821.setBorderWidthTop(0);
						pdfPCell821.setMinimumHeight(20f);
						pdfPCell821.setHorizontalAlignment(Element.ALIGN_CENTER);

						Paragraph paragraph2 = new Paragraph();
						paragraph2.add(new Chunk("概要: ", customFontBold9));
						String projectDetails = whm1.get(i).getProjectDetail() != null ? whm1.get(i).getProjectDetail()
								: "";
						paragraph2.add(new Chunk(projectDetails, customFont9));
						PdfPCell pdfPCell822 = new PdfPCell(paragraph2);
						pdfPCell822.setBorder(0);
						pdfPCell822.setColspan(3);
						pdfPCell822.setRowspan(2);
						pdfPCell822.setBorderWidthRight(0.5f);
						pdfPCell822.setMinimumHeight(20f);
						pdfPCell822.setBorderWidthLeft(0.2f);

						PdfPCell pdfPCell831 = new PdfPCell(new Paragraph(
								whm1.get(i).getProjectTimeTo1() != null && !whm1.get(i).getProjectTimeTo1().isEmpty()
										? whm1.get(i).getProjectTimeTo1()
										: "",
								customFont9));
						pdfPCell831.setBorderWidthLeft(0.4f);
						pdfPCell831.setBorderWidthRight(0.2f);
						pdfPCell831.setBorderWidthBottom(0);
						pdfPCell831.setBorderWidthTop(0);
						pdfPCell831.setRowspan(2);
						pdfPCell831.setMinimumHeight(15f);
						pdfPCell831.setHorizontalAlignment(Element.ALIGN_CENTER);

						String technologies = whm1.get(i).getTechnicalDescription() != null
								? whm1.get(i).getTechnicalDescription()
								: "";

						Paragraph paragraph3 = new Paragraph();
						paragraph3.add(new Chunk("技術: ", customFontBold9));
						paragraph3.add(new Chunk(technologies, customFont9));
						PdfPCell pdfPCell842 = new PdfPCell(paragraph3);
						pdfPCell842.setBorder(0);
						pdfPCell842.setColspan(3);
						pdfPCell842.setBorderWidthRight(0.5f);
						pdfPCell842.setMinimumHeight(20f);
						pdfPCell842.setBorderWidthLeft(0.2f);

						Date joining = whm1.get(i).getProjectTimeFrom();
						Date release = whm1.get(i).getProjectTimeTo();

						if (release == null)
							release = new Date();
						long diffInMillies = Math.abs(release.getTime() - joining.getTime());
						long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
						long year = diff / 365;
						long m = diff % 365;
						m = m / 30;
						m += year * 12;

						PdfPCell pdfPCell851 = new PdfPCell(new Paragraph(m + " Months", customFont9));
						pdfPCell851.setBorderWidthTop(0);
						pdfPCell851.setMinimumHeight(15f);
						pdfPCell851.setBorderWidthLeft(0.4f);
						pdfPCell851.setBorderWidthRight(0.2f);
						pdfPCell851.setBorderWidthBottom(0.25f);
						pdfPCell851.setHorizontalAlignment(Element.ALIGN_CENTER);

						String teamNo = whm1.get(i).getNumberOfPeople() != null
								? whm1.get(i).getNumberOfPeople().toString()
								: "";
						Paragraph paragraph4 = new Paragraph();
						paragraph4.add(new Chunk("人数: ", customFontBold9));
						paragraph4.add(new Chunk(teamNo, customFont9));

						PdfPCell pdfPCell852 = new PdfPCell(paragraph4);
						pdfPCell852.setBorder(0);
						pdfPCell852.setBorderWidthBottom(0.25f);
						pdfPCell852.setMinimumHeight(15f);
						pdfPCell852.setBorderWidthLeft(0.2f);

						String role = whm1.get(i).getRole() != null ? whm1.get(i).getRole() : "";
						Paragraph paragraph5 = new Paragraph();
						paragraph5.add(new Chunk("職位: ", customFontBold9));
						paragraph5.add(new Chunk(role, customFont9));
						PdfPCell pdfPCell853 = new PdfPCell(paragraph5);
						pdfPCell853.setBorder(0);
						pdfPCell853.setBorderWidthBottom(0.25f);
						pdfPCell853.setMinimumHeight(15f);

						String loc = whm1.get(i).getWorkPlace() != null ? whm1.get(i).getWorkPlace() : "";

						Paragraph paragraph6 = new Paragraph();
						paragraph6.add(new Chunk("作業場所: ", customFontBold9));
						paragraph6.add(new Chunk(loc, customFont9));
						PdfPCell pdfPCell854 = new PdfPCell(paragraph6);
						pdfPCell854.setBorder(0);
						pdfPCell854.setBorderWidthBottom(0.25f);
						pdfPCell854.setBorderWidthRight(0.5f);
						pdfPCell854.setMinimumHeight(15f);

						pdfPTable8.addCell(pdfPCell811);
						pdfPTable8.addCell(pdfPCell812);
						pdfPTable8.addCell(pdfPCell813);
						pdfPTable8.addCell(pdfPCell821);
						pdfPTable8.addCell(pdfPCell822);
						pdfPTable8.addCell(pdfPCell831);
						pdfPTable8.addCell(pdfPCell842);
						pdfPTable8.addCell(pdfPCell851);
						pdfPTable8.addCell(pdfPCell852);
						pdfPTable8.addCell(pdfPCell853);
						pdfPTable8.addCell(pdfPCell854);

					}
					document.add(pdfPTable8);
//					for (int i = 0; i < 20; i++) {
//						if (pdfPTable8.getRow(i) != null)
//							for (int j = 0; j < 4; j++) {
//								if (pdfPTable8.getRow(i).getCells()[j] != null)
//									System.out.println(pdfPTable8.getRow(i).getCells()[j].getBottom() + " "
//											+ pdfPTable8.getRow(i).getCells()[j].getPhrase());
//								else
//									continue;
//							}
					}
				}

			}
			document.close();
			return outputStream;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}	
}
