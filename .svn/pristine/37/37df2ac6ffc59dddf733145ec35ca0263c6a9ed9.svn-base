package com.indosakura.employeeskillsheet.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.indosakura.employeeskillsheet.repository.OuterEmployeeMasterRepository;
import com.indosakura.employeeskillsheet.service.ResumeReportPdfService;
import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.geom.Rectangle;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.HorizontalAlignment;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;
import com.itextpdf.layout.property.VerticalAlignment;
import com.itextpdf.layout.renderer.CellRenderer;
import com.itextpdf.layout.renderer.DocumentRenderer;
import com.itextpdf.layout.renderer.DrawContext;
import com.itextpdf.layout.renderer.IRenderer;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Font;
import com.itextpdf.text.Phrase;

@Service
public class ResumeReportPdfImpl implements ResumeReportPdfService {

	@Autowired
	EmployeeRepository employeeRepository;

	@Override
	public ByteArrayOutputStream generatePdfReportWithTables(String id) throws IOException {

		EmployeeMaster e = employeeRepository.findByEmpId(id);
		if (e != null) {
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

			PdfWriter writer = new PdfWriter(outputStream);
			PdfDocument pdfDocument = new PdfDocument(writer);
			Document document = new Document(pdfDocument);

			Paragraph title = new Paragraph("Resume");
			title.setTextAlignment(TextAlignment.CENTER);
			// title.setMarginLeft(10f);
			title.setFontSize(12).setBold();
			document.add(title);

			//
			createTableForBasicInfo(document, e);
			// Add some space between the tables (you can adjust this as needed)
			document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			//
			if (e.getWorkHistoryMaster().stream()
					.filter(i -> (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForProfileSummary(document,
						(e.getWorkHistoryMaster().stream()
								.filter(i -> (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()))
								.collect(Collectors.toList())));
				// Add some space between the tables (you can adjust this as needed)
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			//
			if (e.getWorkHistoryMaster().stream()
					.filter(i -> (i.getInstituteName() != null && !i.getInstituteName().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForRecentEducationalBackground(document,
						e.getWorkHistoryMaster().stream()
								.filter(i -> (i.getInstituteName() != null && !i.getInstituteName().isEmpty()))
								.collect(Collectors.toList()));
				// Add some space between the tables (you can adjust this as needed)
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			//
			if (e.getSkillsMaster().stream()
					.filter(i -> (i.getLanguageType() != null && !i.getLanguageType().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForLanguageSkills(document,
						e.getSkillsMaster().stream()
								.filter(i -> (i.getLanguageType() != null && !i.getLanguageType().isEmpty()))
								.collect(Collectors.toList()));
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			// Add some space between the tables (you can adjust this as needed)

			//
			if (e.getSkillsMaster().stream().filter(i -> (i.getTechType() != null && !i.getTechType().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForTechnicalSkills(document,
						(e.getSkillsMaster().stream()
								.filter(i -> (i.getTechType() != null && !i.getTechType().isEmpty()))
								.collect(Collectors.toList())));
				// Add some space between the tables (you can adjust this as needed)
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			//

			if (e.getWorkHistoryMaster().stream()
					.filter(i -> (i.getProjectName() != null && !i.getProjectName().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForWorkExperience(document,
						e.getWorkHistoryMaster().stream()
								.filter(i -> (i.getProjectName() != null && !i.getProjectName().isEmpty()))
								.collect(Collectors.toList()));
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			document.close();
			return outputStream;
		}
		return null;
	}

	/**
	 * @param document
	 * @param list
	 * @throws IOException
	 */
	private void createTableForWorkExperience(Document document, List<WorkHistoryMaster> e) throws IOException {
		e.sort(Comparator.nullsLast(
				Comparator.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
		Collections.reverse(e);

		Table table = new Table(UnitValue.createPercentArray(new float[] { 15f, 155f }));

		table.setMarginLeft(1f);
		table.setBorderBottom(new SolidBorder(1));
		Font zapfdingbats = new Font();
		Chunk bullet = new Chunk("\u2022", zapfdingbats);
		Paragraph title = new Paragraph(bullet + " " + "Work Experience ( Listed in order from the newest in No.1 )");
		title.setTextAlignment(TextAlignment.LEFT);
		title.setFontSize(10).setBold();
		document.add(title);

//		// Set the background color for header cells
		DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB
//		// Add header cells with the specified background color
		Cell headerCell = new Cell().add(new Paragraph("Sl No."));
		headerCell.setMaxWidth(40);
		headerCell.setBackgroundColor(backgroundColor);
		headerCell.setTextAlignment(TextAlignment.CENTER);
		headerCell.setFontSize(10);
		headerCell.setPadding(3f);
		table.addHeaderCell(headerCell);
//
		Cell headerCell1 = new Cell().add(new Paragraph("Work Description"));
		headerCell1.setMaxWidth(320);
		headerCell1.setBackgroundColor(backgroundColor);
		headerCell1.setTextAlignment(TextAlignment.CENTER);
		headerCell1.setVerticalAlignment(VerticalAlignment.MIDDLE);

		headerCell1.setFontSize(10);
		table.addHeaderCell(headerCell1);

		Integer count = 1;
		for (WorkHistoryMaster workHistoryMaster : e) {

			Cell cell1 = new Cell();
			cell1.add(new Paragraph(""));
			cell1.setPadding(0f);

			cell1.setBorderBottom(null);

			table.addCell(cell1);

			Cell cellA = new Cell();
			Cell cellB = new Cell();
			Cell cellC = new Cell();
			Cell cellD = new Cell();
			Cell cellE = new Cell();
			Cell cellF = new Cell();

			// Add content to each cell in the row (you can customize this part)
			cellA.add(new Paragraph("Time Period"));
			cellA.setBackgroundColor(backgroundColor);
			cellA.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellA.setTextAlignment(TextAlignment.LEFT);
			cellA.setBorderTop(null);
			cellA.setBorderLeft(null);
			cellA.setBorderBottom(null);
			cellA.setPadding(3f);
			cellA.setFontSize(10);
			cellA.setMinWidth(88f);

			cellB.add(new Paragraph(
					workHistoryMaster.getProjectTimeFrom() != null ? workHistoryMaster.getProjectTimeFrom().toString()
							: ""));
			cellB.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB.setTextAlignment(TextAlignment.CENTER);
			cellB.setBorderTop(null);
			cellB.setBorderLeft(null);
			cellB.setBorderBottom(null);
			cellB.setFontSize(10);
			cellB.setMinWidth(80f);

			cellC.add(new Paragraph("~"));
			cellC.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellC.setTextAlignment(TextAlignment.CENTER);
			cellC.setBorderTop(null);
			cellC.setBorderLeft(null);
			cellC.setBorderBottom(null);
			cellC.setBorderTop(null);
			cellC.setBorderLeft(null);
			cellC.setBorderBottom(null);
			cellC.setPadding(0f);
			cellC.setFontSize(10);
			cellC.setMinWidth(10f);

			cellD.add(new Paragraph(
					workHistoryMaster.getProjectTimeTo() != null ? workHistoryMaster.getProjectTimeTo().toString()
							: ""));
			cellD.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellD.setTextAlignment(TextAlignment.CENTER);
			cellD.setBorderTop(null);
			cellD.setBorderLeft(null);
			cellD.setBorderBottom(null);
			cellD.setFontSize(10);
			cellD.setFontSize(10);
			cellD.setMinWidth(80f);

			cellE.add(new Paragraph("Industry/Business"));
			cellE.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellE.setTextAlignment(TextAlignment.LEFT);
			cellE.setBackgroundColor(backgroundColor);
			cellE.setPadding(3f);
			cellE.setBorderTop(null);
			cellE.setBorderLeft(null);
			cellE.setBorderBottom(null);
			cellE.setFontSize(10);
			cellE.setMinWidth(100f);
			cellF.add(
					new Paragraph(workHistoryMaster.getIndustry() != null && !workHistoryMaster.getIndustry().isEmpty()
							? workHistoryMaster.getIndustry()
							: ""));
			cellF.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellF.setTextAlignment(TextAlignment.CENTER);
			cellF.setBorderTop(null);
			cellF.setBorderLeft(null);
			cellF.setBorderRight(null);
			cellF.setBorderBottom(null);
			cellF.setFontSize(10);
			cellF.setMinWidth(50f);
			// Create a new row and add cells to it
			Table dynamicRow = new Table(9);
			dynamicRow.addCell(cellA);
			dynamicRow.addCell(cellB);
			dynamicRow.addCell(cellC);
			dynamicRow.addCell(cellD);
			dynamicRow.addCell(cellE);
			dynamicRow.addCell(cellF);

			// Add the dynamic row to the table
			Cell newCell = new Cell();
			newCell.setPadding(0f);
//			cell1.setBorderBottom(null);
			newCell.add(dynamicRow);
			table.addCell(newCell);

			Cell cell2 = new Cell();
			cell2.add(new Paragraph(""));
			cell2.setBorderTop(null);

			cell2.setBorderBottom(null);

			table.addCell(cell2);

			Cell cellA1 = new Cell();
			Cell cellA2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellA1.add(new Paragraph("Overview"));

			cellA1.setBackgroundColor(backgroundColor);
			cellA1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellA1.setTextAlignment(TextAlignment.LEFT);
			// cellA1.setTextAlignment(TextAlignment.LEFT);
			cellA1.setBorderTop(null);
			cellA1.setBorderLeft(null);
			cellA1.setPadding(3f);
			cellA1.setBorderBottom(null);
			cellA1.setFontSize(10);
			cellA1.setMinWidth(88f);
			cellA2.add(new Paragraph(
					workHistoryMaster.getProjectDetail() != null && !workHistoryMaster.getProjectDetail().isEmpty()
							? workHistoryMaster.getProjectDetail()
							: ""));
			// cellA2.setTextAlignment(TextAlignment.CENTER);
			cellA2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellA2.setBorderTop(null);
			cellA2.setBorderLeft(null);
			cellA2.setBorderBottom(null);
			cellA2.setBorderRight(null);
			cellA2.setPadding(4f);
			cellA2.setFontSize(10);
			cellA2.setMinWidth(50f);

			Table dynamicRow1 = new Table(3);
			dynamicRow1.addCell(cellA1);
			dynamicRow1.addCell(cellA2);
			Cell newCell1 = new Cell();
			newCell1.setPadding(0f);
//			cell1.setBorderBottom(null);
			newCell1.add(dynamicRow1);
			// Add the dynamic row to the table
			table.addCell(newCell1);

			Cell cell3 = new Cell();
			cell3.add(new Paragraph(count.toString()));
			cell3.setBorderTop(null);
			cell3.setTextAlignment(TextAlignment.CENTER);
			cell3.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cell3.setBorderBottom(null);

			table.addCell(cell3);

			Cell cellB1 = new Cell();
			Cell cellB2 = new Cell();
			Cell cellB3 = new Cell();
			Cell cellB4 = new Cell();
			Cell cellB5 = new Cell();
			Cell cellB6 = new Cell();
			Cell cellB7 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellB1.add(new Paragraph("Framework"));
			cellB1.setBackgroundColor(backgroundColor);
			cellB1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB1.setTextAlignment(TextAlignment.LEFT);
			cellB1.setBorderTop(null);
			cellB1.setBorderLeft(null);
			cellB1.setPadding(3f);
			cellB1.setBorderBottom(null);
			cellB1.setFontSize(10);
			cellB1.setMinWidth(88f);
			cellB2.add(new Paragraph("Role"));
			cellB2.setBackgroundColor(backgroundColor);
			cellB2.setBorderTop(null);
			cellB2.setBorderLeft(null);
			cellB2.setBorderBottom(null);
			cellB2.setFontSize(10);
			cellB2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB3.add(new Paragraph(workHistoryMaster.getRole() != null && !workHistoryMaster.getRole().isEmpty()
					? workHistoryMaster.getRole()
					: ""));
			cellB3.setTextAlignment(TextAlignment.CENTER);
			cellB3.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB3.setBorderTop(null);
			cellB3.setBorderLeft(null);
			cellB3.setBorderBottom(null);
			cellB3.setMinWidth(90f);
			cellB3.setFontSize(10);
			cellB4.add(new Paragraph("No. of People"));
			cellB4.setBackgroundColor(backgroundColor);
			cellB4.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB4.setTextAlignment(TextAlignment.CENTER);
			cellB4.setBorderTop(null);
			cellB4.setBorderLeft(null);
			cellB4.setBorderBottom(null);
			cellB4.setPadding(-1f);
			cellB4.setFontSize(10);
			cellB4.setMinWidth(77f);
			cellB5.add(new Paragraph(
					workHistoryMaster.getNumberOfPeople() != null ? workHistoryMaster.getNumberOfPeople().toString()
							: ""));
			cellB5.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB5.setTextAlignment(TextAlignment.CENTER);
			cellB5.setBorderTop(null);
			cellB5.setBorderLeft(null);
			cellB5.setBorderBottom(null);
			cellB5.setPadding(-1f);
			cellB5.setFontSize(10);
			cellB5.setMinWidth(50f);
			cellB6.add(new Paragraph("Work Place"));
			cellB6.setBackgroundColor(backgroundColor);
			cellB6.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB6.setTextAlignment(TextAlignment.CENTER);
			cellB6.setBorderTop(null);
			cellB6.setBorderLeft(null);
			cellB6.setBorderBottom(null);
			cellB6.setPadding(-1f);
			cellB6.setFontSize(10);
			cellB6.setMinWidth(70f);
			cellB7.add(new Paragraph(
					workHistoryMaster.getWorkPlace() != null && !workHistoryMaster.getWorkPlace().isEmpty()
							? workHistoryMaster.getWorkPlace()
							: ""));
			cellB7.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB7.setTextAlignment(TextAlignment.CENTER);
			cellB7.setBorderTop(null);
			cellB7.setBorderLeft(null);
			cellB7.setBorderRight(null);
			cellB7.setBorderBottom(null);
			cellB7.setPadding(-1f);
			cellB7.setFontSize(10);
			cellB7.setMinWidth(50f);

			Table dynamicRow2 = new Table(7);
			dynamicRow2.addCell(cellB1);
			dynamicRow2.addCell(cellB2);
			dynamicRow2.addCell(cellB3);
			dynamicRow2.addCell(cellB4);
			dynamicRow2.addCell(cellB5);
			dynamicRow2.addCell(cellB6);
			dynamicRow2.addCell(cellB7);
			Cell newCell2 = new Cell();
			newCell2.setPadding(0f);
			newCell2.setBorderBottom(null);
			newCell2.add(dynamicRow2);
			// Add the dynamic row to the table
			table.addCell(newCell2);
			// Create a new row and add cells to it

			Cell cell4 = new Cell();
			cell4.add(new Paragraph(""));
			cell4.setBorderTop(null);

			cell4.setBorderBottom(null);

			table.addCell(cell4);

			Cell cellC1 = new Cell();
			Cell cellC2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellC1.add(new Paragraph("Work In-charge"));
			cellC1.setBackgroundColor(backgroundColor);
			cellC1.setTextAlignment(TextAlignment.LEFT);
			cellC1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellC1.setPadding(3f);
			cellC1.setBorderTop(null);
			cellC1.setBorderLeft(null);
			cellC1.setBorderBottom(null);
			cellC1.setFontSize(10);
			cellC1.setMinWidth(88f);
			if (workHistoryMaster.getSalesManagerId() != null) {
				EmployeeMaster x = employeeRepository.findEmpById(workHistoryMaster.getSalesManagerId().toString());
				if (x != null) {
					String firstName = x.getFirstName() != null ? x.getFirstName() : "";
					String middleName = x.getMiddleName() != null ? x.getMiddleName() : "";
					String lastName = x.getLastName() != null ? x.getLastName() : "";
					cellC2.add(new Paragraph(firstName + " " + middleName + " " + lastName));
				} else {
					cellC2.add(new Paragraph(""));
				}
			} else {
				cellC2.add(new Paragraph(""));
			}

			cellC2.setTextAlignment(TextAlignment.CENTER);
			cellC2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellC2.setBorderTop(null);
			cellC2.setBorderLeft(null);
			cellC2.setBorderRight(null);
			cellC2.setBorderBottom(null);
			cellC2.setPadding(4f);
			cellC2.setFontSize(10);
			cellC2.setMinWidth(50f);

			Table dynamicRow3 = new Table(2);
			dynamicRow3.addCell(cellC1);
			dynamicRow3.addCell(cellC2);
			Cell newCell3 = new Cell();
			newCell3.setPadding(0f);
//			newCell3.setBorderBottom(null);
			newCell3.add(dynamicRow3);
			// Add the dynamic row to the table
			table.addCell(newCell3);

			Cell cell5 = new Cell();

			cell5.add(new Paragraph(""));
			cell5.setBorderTop(null);

			cell5.setPadding(-1f);
			cell5.setPadding(0f);
			cell5.setBorderBottom(null);
			table.addCell(cell5);

			Cell cellD1 = new Cell();
			Cell cellD2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellD1.add(new Paragraph("Work Environment"));
			cellD1.setBackgroundColor(backgroundColor);
			cellD1.setTextAlignment(TextAlignment.LEFT);
			cellD1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellD1.setBorderTop(null);
			cellD1.setBorderLeft(null);
			cellD1.setBorderBottom(null);
			cellD1.setPadding(3f);
			cellD1.setFontSize(10);
			cellD1.setMinWidth(88f);
			cellD2.add(new Paragraph(
					workHistoryMaster.getWorkPlace() != null && !workHistoryMaster.getWorkPlace().isBlank()
							? workHistoryMaster.getWorkPlace()
							: ""));
			cellD2.setTextAlignment(TextAlignment.LEFT);
			cellD2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellD2.setBorderTop(null);
			cellD2.setBorderLeft(null);
			cellD2.setBorderRight(null);
			cellD2.setBorderBottom(null);
			cellD2.setPadding(3f);
			cellD2.setFontSize(10);
			cellD2.setMinWidth(50f);
			System.out.println("Bottom Margin " + document.getBottomMargin());
			Table dynamicRow4 = new Table(2);
			dynamicRow4.addCell(cellD1);
			dynamicRow4.addCell(cellD2);
			Cell newCell4 = new Cell();
			newCell4.setPadding(0f);
			newCell4.setBorderBottom(null);
			newCell4.add(dynamicRow4);
			// Add the dynamic row to the table
			table.addCell(newCell4);

			Cell cell6 = new Cell();

			cell6.add(new Paragraph(""));
			cell6.setPadding(0f);
			cell6.setBorderTop(null);

			cell6.setBorderBottom(null);

			table.addCell(cell6);

			Cell cellE1 = new Cell();
			Cell cellE2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellE1.add(new Paragraph("Details"));
			cellE1.setBackgroundColor(backgroundColor);
			cellE1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellE1.setHorizontalAlignment(HorizontalAlignment.CENTER);
			cellE1.setTextAlignment(TextAlignment.LEFT);
			cellE1.setBorderTop(null);
			cellE1.setBorderLeft(null);
			cellE1.setBorderBottom(null);
			cellE1.setPadding(3f);
			cellE1.setFontSize(10);
			cellE1.setMinWidth(88f);
			cellE2.add(new Paragraph(workHistoryMaster.getTechnicalDescription() != null
					&& !workHistoryMaster.getTechnicalDescription().isEmpty()
							? workHistoryMaster.getTechnicalDescription()
							: ""));
			cellE2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellE2.setHorizontalAlignment(HorizontalAlignment.CENTER);
			cellE2.setTextAlignment(TextAlignment.LEFT);
			cellE2.setBorderTop(null);
			cellE2.setBorderLeft(null);
			cellE2.setBorderRight(null);
			cellE2.setBorderBottom(null);
			cellE2.setPadding(4f);
			cellE2.setBorderTop(null);
			cellE2.setBorderLeft(null);

			// cellE2.setPadding(-1f);
			cellE2.setFontSize(10);
			cellE2.setMinWidth(50f);

			Table dynamicRow5 = new Table(2);
			dynamicRow5.addCell(cellE1);
			dynamicRow5.addCell(cellE2);
			Cell newCell5 = new Cell();
			newCell5.setPadding(0f);
			// newCell5.setBorderBottom(null);
			newCell5.add(dynamicRow5);
			// Add the dynamic row to the table
			table.addCell(newCell5);
			count++;

		}
		document.add(table);

	}

	/**
	 * @param document
	 * @param e
	 */
	/**
	 * @param document
	 * @param e
	 */
	private void createTableForProfileSummary(Document document, List<WorkHistoryMaster> e) {
		// Create the table with three columns
		if (e != null && !e.isEmpty()) {
			Table table = new Table(UnitValue.createPercentArray(new float[] { 80f }));

			// Create a title paragraph
			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph

			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell = new Cell().add(new Paragraph("Profile Summary"));
			headerCell.setMinWidth(518f);
			headerCell.setBackgroundColor(backgroundColor);
			headerCell.setTextAlignment(TextAlignment.CENTER);
			headerCell.setFontSize(10);
			table.addHeaderCell(headerCell);
			// Add header cells with the specified background color
			Cell headerCell1 = new Cell()
					.add(new Paragraph(!CollectionUtils.isEmpty(e) ? e.get(0).getProfileSummery() : ""));
			headerCell1.setMinWidth(518f);
			headerCell1.setMaxHeight(200f);
			// headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			document.add(table);
		}
	}

	/**
	 * @param document
	 * @param list
	 */
	private void createTableForTechnicalSkills(Document document, List<SkillsMaster> e) {
		// Table table = new Table(3);
		if (e != null && !e.isEmpty()) {
			// Create the table with three columns
			Table table = new Table(
					UnitValue.createPercentArray(new float[] { 48.33f, 38.33f, 26.33f, 26.33f, 38.33f }));
			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell1 = new Cell().add(new Paragraph("Type"));
			headerCell1.setMaxWidth(90f);
			headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			Cell headerCell2 = new Cell().add(new Paragraph("Skill Name"));
			headerCell2.setMaxWidth(95f);
			headerCell2.setBackgroundColor(backgroundColor);
			headerCell2.setTextAlignment(TextAlignment.CENTER);
			headerCell2.setFontSize(10);
			table.addHeaderCell(headerCell2);

			Cell headerCell3 = new Cell().add(new Paragraph("Level"));
			headerCell2.setMaxWidth(90f);
			headerCell3.setBackgroundColor(backgroundColor);
			headerCell3.setTextAlignment(TextAlignment.CENTER);
			headerCell3.setFontSize(10);
			table.addHeaderCell(headerCell3);

			Cell headerCell4 = new Cell().add(new Paragraph("Experience"));
			headerCell4.setMaxWidth(90f);
			headerCell4.setBackgroundColor(backgroundColor);
			headerCell4.setTextAlignment(TextAlignment.CENTER);
			headerCell4.setFontSize(10);
			table.addHeaderCell(headerCell4);

			Cell headerCell5 = new Cell().add(new Paragraph("Qualifications"));
			headerCell5.setMinWidth(120f);
			headerCell5.setBackgroundColor(backgroundColor);
			headerCell5.setTextAlignment(TextAlignment.CENTER);
			headerCell5.setFontSize(10);
			table.addHeaderCell(headerCell5);
			e.forEach(i -> {
				if (i.getTechType() != null && !i.getTechType().isEmpty()) {
					Cell c1 = new Cell();
					c1.setFontSize(10f);
					c1.add(new Paragraph(i.getTechType()));
					table.addCell(c1);
					Cell c2 = new Cell();
					c2.setFontSize(10f);
					c2.add(new Paragraph(
							i.getTechSkillName() != null && !i.getTechSkillName().isEmpty() ? i.getTechSkillName()
									: ""));
					table.addCell(c2);
					Cell c3 = new Cell();
					c3.setFontSize(10f);
					c3.setTextAlignment(TextAlignment.CENTER);
					c3.add(new Paragraph(
							i.getTechLevel() != null && !i.getTechLevel().isEmpty() ? i.getTechLevel() : ""));
					table.addCell(c3);
					Cell c4 = new Cell();
					c4.setFontSize(10f);
					c4.setTextAlignment(TextAlignment.CENTER);
					c4.add(new Paragraph(
							i.getTechExperienece() != null && !i.getTechExperienece().isEmpty() ? i.getTechExperienece()
									: ""));
					table.addCell(c4);
					Cell c5 = new Cell();
					c5.setFontSize(10f);
					c5.add(new Paragraph(
							i.getTechDegree() != null && !i.getTechDegree().isEmpty() ? i.getTechDegree() : ""));
					table.addCell(c5);
				}
			});
			// Create a title paragraph
			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Technical Skills");

			title.setTextAlignment(TextAlignment.LEFT);
			title.setFontSize(10).setBold();

			document.add(title);
			document.add(table);
			// Add the "Level" information
			Paragraph levelInfo = new Paragraph("Level: 0-No Work Experience, 1-Beginner, 2-Intermediate, 3-Advanced");
			levelInfo.setTextAlignment(TextAlignment.RIGHT);
			levelInfo.setMarginRight(12f);
			levelInfo.setFontSize(10);
			document.add(levelInfo);
		}
	}

	private void createTableForLanguageSkills(Document document, List<SkillsMaster> e) {
		// Table table = new Table(3);
		if (e != null && !e.isEmpty()) {
			// Create the table with three columns
			Table table = new Table(
					UnitValue.createPercentArray(new float[] { 40.33f, 36.33f, 36.33f, 36.33f, 42.33f }));

			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell1 = new Cell().add(new Paragraph("Language"));
			headerCell1.setMaxWidth(90f);
			headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			Cell headerCell2 = new Cell().add(new Paragraph("Speaking"));
			headerCell2.setMaxWidth(85f);
			headerCell2.setBackgroundColor(backgroundColor);
			headerCell2.setTextAlignment(TextAlignment.CENTER);
			headerCell2.setFontSize(10);
			table.addHeaderCell(headerCell2);

			Cell headerCell3 = new Cell().add(new Paragraph("Reading"));
			headerCell2.setMaxWidth(90f);
			headerCell3.setBackgroundColor(backgroundColor);
			headerCell3.setTextAlignment(TextAlignment.CENTER);
			headerCell3.setFontSize(10);
			table.addHeaderCell(headerCell3);

			Cell headerCell4 = new Cell().add(new Paragraph("Writing"));
			headerCell4.setMaxWidth(90f);
			headerCell4.setBackgroundColor(backgroundColor);
			headerCell4.setTextAlignment(TextAlignment.CENTER);
			headerCell4.setFontSize(10);
			table.addHeaderCell(headerCell4);

			Cell headerCell5 = new Cell().add(new Paragraph("Qualifications"));
			headerCell5.setMinWidth(130f);
			headerCell5.setBackgroundColor(backgroundColor);
			headerCell5.setTextAlignment(TextAlignment.CENTER);
			headerCell5.setFontSize(10);
			table.addHeaderCell(headerCell5);
			e.forEach(i -> {
				if (i.getLanguageType() != null && !i.getLanguageType().isEmpty()) {
					Cell c1 = new Cell();
					c1.setFontSize(10);
					c1.add(new Paragraph(i.getLanguageType()));
					table.addCell(c1);

					Cell c2 = new Cell();
					c2.setFontSize(10);
					c2.setTextAlignment(TextAlignment.CENTER);
					c2.add(new Paragraph(i.getSpeaking() != null ? i.getSpeaking().toString() : ""));
					table.addCell(c2);

					Cell c3 = new Cell();
					c3.setFontSize(10);
					c3.setTextAlignment(TextAlignment.CENTER);
					c3.add(new Paragraph(i.getReading() != null ? i.getReading().toString() : ""));
					table.addCell(c3);

					Cell c4 = new Cell();
					c4.setFontSize(10);
					c4.setTextAlignment(TextAlignment.CENTER);
					c4.add(new Paragraph(i.getWriting() != null ? i.getWriting().toString() : ""));
					table.addCell(c4);

					Cell c5 = new Cell();
					c5.setFontSize(10);

					c5.add(new Paragraph(
							i.getDegreeCertification() != null ? i.getDegreeCertification().toString() : ""));
					table.addCell(c5);
				}
			});
			// Create a title paragraph
			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Language Skills");
			title.setTextAlignment(TextAlignment.LEFT);
			title.setFontSize(10).setBold();
			document.add(title);
			document.add(table);
			// Add the "Level" information
			Paragraph levelInfo = new Paragraph("Level: 0-No Work Experience, 1-Beginner, 2-Intermediate, 3-Advanced");
			levelInfo.setTextAlignment(TextAlignment.RIGHT);
			levelInfo.setMarginRight(12f);
			levelInfo.setFontSize(10);
			document.add(levelInfo);
		}
	}

	private void createTableForRecentEducationalBackground(Document document, List<WorkHistoryMaster> e) {
		// Table table = new Table(3);
		if (e != null && !e.isEmpty()) {
			// Create the table with three columns
			Table table = new Table(UnitValue.createPercentArray(new float[] { 33.33f, 31.33f, 33.33f }));

			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell1 = new Cell().add(new Paragraph("Name of Institute"));
			headerCell1.setMaxWidth(180f);
			headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			Cell headerCell2 = new Cell().add(new Paragraph("Major"));
			headerCell2.setMaxWidth(145f);
			headerCell2.setBackgroundColor(backgroundColor);
			headerCell2.setTextAlignment(TextAlignment.CENTER);
			headerCell2.setFontSize(10);
			table.addHeaderCell(headerCell2);

			Cell headerCell3 = new Cell().add(new Paragraph("Year of Passing"));
			headerCell3.setMaxWidth(75f);
			headerCell3.setBackgroundColor(backgroundColor);
			headerCell3.setTextAlignment(TextAlignment.CENTER);
			headerCell3.setFontSize(10);
			table.addHeaderCell(headerCell3);
			e.forEach(i -> {
				if (i.getInstituteName() != null && !i.getInstituteName().isEmpty()) {
					Cell cell1 = new Cell();
					cell1.setFontSize(10);
					cell1.add(new Paragraph(i.getInstituteName()));
					table.addCell(cell1);

					Cell cell2 = new Cell();
					cell2.setFontSize(10);
					cell2.add(new Paragraph(i.getMajor() != null ? i.getMajor() : ""));
					table.addCell(cell2);

					Cell cell3 = new Cell();
					cell3.setFontSize(10);
					cell3.setTextAlignment(TextAlignment.CENTER);
					cell3.add(new Paragraph(i.getYearOfPassing() != null ? i.getYearOfPassing().toString() : ""));
					table.addCell(cell3);
				}
			});
			// Create a title paragraph
			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Recent Educational Background");
			title.setTextAlignment(TextAlignment.LEFT);
			title.setFontSize(10).setBold();
			document.add(title);
			document.add(table);
		}
	}

	/**
	 * @param document
	 * @param e
	 */
	private void createTableForBasicInfo(Document document, EmployeeMaster e) {
		// Table table = new Table(3);
		// Create table with columns
		// FFF0FF
		Table table = new Table(10);

		// Define the background color
		Color backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

		Font zapfdingbats = new Font();
		Chunk bullet = new Chunk("\u2022", zapfdingbats);
		// Create a title paragraph
		Paragraph title = new Paragraph(bullet + " " + "Basic Information");
		title.setTextAlignment(TextAlignment.LEFT);
		title.setFontSize(10).setBold();
		document.add(title);

//		// Add the title row
//		Cell titleCell = new Cell(1, 10).add(new Paragraph("Basic Information"));
//		// titleCell.setBackgroundColor(backgroundColor);
//		table.addCell(titleCell);

		String firstName = e.getFirstName() != null ? e.getFirstName() : "";
		String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
		String lastName = e.getLastName() != null ? e.getLastName() : "";

		// Add table headers with the specified background color
		addCellWithBackgroundColor(table, "Name(Furigana)", backgroundColor);
		Cell c1 = new Cell();
		c1.setMinWidth(40f);
		c1.setFontSize(10);
		c1.setTextAlignment(TextAlignment.CENTER);
		c1.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c1.add(new Paragraph(firstName + " " + middleName + " " + lastName));
		table.addCell(c1);
		addCellWithBackgroundColor(table, "Name", backgroundColor);
		Cell c2 = new Cell();
		c2.setMinWidth(40f);
		c2.setFontSize(10);
		c2.setTextAlignment(TextAlignment.CENTER);
		c2.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c2.add(new Paragraph(firstName + " " + middleName + " " + lastName));
		table.addCell(c2);
		addCellWithBackgroundColor(table, "DOB", backgroundColor);
		Cell c3 = new Cell();
		c3.setMinWidth(40f);
		c3.setFontSize(10);
		c3.setTextAlignment(TextAlignment.CENTER);
		c3.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c3.add(new Paragraph(e.getDob() != null ? e.getDob().toString() : ""));
		table.addCell(c3);
		addCellWithBackgroundColor(table, "Gender", backgroundColor);
		Cell c5 = new Cell();
		c5.setMinWidth(40f);
		c5.setTextAlignment(TextAlignment.CENTER);
		c5.setFontSize(10);
		c5.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c5.add(new Paragraph(e.getGender() != null ? e.getGender() : ""));
		table.addCell(c5);
		addCellWithBackgroundColor(table, "Nearest Station", backgroundColor);
		Cell c6 = new Cell();
		c6.setMinWidth(40f);
		c6.setFontSize(10);
		c6.setTextAlignment(TextAlignment.CENTER);
		c6.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c6.add(new Paragraph(e.getNearestStation() != null ? e.getNearestStation() : ""));
		table.addCell(c6);
		addCellWithBackgroundColor(table, "Age", backgroundColor);
		Cell c7 = new Cell();
		c7.setMinWidth(40f);
		c7.setBorderBottom(null);
		c7.setFontSize(10);
		c7.setTextAlignment(TextAlignment.CENTER);
		c7.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c7.add(new Paragraph(e.getAge() != null ? e.getAge().toString() : ""));
		table.addCell(c7);
		addCellWithBackgroundColor(table, "Experience", backgroundColor);
		Cell c8 = new Cell();
		c8.setBorderBottom(null);
		c8.setMinWidth(40f);
		c8.setFontSize(10);
		c8.setTextAlignment(TextAlignment.CENTER);
		c8.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c8.add(new Paragraph(e.getCurrent_experience() != null ? e.getCurrent_experience() : ""));
		table.addCell(c8);
		addCellWithBackgroundColor(table, "Nationality", backgroundColor);
		Cell c9 = new Cell();
		c9.setBorderBottom(null);
		c9.setMinWidth(40f);
		c9.setTextAlignment(TextAlignment.CENTER);
		c9.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c9.setFontSize(10);
		c9.add(new Paragraph(e.getNationality() != null ? e.getNationality() : ""));
		table.addCell(c9);
		addCellWithBackgroundColor(table, "In Japan", backgroundColor);
		Cell c10 = new Cell();
		c10.setMinWidth(40f);
		c10.setTextAlignment(TextAlignment.CENTER);
		c10.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c10.setBorderBottom(null);
		c10.setFontSize(10);
		c10.add(new Paragraph(e.getInJapan() != null ? e.getInJapan() : ""));
		table.addCell(c10);
		addCellWithBackgroundColor(table, "Available From", backgroundColor);
		Cell c11 = new Cell();
		c11.setMinWidth(40f);
		c11.setTextAlignment(TextAlignment.CENTER);
		c11.setVerticalAlignment(VerticalAlignment.MIDDLE);
		c11.setBorderBottom(null);
		c11.setFontSize(10);
		c11.add(new Paragraph(e.getAvailableFrom() != null ? e.getAvailableFrom().toString() : ""));
		table.addCell(c11);

		Table table1 = new Table(2);
		Cell cellAdd = new Cell();
		cellAdd.add(new Paragraph("Address"));
		cellAdd.setFontSize(10);
		cellAdd.setVerticalAlignment(VerticalAlignment.MIDDLE);
		cellAdd.setTextAlignment(TextAlignment.CENTER);
		cellAdd.setMinWidth(72.8f);
		cellAdd.setBackgroundColor(backgroundColor);
		table1.addCell(cellAdd);

		Cell cellAdd1 = new Cell();
		cellAdd1.setMinWidth(440.7f);
		cellAdd1.setFontSize(10);
		cellAdd1.setVerticalAlignment(VerticalAlignment.MIDDLE);
		cellAdd1.add(new Paragraph((e.getAddress() != null ? e.getAddress().toString() : "") + " "
				+ (e.getCity() != null ? e.getCity() : "") + " " + (e.getState() != null ? e.getState() : "") + " "
				+ (e.getCountry() != null ? e.getCountry() : "") + " "
				+ (e.getPostalCode() != null ? e.getPostalCode().toString() : "")));
		table1.addCell(cellAdd1);

		document.add(table);
		document.add(table1);

	}

	// Helper method to add a cell with a specified background color
	private void addCellWithBackgroundColor(Table table, String content, Color backgroundColor) {
		Cell cell = new Cell().add(new Paragraph(content));
		cell.setBackgroundColor(backgroundColor);
		cell.setTextAlignment(TextAlignment.CENTER);
		cell.setBorderBottom(Border.NO_BORDER);
		cell.setVerticalAlignment(VerticalAlignment.MIDDLE);
		cell.setFontSize(10);
		table.addCell(cell);
	}

	@Autowired
	OuterEmployeeMasterRepository outerEmployeeMasterRepository;

	@Override
	public ByteArrayOutputStream generatePdfReportWithTablesForOutEmp(String id) {

		OuterEmployeeMaster e = outerEmployeeMasterRepository.findByOutId(id);
		if (e != null) {
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

			PdfWriter writer = new PdfWriter(outputStream);
			PdfDocument pdfDocument = new PdfDocument(writer);
			Document document = new Document(pdfDocument);

			// Create a title paragraph
			Paragraph title = new Paragraph("Resume");
			title.setTextAlignment(TextAlignment.CENTER);
			// title.setMarginLeft(10f);
			title.setFontSize(12).setBold();
			document.add(title);

			//
			createTableForBasicInfoForOutEmp(document, e);
			// Add some space between the tables (you can adjust this as needed)
			document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			//
			if (e.getWorkHistoryMaster().stream()
					.filter(i -> (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForProfileSummaryForOutEmp(document,
						(e.getWorkHistoryMaster().stream()
								.filter(i -> (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()))
								.collect(Collectors.toList())));
				// Add some space between the tables (you can adjust this as needed)
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			//
			if (e.getWorkHistoryMaster().stream()
					.filter(i -> (i.getInstituteName() != null && !i.getInstituteName().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForRecentEducationalBackgroundForOutEmp(document,
						e.getWorkHistoryMaster().stream()
								.filter(i -> (i.getInstituteName() != null && !i.getInstituteName().isEmpty()))
								.collect(Collectors.toList()));
				// Add some space between the tables (you can adjust this as needed)
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			//
			if (e.getSkillsMaster().stream()
					.filter(i -> (i.getLanguageType() != null && !i.getLanguageType().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForLanguageSkillsForOutEmp(document,
						e.getSkillsMaster().stream()
								.filter(i -> (i.getLanguageType() != null && !i.getLanguageType().isEmpty()))
								.collect(Collectors.toList()));
			}
			// Add some space between the tables (you can adjust this as needed)
			document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			//
			if (e.getSkillsMaster().stream().filter(i -> (i.getTechType() != null && !i.getTechType().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForTechnicalSkillsForOutEmp(document,
						(e.getSkillsMaster().stream()
								.filter(i -> (i.getTechType() != null && !i.getTechType().isEmpty()))
								.collect(Collectors.toList())));
				// Add some space between the tables (you can adjust this as needed)
				document.add(new com.itextpdf.layout.element.Paragraph("\n"));
			}
			//

			if (e.getWorkHistoryMaster().stream()
					.filter(i -> (i.getProjectName() != null && !i.getProjectName().isEmpty()))
					.collect(Collectors.toList()).size() > 0) {
				createTableForWorkExperienceForOutEmp(document,
						e.getWorkHistoryMaster().stream()
								.filter(i -> (i.getProjectName() != null && !i.getProjectName().isEmpty()))
								.collect(Collectors.toList()));
			}
			// Add some space between the tables (you can adjust this as needed)
			document.add(new com.itextpdf.layout.element.Paragraph("\n"));

			document.close();
			return outputStream;
		}
		return null;
	}

	private void createTableForWorkExperienceForOutEmp(Document document, List<WorkHistoryMaster> e) {
		e.sort(Comparator.nullsLast(
				Comparator.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
		Collections.reverse(e);

		Table table = new Table(UnitValue.createPercentArray(new float[] { 15f, 155f }));

		table.setMarginLeft(1f);
		table.setBorderBottom(new SolidBorder(1));
		Font zapfdingbats = new Font();
		Chunk bullet = new Chunk("\u2022", zapfdingbats);
		Paragraph title = new Paragraph(bullet + " " + "Work Experience ( Listed in order from the newest in No.1 )");
		title.setTextAlignment(TextAlignment.LEFT);
		title.setFontSize(10).setBold();
		document.add(title);

//		// Set the background color for header cells
		DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB
//		// Add header cells with the specified background color
		Cell headerCell = new Cell().add(new Paragraph("Sl No."));
		headerCell.setMaxWidth(40);
		headerCell.setBackgroundColor(backgroundColor);
		headerCell.setTextAlignment(TextAlignment.CENTER);
		headerCell.setFontSize(10);
		headerCell.setPadding(3f);
		table.addHeaderCell(headerCell);
//
		Cell headerCell1 = new Cell().add(new Paragraph("Work Description"));
		headerCell1.setMaxWidth(320);
		headerCell1.setBackgroundColor(backgroundColor);
		headerCell1.setTextAlignment(TextAlignment.CENTER);
		headerCell1.setVerticalAlignment(VerticalAlignment.MIDDLE);
//		headerCell1.setBorderBottom(null);
		headerCell1.setFontSize(10);
		table.addHeaderCell(headerCell1);

		Integer count = 1;
		for (WorkHistoryMaster workHistoryMaster : e) {

			Cell cell1 = new Cell();
			cell1.add(new Paragraph(""));
			cell1.setPadding(0f);

			cell1.setBorderBottom(null);

			table.addCell(cell1);

			Cell cellA = new Cell();
			Cell cellB = new Cell();
			Cell cellC = new Cell();
			Cell cellD = new Cell();
			Cell cellE = new Cell();
			Cell cellF = new Cell();

			// Add content to each cell in the row (you can customize this part)
			cellA.add(new Paragraph("Time Period"));
			cellA.setBackgroundColor(backgroundColor);
			cellA.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellA.setTextAlignment(TextAlignment.LEFT);
//			cellA.setBorderTop(null);
			cellA.setBorderLeft(null);
			cellA.setBorderBottom(null);
			cellA.setPadding(3f);
			cellA.setFontSize(10);
			cellA.setMinWidth(88f);

			cellB.add(new Paragraph(
					workHistoryMaster.getProjectTimeFrom() != null ? workHistoryMaster.getProjectTimeFrom().toString()
							: ""));
			cellB.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB.setTextAlignment(TextAlignment.CENTER);
			cellB.setBorderTop(null);
			cellB.setBorderLeft(null);
			cellB.setBorderBottom(null);
			cellB.setFontSize(10);
			cellB.setMinWidth(80f);

			cellC.add(new Paragraph("~"));
			cellC.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellC.setTextAlignment(TextAlignment.CENTER);
			cellC.setBorderTop(null);
			cellC.setBorderLeft(null);
			cellC.setBorderBottom(null);
			cellC.setBorderTop(null);
			cellC.setBorderLeft(null);
			cellC.setBorderBottom(null);
			cellC.setPadding(0f);
			cellC.setFontSize(10);
			cellC.setMinWidth(10f);

			cellD.add(new Paragraph(
					workHistoryMaster.getProjectTimeTo() != null ? workHistoryMaster.getProjectTimeTo().toString()
							: ""));
			cellD.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellD.setTextAlignment(TextAlignment.CENTER);
			cellD.setBorderTop(null);
			cellD.setBorderLeft(null);
			cellD.setBorderBottom(null);
			cellD.setFontSize(10);
			cellD.setFontSize(10);
			cellD.setMinWidth(80f);

			cellE.add(new Paragraph("Industry/Business"));
			cellE.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellE.setTextAlignment(TextAlignment.LEFT);
			cellE.setBackgroundColor(backgroundColor);
			cellE.setPadding(3f);
//			cellE.setBorderTop(null);
			cellE.setBorderLeft(null);
			cellE.setBorderBottom(null);
			cellE.setFontSize(10);
			cellE.setMinWidth(100f);
			cellF.add(
					new Paragraph(workHistoryMaster.getIndustry() != null && !workHistoryMaster.getIndustry().isEmpty()
							? workHistoryMaster.getIndustry()
							: ""));
			cellF.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellF.setTextAlignment(TextAlignment.CENTER);
			cellF.setBorderTop(null);
			cellF.setBorderLeft(null);
			cellF.setBorderRight(null);
			cellF.setBorderBottom(null);
			cellF.setFontSize(10);
			cellF.setMinWidth(50f);
			// Create a new row and add cells to it
			Table dynamicRow = new Table(9);
			dynamicRow.addCell(cellA);
			dynamicRow.addCell(cellB);
			dynamicRow.addCell(cellC);
			dynamicRow.addCell(cellD);
			dynamicRow.addCell(cellE);
			dynamicRow.addCell(cellF);

			// Add the dynamic row to the table
			Cell newCell = new Cell();
			newCell.setPadding(0f);
//			cell1.setBorderBottom(null);
			newCell.add(dynamicRow);
			table.addCell(newCell);

			Cell cell2 = new Cell();
			cell2.add(new Paragraph(""));
			cell2.setBorderTop(null);

			cell2.setBorderBottom(null);

			table.addCell(cell2);

			Cell cellA1 = new Cell();
			Cell cellA2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellA1.add(new Paragraph("Overview"));

			cellA1.setBackgroundColor(backgroundColor);
			cellA1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellA1.setTextAlignment(TextAlignment.LEFT);
			// cellA1.setTextAlignment(TextAlignment.LEFT);
			cellA1.setBorderTop(null);
			cellA1.setBorderLeft(null);
			cellA1.setPadding(3f);
			cellA1.setBorderBottom(null);
			cellA1.setFontSize(10);
			cellA1.setMinWidth(88f);
			cellA2.add(new Paragraph(
					workHistoryMaster.getProjectDetail() != null && !workHistoryMaster.getProjectDetail().isEmpty()
							? workHistoryMaster.getProjectDetail()
							: ""));
			// cellA2.setTextAlignment(TextAlignment.CENTER);
			cellA2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellA2.setBorderTop(null);
			cellA2.setBorderLeft(null);
			cellA2.setBorderBottom(null);
			cellA2.setBorderRight(null);
			cellA2.setPadding(4f);
			cellA2.setFontSize(10);
			cellA2.setMinWidth(50f);

			Table dynamicRow1 = new Table(3);
			dynamicRow1.addCell(cellA1);
			dynamicRow1.addCell(cellA2);
			Cell newCell1 = new Cell();
			newCell1.setPadding(0f);
//			cell1.setBorderBottom(null);
			newCell1.add(dynamicRow1);
			// Add the dynamic row to the table
			table.addCell(newCell1);

			Cell cell3 = new Cell();
			cell3.add(new Paragraph(count.toString()));
			cell3.setBorderTop(null);
			cell3.setTextAlignment(TextAlignment.CENTER);
			cell3.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cell3.setBorderBottom(null);

			table.addCell(cell3);

			Cell cellB1 = new Cell();
			Cell cellB2 = new Cell();
			Cell cellB3 = new Cell();
			Cell cellB4 = new Cell();
			Cell cellB5 = new Cell();
			Cell cellB6 = new Cell();
			Cell cellB7 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellB1.add(new Paragraph("Framework"));
			cellB1.setBackgroundColor(backgroundColor);
			cellB1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB1.setTextAlignment(TextAlignment.LEFT);
			cellB1.setBorderTop(null);
			cellB1.setBorderLeft(null);
			cellB1.setPadding(3f);
			cellB1.setBorderBottom(null);
			cellB1.setFontSize(10);
			cellB1.setMinWidth(88f);
			cellB2.add(new Paragraph("Role"));
			cellB2.setBackgroundColor(backgroundColor);
			cellB2.setBorderTop(null);
			cellB2.setBorderLeft(null);
			cellB2.setBorderBottom(null);
			cellB2.setFontSize(10);
			cellB2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB3.add(new Paragraph(workHistoryMaster.getRole() != null && !workHistoryMaster.getRole().isEmpty()
					? workHistoryMaster.getRole()
					: ""));
			cellB3.setTextAlignment(TextAlignment.CENTER);
			cellB3.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB3.setBorderTop(null);
			cellB3.setBorderLeft(null);
			cellB3.setBorderBottom(null);
			cellB3.setMinWidth(90f);
			cellB3.setFontSize(10);
			cellB4.add(new Paragraph("No. of People"));
			cellB4.setBackgroundColor(backgroundColor);
			cellB4.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB4.setTextAlignment(TextAlignment.CENTER);
			cellB4.setBorderTop(null);
			cellB4.setBorderLeft(null);
			cellB4.setBorderBottom(null);
			cellB4.setPadding(-1f);
			cellB4.setFontSize(10);
			cellB4.setMinWidth(77f);
			cellB5.add(new Paragraph(
					workHistoryMaster.getNumberOfPeople() != null ? workHistoryMaster.getNumberOfPeople().toString()
							: ""));
			cellB5.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB5.setTextAlignment(TextAlignment.CENTER);
			cellB5.setBorderTop(null);
			cellB5.setBorderLeft(null);
			cellB5.setBorderBottom(null);
			cellB5.setPadding(-1f);
			cellB5.setFontSize(10);
			cellB5.setMinWidth(50f);
			cellB6.add(new Paragraph("Work Place"));
			cellB6.setBackgroundColor(backgroundColor);
			cellB6.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB6.setTextAlignment(TextAlignment.CENTER);
			cellB6.setBorderTop(null);
			cellB6.setBorderLeft(null);
			cellB6.setBorderBottom(null);
			cellB6.setPadding(-1f);
			cellB6.setFontSize(10);
			cellB6.setMinWidth(70f);
			cellB7.add(new Paragraph(
					workHistoryMaster.getWorkPlace() != null && !workHistoryMaster.getWorkPlace().isEmpty()
							? workHistoryMaster.getWorkPlace()
							: ""));
			cellB7.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellB7.setTextAlignment(TextAlignment.CENTER);
			cellB7.setBorderTop(null);
			cellB7.setBorderLeft(null);
			cellB7.setBorderRight(null);
			cellB7.setBorderBottom(null);
			cellB7.setPadding(-1f);
			cellB7.setFontSize(10);
			cellB7.setMinWidth(50f);

			Table dynamicRow2 = new Table(7);
			dynamicRow2.addCell(cellB1);
			dynamicRow2.addCell(cellB2);
			dynamicRow2.addCell(cellB3);
			dynamicRow2.addCell(cellB4);
			dynamicRow2.addCell(cellB5);
			dynamicRow2.addCell(cellB6);
			dynamicRow2.addCell(cellB7);
			Cell newCell2 = new Cell();
			newCell2.setPadding(0f);
			newCell2.setBorderBottom(null);
			newCell2.add(dynamicRow2);
			// Add the dynamic row to the table
			table.addCell(newCell2);
			// Create a new row and add cells to it

			Cell cell4 = new Cell();
			cell4.add(new Paragraph(""));
			cell4.setBorderTop(null);

			cell4.setBorderBottom(null);

			table.addCell(cell4);

			Cell cellC1 = new Cell();
			Cell cellC2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellC1.add(new Paragraph("Work In-charge"));
			cellC1.setBackgroundColor(backgroundColor);
			cellC1.setTextAlignment(TextAlignment.LEFT);
			cellC1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellC1.setPadding(3f);
			cellC1.setBorderTop(null);
			cellC1.setBorderLeft(null);
			cellC1.setBorderBottom(null);
			cellC1.setFontSize(10);
			cellC1.setMinWidth(88f);
			if (workHistoryMaster.getSalesManagerId() != null) {
				EmployeeMaster x = employeeRepository.findEmpById(workHistoryMaster.getSalesManagerId().toString());
				if (x != null) {
					String firstName = x.getFirstName() != null ? x.getFirstName() : "";
					String middleName = x.getMiddleName() != null ? x.getMiddleName() : "";
					String lastName = x.getLastName() != null ? x.getLastName() : "";
					cellC2.add(new Paragraph(firstName + " " + middleName + " " + lastName));
				} else {
					cellC2.add(new Paragraph(""));
				}
			} else {
				cellC2.add(new Paragraph(""));
			}

			cellC2.setTextAlignment(TextAlignment.CENTER);
			cellC2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellC2.setBorderTop(null);
			cellC2.setBorderLeft(null);
			cellC2.setBorderRight(null);
			cellC2.setBorderBottom(null);
			cellC2.setPadding(4f);
			cellC2.setFontSize(10);
			cellC2.setMinWidth(50f);

			Table dynamicRow3 = new Table(2);
			dynamicRow3.addCell(cellC1);
			dynamicRow3.addCell(cellC2);
			Cell newCell3 = new Cell();
			newCell3.setPadding(0f);
//			newCell3.setBorderBottom(null);
			newCell3.add(dynamicRow3);
			// Add the dynamic row to the table
			table.addCell(newCell3);

			Cell cell5 = new Cell();

			cell5.add(new Paragraph(""));
			cell5.setBorderTop(null);

			cell5.setPadding(-1f);
			cell5.setPadding(0f);
			cell5.setBorderBottom(null);
			table.addCell(cell5);

			Cell cellD1 = new Cell();
			Cell cellD2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellD1.add(new Paragraph("Work Environment"));
			cellD1.setBackgroundColor(backgroundColor);
			cellD1.setTextAlignment(TextAlignment.LEFT);
			cellD1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellD1.setBorderTop(null);
			cellD1.setBorderLeft(null);
			cellD1.setBorderBottom(null);
			cellD1.setPadding(3f);
			cellD1.setFontSize(10);
			cellD1.setMinWidth(88f);
			cellD2.add(new Paragraph(
					workHistoryMaster.getWorkPlace() != null && !workHistoryMaster.getWorkPlace().isBlank()
							? workHistoryMaster.getWorkPlace()
							: ""));
			cellD2.setTextAlignment(TextAlignment.LEFT);
			cellD2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellD2.setBorderTop(null);
			cellD2.setBorderLeft(null);
			cellD2.setBorderRight(null);
			cellD2.setBorderBottom(null);
			cellD2.setPadding(3f);
			cellD2.setFontSize(10);
			cellD2.setMinWidth(50f);
			System.out.println("Bottom Margin " + document.getBottomMargin());
			Table dynamicRow4 = new Table(2);
			dynamicRow4.addCell(cellD1);
			dynamicRow4.addCell(cellD2);
			Cell newCell4 = new Cell();
			newCell4.setPadding(0f);
			newCell4.setBorderBottom(null);
			newCell4.add(dynamicRow4);
			// Add the dynamic row to the table
			table.addCell(newCell4);

			Cell cell6 = new Cell();

			cell6.add(new Paragraph(""));
			cell6.setPadding(0f);
			cell6.setBorderTop(null);

			cell6.setBorderBottom(null);

			table.addCell(cell6);

			Cell cellE1 = new Cell();
			Cell cellE2 = new Cell();
			// Add content to each cell in the row (you can customize this part)
			cellE1.add(new Paragraph("Details"));
			cellE1.setBackgroundColor(backgroundColor);
			cellE1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellE1.setHorizontalAlignment(HorizontalAlignment.CENTER);
			cellE1.setTextAlignment(TextAlignment.LEFT);
			cellE1.setBorderTop(null);
			cellE1.setBorderLeft(null);
			cellE1.setBorderBottom(null);
			cellE1.setPadding(3f);
			cellE1.setFontSize(10);
			cellE1.setMinWidth(88f);
			cellE2.add(new Paragraph(workHistoryMaster.getTechnicalDescription() != null
					&& !workHistoryMaster.getTechnicalDescription().isEmpty()
							? workHistoryMaster.getTechnicalDescription()
							: ""));
			cellE2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellE2.setHorizontalAlignment(HorizontalAlignment.CENTER);
			cellE2.setTextAlignment(TextAlignment.LEFT);
			cellE2.setBorderTop(null);
			cellE2.setBorderLeft(null);
			cellE2.setBorderRight(null);
			cellE2.setBorderBottom(null);
			cellE2.setPadding(4f);
			cellE2.setBorderTop(null);
			cellE2.setBorderLeft(null);

			// cellE2.setPadding(-1f);
			cellE2.setFontSize(10);
			cellE2.setMinWidth(50f);

			Table dynamicRow5 = new Table(2);
			dynamicRow5.addCell(cellE1);
			dynamicRow5.addCell(cellE2);
			Cell newCell5 = new Cell();
			newCell5.setPadding(0f);
			// newCell5.setBorderBottom(null);
			newCell5.add(dynamicRow5);
			// Add the dynamic row to the table
			table.addCell(newCell5);
			count++;

		}
		document.add(table);

	}

	private void createTableForTechnicalSkillsForOutEmp(Document document, List<SkillsMaster> e) {

		// Table table = new Table(3);
		if (e != null && !e.isEmpty()) {
			// Create the table with three columns
			Table table = new Table(
					UnitValue.createPercentArray(new float[] { 50.33f, 40.33f, 26.33f, 30.33f, 38.33f }));

			table.setMarginLeft(2f);
			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell1 = new Cell().add(new Paragraph("Type"));
			headerCell1.setMaxWidth(97f);
			headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			Cell headerCell2 = new Cell().add(new Paragraph("Skill Name"));
			headerCell2.setMaxWidth(102f);
			headerCell2.setBackgroundColor(backgroundColor);
			headerCell2.setTextAlignment(TextAlignment.CENTER);
			headerCell2.setFontSize(10);
			table.addHeaderCell(headerCell2);

			Cell headerCell3 = new Cell().add(new Paragraph("Level"));
			headerCell2.setMaxWidth(90f);
			headerCell3.setBackgroundColor(backgroundColor);
			headerCell3.setTextAlignment(TextAlignment.CENTER);
			headerCell3.setFontSize(10);
			table.addHeaderCell(headerCell3);

			Cell headerCell4 = new Cell().add(new Paragraph("Experience"));
			headerCell4.setMaxWidth(97f);
			headerCell4.setBackgroundColor(backgroundColor);
			headerCell4.setTextAlignment(TextAlignment.CENTER);
			headerCell4.setFontSize(10);
			table.addHeaderCell(headerCell4);

			Cell headerCell5 = new Cell().add(new Paragraph("Qualifications"));
			headerCell5.setMaxWidth(97f);
			headerCell5.setBackgroundColor(backgroundColor);
			headerCell5.setTextAlignment(TextAlignment.CENTER);
			headerCell5.setFontSize(10);
			table.addHeaderCell(headerCell5);
			e.forEach(i -> {
				if (i.getTechType() != null && !i.getTechType().isEmpty()) {
					Cell c1 = new Cell();
					c1.setFontSize(10f);
					c1.add(new Paragraph(i.getTechType()));
					table.addCell(c1);
					Cell c2 = new Cell();
					c2.setFontSize(10f);
					c2.add(new Paragraph(
							i.getTechSkillName() != null && !i.getTechSkillName().isEmpty() ? i.getTechSkillName()
									: ""));
					table.addCell(c2);
					Cell c3 = new Cell();
					c3.setFontSize(10f);
					c3.setTextAlignment(TextAlignment.CENTER);
					c3.add(new Paragraph(
							i.getTechLevel() != null && !i.getTechLevel().isEmpty() ? i.getTechLevel() : ""));
					table.addCell(c3);
					Cell c4 = new Cell();
					c4.setFontSize(10f);
					c4.add(new Paragraph(
							i.getTechExperienece() != null && !i.getTechExperienece().isEmpty() ? i.getTechExperienece()
									: ""));
					table.addCell(c4);
					Cell c5 = new Cell();
					c5.setFontSize(10f);
					c5.add(new Paragraph(
							i.getTechDegree() != null && !i.getTechDegree().isEmpty() ? i.getTechDegree() : ""));
					table.addCell(c5);
				}
			});
			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Technical Skills");
			title.setTextAlignment(TextAlignment.LEFT);

			title.setMarginLeft(2f);
			title.setFontSize(10).setBold();

			document.add(title);
			document.add(table);
			// Add the "Level" information
			Paragraph levelInfo = new Paragraph("Level: 0-No Work Experience, 1-Beginner, 2-Intermediate, 3-Advanced");
			levelInfo.setTextAlignment(TextAlignment.RIGHT);
			levelInfo.setMarginRight(12f);
			levelInfo.setFontSize(10);
			document.add(levelInfo);
		}

	}

	private void createTableForLanguageSkillsForOutEmp(Document document, List<SkillsMaster> e) {

		// Table table = new Table(3);
		if (e != null && !e.isEmpty()) {
			// Create the table with three columns
			Table table = new Table(
					UnitValue.createPercentArray(new float[] { 44.33f, 38.33f, 38.33f, 36.33f, 42.33f }));

			table.setMarginLeft(2f);
			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell1 = new Cell().add(new Paragraph("Language"));
			headerCell1.setMaxWidth(97f);
			headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			Cell headerCell2 = new Cell().add(new Paragraph("Speaking"));
			headerCell2.setMaxWidth(92f);
			headerCell2.setBackgroundColor(backgroundColor);
			headerCell2.setTextAlignment(TextAlignment.CENTER);
			headerCell2.setFontSize(10);
			table.addHeaderCell(headerCell2);

			Cell headerCell3 = new Cell().add(new Paragraph("Reading"));
			headerCell2.setMaxWidth(97f);
			headerCell3.setBackgroundColor(backgroundColor);
			headerCell3.setTextAlignment(TextAlignment.CENTER);
			headerCell3.setFontSize(10);
			table.addHeaderCell(headerCell3);

			Cell headerCell4 = new Cell().add(new Paragraph("Writing"));
			headerCell4.setMaxWidth(97f);
			headerCell4.setBackgroundColor(backgroundColor);
			headerCell4.setTextAlignment(TextAlignment.CENTER);
			headerCell4.setFontSize(10);
			table.addHeaderCell(headerCell4);

			Cell headerCell5 = new Cell().add(new Paragraph("Qualifications"));
			headerCell5.setMaxWidth(97f);
			headerCell5.setBackgroundColor(backgroundColor);
			headerCell5.setTextAlignment(TextAlignment.CENTER);
			headerCell5.setFontSize(10);
			table.addHeaderCell(headerCell5);
			e.forEach(i -> {
				if (i.getLanguageType() != null && !i.getLanguageType().isEmpty()) {
					Cell c1 = new Cell();
					c1.setFontSize(10);
					c1.add(new Paragraph(i.getLanguageType()));
					table.addCell(c1);

					Cell c2 = new Cell();
					c2.setFontSize(10);
					c2.add(new Paragraph(i.getSpeaking() != null ? i.getSpeaking().toString() : ""));
					table.addCell(c2);

					Cell c3 = new Cell();
					c3.setFontSize(10);
					c3.add(new Paragraph(i.getReading() != null ? i.getReading().toString() : ""));
					table.addCell(c3);

					Cell c4 = new Cell();
					c4.setFontSize(10);
					c4.add(new Paragraph(i.getWriting() != null ? i.getWriting().toString() : ""));
					table.addCell(c4);

					Cell c5 = new Cell();
					c5.setFontSize(10);
					c5.add(new Paragraph(
							i.getDegreeCertification() != null ? i.getDegreeCertification().toString() : ""));
					table.addCell(c5);
				}
			});
			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Language Skills");
			title.setTextAlignment(TextAlignment.LEFT);
			title.setMarginLeft(2f);
			title.setFontSize(10).setBold();
			document.add(title);
			document.add(table);
			// Add the "Level" information
			Paragraph levelInfo = new Paragraph("Level: 0-No Work Experience, 1-Beginner, 2-Intermediate, 3-Advanced");
			levelInfo.setTextAlignment(TextAlignment.RIGHT);
			levelInfo.setMarginRight(12f);
			levelInfo.setFontSize(10);
			document.add(levelInfo);
		}

	}

	private void createTableForRecentEducationalBackgroundForOutEmp(Document document, List<WorkHistoryMaster> e) {

		// Table table = new Table(3);
		if (e != null && !e.isEmpty()) {
			// Create the table with three columns
			Table table = new Table(UnitValue.createPercentArray(new float[] { 35.33f, 33.33f, 28.33f }));

			table.setMarginLeft(2f);
			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell1 = new Cell().add(new Paragraph("Name of Institute"));
			headerCell1.setMaxWidth(191.5f);
			headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			Cell headerCell2 = new Cell().add(new Paragraph("Major"));
			headerCell2.setMaxWidth(156.5f);
			headerCell2.setBackgroundColor(backgroundColor);
			headerCell2.setTextAlignment(TextAlignment.CENTER);
			headerCell2.setFontSize(10);
			table.addHeaderCell(headerCell2);

			Cell headerCell3 = new Cell().add(new Paragraph("Year of Passing"));
			headerCell3.setMaxWidth(86.5f);
			headerCell3.setBackgroundColor(backgroundColor);
			headerCell3.setTextAlignment(TextAlignment.CENTER);
			headerCell3.setFontSize(10);
			table.addHeaderCell(headerCell3);
			e.forEach(i -> {
				if (i.getInstituteName() != null && !i.getInstituteName().isEmpty()) {
					Cell cell1 = new Cell();
					cell1.setFontSize(10);
					cell1.add(new Paragraph(i.getInstituteName()));
					table.addCell(cell1);

					Cell cell2 = new Cell();
					cell2.setFontSize(10);
					cell2.add(new Paragraph(i.getMajor() != null ? i.getMajor() : ""));
					table.addCell(cell2);

					Cell cell3 = new Cell();
					cell3.setFontSize(10);
					cell3.add(new Paragraph(i.getYearOfPassing() != null ? i.getYearOfPassing().toString() : ""));
					table.addCell(cell3);
				}
			});
			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Recent Educational Background");
			title.setTextAlignment(TextAlignment.LEFT);
			title.setMarginLeft(2f);
			title.setFontSize(10).setBold();
			document.add(title);
			document.add(table);
		}

	}

	private void createTableForProfileSummaryForOutEmp(Document document, List<WorkHistoryMaster> e) {

		// Create the table with three columns
		if (e != null && !e.isEmpty()) {
			Table table = new Table(UnitValue.createPercentArray(new float[] { 45.33f }));
			table.setMarginLeft(2f);

			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Recent Educational Background");
			title.setTextAlignment(TextAlignment.LEFT);
			title.setMarginLeft(2f);
			title.setFontSize(10).setBold();
			document.add(title);

			// Set the background color for header cells
			DeviceRgb backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			// Add header cells with the specified background color
			Cell headerCell = new Cell().add(new Paragraph("Profile Summary"));
			headerCell.setMaxWidth(460);
			headerCell.setBackgroundColor(backgroundColor);
			headerCell.setTextAlignment(TextAlignment.CENTER);
			headerCell.setFontSize(10);
			table.addHeaderCell(headerCell);
			// Add header cells with the specified background color
			Cell headerCell1 = new Cell()
					.add(new Paragraph(!CollectionUtils.isEmpty(e) ? e.get(0).getProfileSummery() : ""));
			headerCell1.setMaxWidth(535f);
			headerCell1.setMaxHeight(200f);
			// headerCell1.setBackgroundColor(backgroundColor);
			headerCell1.setTextAlignment(TextAlignment.CENTER);
			headerCell1.setFontSize(10);
			table.addHeaderCell(headerCell1);

			document.add(table);
		}

	}

	private void createTableForBasicInfoForOutEmp(Document document, OuterEmployeeMaster emp) {
		// Table table = new Table(3);
		// Create table with columns
		// FFF0FF
		EmployeeMaster e = emp.getEmployeeMaster();
		if (e != null) {
			Table table = new Table(10);

			// Define the background color
			Color backgroundColor = new DeviceRgb(255, 240, 255); // FFF0FF in RGB

			Font zapfdingbats = new Font();
			Chunk bullet = new Chunk("\u2022", zapfdingbats);
			// Create a title paragraph
			Paragraph title = new Paragraph(bullet + " " + "Basic Information");
			title.setTextAlignment(TextAlignment.LEFT);
			title.setFontSize(10).setBold();
			document.add(title);

//		// Add the title row
//		Cell titleCell = new Cell(1, 10).add(new Paragraph("Basic Information"));
//		// titleCell.setBackgroundColor(backgroundColor);
//		table.addCell(titleCell);

			String firstName = e.getFirstName() != null ? e.getFirstName() : "";
			String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
			String lastName = e.getLastName() != null ? e.getLastName() : "";

			// Add table headers with the specified background color
			addCellWithBackgroundColor(table, "Name(Furigana)", backgroundColor);
			Cell c1 = new Cell();
			c1.setMinWidth(40f);
			c1.setFontSize(10);
			c1.setTextAlignment(TextAlignment.CENTER);
			c1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c1.add(new Paragraph(firstName + " " + middleName + " " + lastName));
			table.addCell(c1);
			addCellWithBackgroundColor(table, "Name", backgroundColor);
			Cell c2 = new Cell();
			c2.setMinWidth(40f);
			c2.setFontSize(10);
			c2.setTextAlignment(TextAlignment.CENTER);
			c2.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c2.add(new Paragraph(firstName + " " + middleName + " " + lastName));
			table.addCell(c2);
			addCellWithBackgroundColor(table, "DOB", backgroundColor);
			Cell c3 = new Cell();
			c3.setMinWidth(40f);
			c3.setFontSize(10);
			c3.setTextAlignment(TextAlignment.CENTER);
			c3.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c3.add(new Paragraph(e.getDob() != null ? e.getDob().toString() : ""));
			table.addCell(c3);
			addCellWithBackgroundColor(table, "Gender", backgroundColor);
			Cell c5 = new Cell();
			c5.setMinWidth(40f);
			c5.setTextAlignment(TextAlignment.CENTER);
			c5.setFontSize(10);
			c5.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c5.add(new Paragraph(e.getGender() != null ? e.getGender() : ""));
			table.addCell(c5);
			addCellWithBackgroundColor(table, "Nearest Station", backgroundColor);
			Cell c6 = new Cell();
			c6.setMinWidth(40f);
			c6.setFontSize(10);
			c6.setTextAlignment(TextAlignment.CENTER);
			c6.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c6.add(new Paragraph(e.getNearestStation() != null ? e.getNearestStation() : ""));
			table.addCell(c6);
			addCellWithBackgroundColor(table, "Age", backgroundColor);
			Cell c7 = new Cell();
			c7.setMinWidth(40f);
			c7.setBorderBottom(null);
			c7.setFontSize(10);
			c7.setTextAlignment(TextAlignment.CENTER);
			c7.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c7.add(new Paragraph(e.getAge() != null ? e.getAge().toString() : ""));
			table.addCell(c7);
			addCellWithBackgroundColor(table, "Experience", backgroundColor);
			Cell c8 = new Cell();
			c8.setBorderBottom(null);
			c8.setMinWidth(40f);
			c8.setFontSize(10);
			c8.setTextAlignment(TextAlignment.CENTER);
			c8.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c8.add(new Paragraph(e.getCurrent_experience() != null ? e.getCurrent_experience() : ""));
			table.addCell(c8);
			addCellWithBackgroundColor(table, "Nationality", backgroundColor);
			Cell c9 = new Cell();
			c9.setBorderBottom(null);
			c9.setMinWidth(40f);
			c9.setTextAlignment(TextAlignment.CENTER);
			c9.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c9.setFontSize(10);
			c9.add(new Paragraph(e.getNationality() != null ? e.getNationality() : ""));
			table.addCell(c9);
			addCellWithBackgroundColor(table, "In Japan", backgroundColor);
			Cell c10 = new Cell();
			c10.setMinWidth(40f);
			c10.setTextAlignment(TextAlignment.CENTER);
			c10.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c10.setBorderBottom(null);
			c10.setFontSize(10);
			c10.add(new Paragraph(e.getInJapan() != null ? e.getInJapan() : ""));
			table.addCell(c10);
			addCellWithBackgroundColor(table, "Available From", backgroundColor);
			Cell c11 = new Cell();
			c11.setMinWidth(40f);
			c11.setTextAlignment(TextAlignment.CENTER);
			c11.setVerticalAlignment(VerticalAlignment.MIDDLE);
			c11.setBorderBottom(null);
			c11.setFontSize(10);
			c11.add(new Paragraph(e.getAvailableFrom() != null ? e.getAvailableFrom().toString() : ""));
			table.addCell(c11);

			Table table1 = new Table(2);
			Cell cellAdd = new Cell();
			cellAdd.add(new Paragraph("Address"));
			cellAdd.setFontSize(10);
			cellAdd.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellAdd.setTextAlignment(TextAlignment.CENTER);
			cellAdd.setMinWidth(72.8f);
			cellAdd.setBackgroundColor(backgroundColor);
			table1.addCell(cellAdd);

			Cell cellAdd1 = new Cell();
			cellAdd1.setMinWidth(440.7f);
			cellAdd1.setFontSize(10);
			cellAdd1.setVerticalAlignment(VerticalAlignment.MIDDLE);
			cellAdd1.add(new Paragraph(e.getAddress() != null ? e.getAddress().toString() : ""));
			table1.addCell(cellAdd1);

			document.add(table);
			document.add(table1);
		}
	}

	public static boolean isNearEndOfPage(Document doc, float threshold) {
		DocumentRenderer renderer = (DocumentRenderer) doc.getRenderer();
		float currentYPosition = renderer.getCurrentArea().getBBox().getBottom();
		float bottomMargin = doc.getBottomMargin();

		return currentYPosition - 1 == bottomMargin;
	}
}
