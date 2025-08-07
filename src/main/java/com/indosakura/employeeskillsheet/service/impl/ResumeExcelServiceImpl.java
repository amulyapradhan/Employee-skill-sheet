package com.indosakura.employeeskillsheet.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.indosakura.employeeskillsheet.repository.OuterEmployeeMasterRepository;
import com.indosakura.employeeskillsheet.repository.WorkHistoryMasterRepository;
import com.indosakura.employeeskillsheet.service.ExcelService;

@Service
public class ResumeExcelServiceImpl implements ExcelService {
	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private WorkHistoryMasterRepository workHistoryMasterRepository;

//	@Autowired
//	private SkillsMasterRepository skillsMasterRepository;

	private final static Logger log = LoggerFactory.getLogger(ResumeExcelServiceImpl.class);

	static volatile Integer flag1 = 0;

	@Override
	public byte[] generateAndAddDataToCells(String empId)
			throws EncryptedDocumentException, IOException, InvalidFormatException {

		EmployeeMaster employeeMaster = employeeRepository.findByemployee_ID(empId);
//		File xlsxFile = new File("/static/assets/excelTemplates/xxxx_Name.xlsx");
//		File xlsxFile = new File("/resources/templates/xxxx_Name.xlsx");
		String firstName = employeeMaster.getFirstName();

		InputStream inputStream = getClass().getResourceAsStream("/static/assets/excelTemplates/xxxx_Name.xlsx");
//		InputStream inputStream = getClass().getResourceAsStream("/static/assets/excelTemplates/JpnResume.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
		XSSFColor color = new XSSFColor(new byte[] { (byte) 255, (byte) 235, (byte) 255 });

		XSSFFont font = workbook.createFont();
		font.setFontHeight(10);
		font.setFontName("Calibri");

		// Create a new CellStyle for borders
		CellStyle borderStyle = workbook.createCellStyle();
		borderStyle.setBorderTop(BorderStyle.THIN);
		borderStyle.setBorderBottom(BorderStyle.THIN);
		borderStyle.setBorderLeft(BorderStyle.THIN);
		borderStyle.setBorderRight(BorderStyle.THIN);
		borderStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		borderStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		borderStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		borderStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());

		CellStyle wrapfirst = workbook.createCellStyle();
		wrapfirst.setWrapText(true);
		wrapfirst.setVerticalAlignment(VerticalAlignment.TOP);
		borderStyle.setBorderLeft(BorderStyle.THIN);

		CellStyle wrap = workbook.createCellStyle();
		wrap.setWrapText(true);
		wrap.setVerticalAlignment(VerticalAlignment.TOP);
//		wrap.setBorderRight(BorderStyle.THIN);
//		wrap.setBorderTop(BorderStyle.THIN);
//		wrap.setBorderBottom(BorderStyle.THIN);
//		wrap.setBorderLeft(BorderStyle.THIN);

		CellStyle NoStyle = workbook.createCellStyle();
		NoStyle.setFillForegroundColor(color);
		NoStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		NoStyle.setBorderRight(BorderStyle.THIN);
		NoStyle.setBorderTop(BorderStyle.THIN);
		NoStyle.setBorderBottom(BorderStyle.THIN);
		NoStyle.setBorderLeft(BorderStyle.THIN);
		NoStyle.setAlignment(HorizontalAlignment.LEFT);
		NoStyle.setVerticalAlignment(VerticalAlignment.TOP);
		NoStyle.setFont(font);

		CellStyle outlineStyleBottomLeft = workbook.createCellStyle();
//		outlineStyleBottomLeft.setBorderBottom(BorderStyle.THIN);
//		outlineStyleBottomLeft.setBorderLeft(BorderStyle.THIN);

		CellStyle outlineStyleBottomRight = workbook.createCellStyle();
//		outlineStyleBottomRight.setBorderBottom(BorderStyle.THIN);
		outlineStyleBottomRight.setBorderRight(BorderStyle.THIN);

		CellStyle outlineStyleTopBottomRight = workbook.createCellStyle();
//		outlineStyleTopBottomRight.setBorderBottom(BorderStyle.THIN);
//		outlineStyleTopBottomRight.setBorderRight(BorderStyle.THIN);
//		outlineStyleTopBottomRight.setBorderTop(BorderStyle.THIN);

		CellStyle outlineStyleTopRight = workbook.createCellStyle();
//		outlineStyleTopRight.setBorderRight(BorderStyle.THIN);
//		outlineStyleTopRight.setBorderTop(BorderStyle.THIN);
		DataFormat dateFormat = workbook.createDataFormat();
		CellStyle 游ゴシックfont = workbook.createCellStyle();
		游ゴシックfont.setFont(font);
		游ゴシックfont.setAlignment(HorizontalAlignment.CENTER);
		游ゴシックfont.setVerticalAlignment(VerticalAlignment.CENTER);
		CellStyle outlineStyleTop = workbook.createCellStyle();
		outlineStyleTop.setBorderTop(BorderStyle.THIN);
		outlineStyleTop.setVerticalAlignment(VerticalAlignment.CENTER);
		CellStyle outlineStyleBottom = workbook.createCellStyle();
		outlineStyleBottom.setVerticalAlignment(VerticalAlignment.CENTER);
		outlineStyleBottom.setBorderBottom(BorderStyle.THIN);
		CellStyle outlineStyleLeft = workbook.createCellStyle();
		outlineStyleLeft.setBorderLeft(BorderStyle.THIN);
		CellStyle outlineStyleRight = workbook.createCellStyle();
		outlineStyleRight.setBorderRight(BorderStyle.THIN);
		outlineStyleRight.setVerticalAlignment(VerticalAlignment.CENTER);

		CellStyle outlineStyle = workbook.createCellStyle();
		outlineStyle.setBorderRight(BorderStyle.THIN);
		outlineStyle.setBorderTop(BorderStyle.THIN);
		outlineStyle.setBorderBottom(BorderStyle.THIN);
		outlineStyle.setBorderLeft(BorderStyle.THIN);
		outlineStyle.setDataFormat(dateFormat.getFormat("yyyy/MM/dd"));

		CellStyle outlineStyleColNum = workbook.createCellStyle();
		outlineStyleColNum.setBorderBottom(BorderStyle.THIN);
		outlineStyleColNum.setBorderLeft(BorderStyle.THIN);

		CellStyle alignItemCenter = workbook.createCellStyle();
		alignItemCenter.setAlignment(HorizontalAlignment.CENTER); // Center alignment
		alignItemCenter.setVerticalAlignment(VerticalAlignment.CENTER);

		CellStyle leftAlign = workbook.createCellStyle();
		leftAlign.setAlignment(HorizontalAlignment.LEFT);

		CellStyle numFont = workbook.createCellStyle();
//		numFont.setBorderLeft(BorderStyle.THIN);
		numFont.setFont(font);
		numFont.setAlignment(HorizontalAlignment.CENTER);
		numFont.setVerticalAlignment(VerticalAlignment.CENTER);
		numFont.setBorderLeft(BorderStyle.THIN);

		// Create a Date format style for "YYYY/MM/DD"
		CellStyle dateStyle = workbook.createCellStyle();
		dateStyle.setDataFormat(dateFormat.getFormat("yyyy/MM/dd"));

		// Create a CellStyle for right alignment
		CellStyle rightAlignedStyle = workbook.createCellStyle();
		rightAlignedStyle.setAlignment(HorizontalAlignment.RIGHT);

		// Define your CellStyle for light yellow background
		CellStyle colourYellow = workbook.createCellStyle();
		colourYellow.setFillForegroundColor(new XSSFColor(new java.awt.Color(255, 255, 204), null)); // Light yellow
		colourYellow.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		// Define your CellStyle for light pink background
		CellStyle colourPink = workbook.createCellStyle();
		colourPink.setFillForegroundColor(new XSSFColor(new java.awt.Color(255, 235, 240), null)); // Light pink
		colourPink.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		CellStyle cellStyleProject = workbook.createCellStyle();
		cellStyleProject.setVerticalAlignment(VerticalAlignment.CENTER);
		cellStyleProject.setFillForegroundColor(new XSSFColor(new java.awt.Color(255, 235, 240), null)); // Light pink
																											// color

		CellStyle wrapTextStyleforOverView = workbook.createCellStyle();
		wrapTextStyleforOverView.setWrapText(true); // Enable text wrapping
//		wrapTextStyle.setAlignment(HorizontalAlignment.CENTER); // Center alignment
		wrapTextStyleforOverView.setVerticalAlignment(VerticalAlignment.CENTER); // Vertical center alignment

		CellStyle wrapTextStyle = workbook.createCellStyle();
		wrapTextStyle.setWrapText(true); // Enable text wrapping
//		wrapTextStyle.setAlignment(HorizontalAlignment.CENTER); // Center alignment
		wrapTextStyle.setVerticalAlignment(VerticalAlignment.CENTER); // Vertical center alignment
		wrapTextStyle.setBorderRight(BorderStyle.THIN);
		wrapTextStyle.setBorderBottom(BorderStyle.THIN);
//		wrapTextStyle.setFillForegroundColor(new XSSFColor(java.awt.Color.WHITE, null)); // Very light pink
//		wrapTextStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		CellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(255, 235, 240), null)); // Light pink color
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER); // Optional: Center the text vertically
		headerStyle.setBorderLeft(BorderStyle.THIN);

		// Define a style for the bottom border
		CellStyle bottomBorderStyle = workbook.createCellStyle();
		bottomBorderStyle.cloneStyleFrom(headerStyle); // Copy the header style
		bottomBorderStyle.setBorderBottom(BorderStyle.THIN); // Add a thin bottom border

		List<Sheet> sheets = new ArrayList<>();
		sheets.add(workbook.getSheetAt(0));
		sheets.add(workbook.getSheetAt(1));
		int sheetNum = 1;
		for (Sheet sheet : sheets) {
			Row row02 = sheet.getRow(2);
			row02.getCell(37).setCellValue(employeeMaster.getDob());

			Row row03 = sheet.getRow(3);
			row03.getCell(3).setCellValue(employeeMaster.getFullNameFurigana());
			if (sheetNum == 1) {
				if(employeeMaster.getGender().equals("male")) {
					row03.getCell(13).setCellValue("男");
				}
				else {
					row03.getCell(13).setCellValue("女");
				}
			}
			else {
				if(employeeMaster.getGender().equals("male")) {
					row03.getCell(13).setCellValue("Male");
				}
				else {
					row03.getCell(13).setCellValue("Female");
				}
			}
			
			String ageFormula = "DATEDIF(AL3, TODAY(), \"Y\")";
//			row03.getCell(17).setCellValue(employeeMaster.getAge() != null ? employeeMaster.getAge() : 0);
			row03.getCell(17).setCellFormula(ageFormula);
			row03.getCell(24)
					.setCellValue(employeeMaster.getNationality() != null ? employeeMaster.getNationality() : "");

			Row row04 = sheet.getRow(4);
			// Fetch the first, middle, and last names
			String firstName1 = employeeMaster.getFirstName();
			String midName1 = employeeMaster.getMiddleName(); // Assuming getMiddleName() is used for the middle name
			String lastName1 = employeeMaster.getLastName(); // Assuming getLastName() is used for the last name

			// Concatenate the names, ensuring that the middle name is added only if it's
			// not empty
			String fullName = firstName1 + (midName1 != null && !midName1.isEmpty() ? " " + midName1 : "")
					+ (lastName1 != null && !lastName1.isEmpty() ? " " + lastName1 : "");

			// Set the concatenated full name in the cell at row04, column 3
			row04.getCell(3).setCellValue(fullName);

//			row04.getCell(7).setCellValue(employeeMaster.getLastName());
//			row04.getCell(17).setCellValue(
//					employeeMaster.getCurrent_experience() != null ? employeeMaster.getCurrent_experience() : "");
			if(sheetNum == 1) {
				row04.getCell(17).setCellFormula("ROUND(AO4/12, 1) & \" 歳\"");
			}else {
				row04.getCell(17).setCellFormula("ROUND(AO4/12, 1) & \" years\"");
			}
			
//			row04.getCell(24).setCellValue(employeeMaster.getInJapan() != null ? employeeMaster.getInJapan() : "");
			if(sheetNum == 1) {
				row04.getCell(24).setCellFormula("ROUND(AO5/12, 1) & \" 歳\"");
			}else {
				row04.getCell(24).setCellFormula("ROUND(AO5/12, 1) & \" years\"");
			}
			
			Row row05 = sheet.getRow(5);
			row05.getCell(3).setCellValue((employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "") + " "
					+ (employeeMaster.getCity() != null ? employeeMaster.getCity() : "") + " "
					+ (employeeMaster.getState() != null ? employeeMaster.getState() : "") + " "
					+ (employeeMaster.getCountry() != null ? employeeMaster.getCountry() : "") + " "
					+ (employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode().toString() : ""));
			row05.getCell(15)
					.setCellValue(employeeMaster.getNearestStation() != null ? employeeMaster.getNearestStation() : "");
			row05.getCell(24)
					.setCellValue(employeeMaster.getAvailableFrom() != null ? employeeMaster.getAvailableFrom() : null);

			int lastRow = sheet.getLastRowNum();
			List<WorkHistoryMaster> workHistoryMasters = employeeMaster.getWorkHistoryMaster();
			int count = 0;
			workHistoryMasters.sort(Comparator.nullsLast(Comparator
					.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
			Collections.reverse(workHistoryMasters);

			if (!CollectionUtils.isEmpty(workHistoryMasters)) {
				int rowNum1 = 9;
				for (int i = 0; i < workHistoryMasters.size(); i++) {
					if (workHistoryMasters.get(i).getInstituteName() != null
							&& !workHistoryMasters.get(i).getInstituteName().isEmpty()) {
						sheet.shiftRows(rowNum1 + 1, lastRow, 1, true, true);
						sheet.createRow(rowNum1);
						count++;
						Row newRow = sheet.getRow(rowNum1);
						for (int l = 1; l < 28; l++) {
							newRow.createCell(l);
							newRow.getCell(l).setCellStyle(outlineStyle);
						}

						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 1, 14));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 15, 24));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 25, 27));

						newRow.getCell(1)
								.setCellValue(workHistoryMasters.get(i).getInstituteName() != null
										? workHistoryMasters.get(i).getInstituteName()
										: "");

						newRow.getCell(15)
								.setCellValue(workHistoryMasters.get(i).getMajor() != null
										? workHistoryMasters.get(i).getMajor()
										: "");

						newRow.getCell(25)
								.setCellValue(workHistoryMasters.get(i).getYearOfPassing() != null
										? workHistoryMasters.get(i).getYearOfPassing()
										: null);
//						 newRow.getCell(25).setCellStyle(dateStyle);
						rowNum1++;
					}
				}
			}
			List<SkillsMaster> skillsMasters = employeeMaster.getSkillsMaster();
			Integer rowNum = 13 + count;
			if (!CollectionUtils.isEmpty(skillsMasters)) {
				for (int i = 0, rowNum1 = 13 + count; i < skillsMasters.size(); i++) {
					if (skillsMasters.get(i).getLanguageType() != null
							&& !skillsMasters.get(i).getLanguageType().isEmpty()) {
						lastRow = sheet.getLastRowNum();
						sheet.shiftRows(rowNum1 + 1, lastRow, 1, true, true);
						sheet.createRow(rowNum1);
						count++;
						Row newRow = sheet.getRow(rowNum1);
						for (int l = 1; l < 28; l++) {
							newRow.createCell(l);
							newRow.getCell(l).setCellStyle(outlineStyle);
						}
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 1, 5));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 6, 10));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 11, 15));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 16, 20));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 21, 27));

						newRow.getCell(1)
								.setCellValue(skillsMasters.get(i).getLanguageType() != null
										? skillsMasters.get(i).getLanguageType()
										: "");
						newRow.getCell(6)
								.setCellValue(skillsMasters.get(i).getSpeaking() != null
										? skillsMasters.get(i).getSpeaking().toString()
										: "");
						newRow.getCell(11)
								.setCellValue(skillsMasters.get(i).getReading() != null
										? skillsMasters.get(i).getReading().toString()
										: "");
						newRow.getCell(16)
								.setCellValue(skillsMasters.get(i).getWriting() != null
										? skillsMasters.get(i).getWriting().toString()
										: "");
						newRow.getCell(21)
								.setCellValue(skillsMasters.get(i).getDegreeCertification() != null
										? skillsMasters.get(i).getDegreeCertification()
										: "");

						rowNum = rowNum1;
						rowNum1++;
					}
				}

			}

			sheet.createRow(rowNum + 1);
			sheet.addMergedRegion(new CellRangeAddress(rowNum + 1, rowNum + 1, 1, 27));
			Row newRow = sheet.getRow(rowNum + 1);
			for (int i = 1; i < 28; i++)
				newRow.createCell(i).setCellStyle(outlineStyle);
			if (sheetNum == 1) {
				newRow.getCell(1).setCellValue("0-N.A、1-初級、2-中級、3-上級");
			} else {
				newRow.getCell(1).setCellValue("0-N.A、1-Beginner、2-Intermediate、3-Advanced");
			}
//			newRow.getCell(1).setCellValue("0-N.A、1-Beginner、2-Intermediate、3-Advanced");

			rowNum = 17 + count;

			if (!CollectionUtils.isEmpty(skillsMasters)) {
				for (int i = 0, rowNum1 = 17 + count; i < skillsMasters.size(); i++) {
					if (skillsMasters.get(i).getTechSkillName() != null
							&& !skillsMasters.get(i).getTechSkillName().isEmpty()) {
						sheet.shiftRows(rowNum1 + 1, lastRow, 1, true, true);
						sheet.createRow(rowNum1);
						count++;
						Row newRow2 = sheet.getRow(rowNum1);
						for (int l = 1; l < 28; l++) {
							newRow2.createCell(l);
							newRow2.getCell(l).setCellStyle(outlineStyle);
						}
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 1, 4));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 5, 14));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 15, 17));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 18, 20));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 21, 27));
						newRow2.getCell(1).setCellValue(
								skillsMasters.get(i).getTechType() != null ? skillsMasters.get(i).getTechType() : "");
						newRow2.getCell(5)
								.setCellValue(skillsMasters.get(i).getTechSkillName() != null
										? skillsMasters.get(i).getTechSkillName()
										: "");
						newRow2.getCell(15).setCellValue(
								skillsMasters.get(i).getTechLevel() != null ? skillsMasters.get(i).getTechLevel() : "");
						newRow2.getCell(18)
								.setCellValue(skillsMasters.get(i).getTechExperienece() != null
										? skillsMasters.get(i).getTechExperienece()
										: "");
						newRow2.getCell(21)
								.setCellValue(skillsMasters.get(i).getTechDegree() != null
										? skillsMasters.get(i).getTechDegree()
										: "");

						rowNum = rowNum1;
						rowNum1++;
					}
				}
			}
			sheet.createRow(rowNum + 1);
			Integer newRow3 = rowNum + 1;
			sheet.addMergedRegion(new CellRangeAddress(rowNum + 1, rowNum + 1, 1, 27));
			Row newRow2 = sheet.getRow(rowNum + 1);
			for (int i = 1; i < 28; i++)
				newRow2.createCell(i).setCellStyle(outlineStyle);
//			newRow2.getCell(1).setCellValue("0-N.A、1-Beginner、2-Intermediate、3-Advanced");
			if (sheetNum == 1) {
				newRow2.getCell(1).setCellValue("0-N.A、1-初級、2-中級、3-上級");
			} else {
				newRow2.getCell(1).setCellValue("0-N.A、1-Beginner、2-Intermediate、3-Advanced");
			}
			count++;
			Integer first = 0;
			Integer last = 0;
			if (workHistoryMasters != null && !workHistoryMasters.isEmpty()) {

				workHistoryMasters.forEach(i -> {
					if (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()) {
						flag1 = 1;
						return;
					}
				});
				if (flag1 == 1) {
					newRow3 = newRow3 + 3; // Shift rows by 3 to make space for the profile summary

					// Get profile summaries from the workHistoryMasters
					List<String> s = workHistoryMasters.stream()
							.filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
							.map(i -> i.getProfileSummery()).collect(Collectors.toList());

					// Add a merged region for the profile summary across columns 1 to 27 (spanning
					// rows newRow3 to newRow3+5)
					sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3 + 5, 1, 27));

					// Check if the list of profile summaries is not empty
					if (!CollectionUtils.isEmpty(s)) {
						// Ensure the row exists before trying to access or modify it
						if (sheet.getRow(newRow3) == null) {
							sheet.createRow(newRow3);
						}

						Cell profileSummaryCell = sheet.getRow(newRow3).getCell(1);
						if (profileSummaryCell == null) {
							profileSummaryCell = sheet.getRow(newRow3).createCell(1); // Create the cell if it doesn't
																						// exist
						}
						profileSummaryCell.setCellValue(s.get(0)); // Set the value in the first cell

						// Create a cell style for wrap text and borders
						CellStyle wrapWithBorders = workbook.createCellStyle();
						wrapWithBorders.setWrapText(true); // Enable text wrapping
						wrapWithBorders.setBorderTop(BorderStyle.THIN); // Apply thin border on top
						wrapWithBorders.setBorderBottom(BorderStyle.THIN); // Apply thin border on bottom
						wrapWithBorders.setBorderLeft(BorderStyle.THIN); // Apply thin border on left
						wrapWithBorders.setBorderRight(BorderStyle.THIN); // Apply thin border on right
						wrapWithBorders.setVerticalAlignment(VerticalAlignment.TOP);

						// Apply the style to the profile summary cell (cell 1 in newRow3)
						profileSummaryCell.setCellStyle(wrapWithBorders);

						// Apply the same style to other cells in the merged region (columns 2 to 27)
						for (int col = 2; col <= 27; col++) {
							if (sheet.getRow(newRow3).getCell(col) == null) {
								sheet.getRow(newRow3).createCell(col); // Create cells if they do not exist
							}
							sheet.getRow(newRow3).getCell(col).setCellStyle(wrapWithBorders); // Set style for the other
																								// cells in the first
																								// row
						}

						// Continue creating additional rows with the same style for cells in columns 1
						// to 27
						for (int i = 1; i <= 5; i++) { // Create 5 rows below with the same style
							newRow3 += 1;

							if (sheet.getRow(newRow3) == null) {
								sheet.createRow(newRow3); // Create row if it doesn't exist
							}

							// Apply wrap text and border style to all cells in the row (columns 1 to 27)
							for (int col = 1; col <= 27; col++) {
								if (sheet.getRow(newRow3).getCell(col) == null) {
									sheet.getRow(newRow3).createCell(col); // Ensure the cell exists
								}
								sheet.getRow(newRow3).getCell(col).setCellStyle(wrapWithBorders); // Apply style to all
																									// cells
							}
						}
					}
				}

			}
			newRow3 += 1;
			sheet.createRow(newRow3).createCell(30).setCellValue(" 経験月数(自動計算）日本での経験月数(自動計算） ");
			if (workHistoryMasters != null && !workHistoryMasters.isEmpty()
					&& !workHistoryMasters.stream()
							.filter(i -> i.getProjectName() != null && !i.getProjectName().isEmpty())
							.collect(Collectors.toList()).isEmpty()) {
				newRow3 += 2;
				if (sheetNum == 1) {
					int startSum = newRow3 + 2;
					sheet.createRow(newRow3).createCell(1).setCellValue("■業務経歴（No.1から新しい順番で記載）");
					sheet.getRow(newRow3).createCell(31).setCellFormula("SUM(AF"+ startSum +":AF" + lastRow + ")");
					sheet.getRow(newRow3).createCell(35).setCellFormula("SUM(AJ"+ startSum +":AJ" + lastRow + ")");
					sheet.getRow(3).getCell(40).setCellFormula("SUM(AF"+ startSum +":AF" + lastRow + ")");
					sheet.getRow(4).getCell(40).setCellFormula("SUM(AJ"+ startSum +":AJ" + lastRow + ")");
					
					newRow3 += 1;
					sheet.createRow(newRow3).createCell(1).setCellValue("No.");
					sheet.getRow(newRow3).getCell(1).setCellStyle(NoStyle);
					for (int i = 2; i < 28; i++)
						sheet.getRow(newRow3).createCell(i).setCellStyle(NoStyle);
					sheet.getRow(newRow3).getCell(2).setCellValue("作業内容");
					sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 2, 27));
					sheet.getRow(newRow3).createCell(27).setCellStyle(NoStyle);

				} else {
					sheet.createRow(newRow3).createCell(1)
							.setCellValue("■Work Experience（Listed in order from the newest in No.1)");
					int startSum = newRow3 + 2;
					sheet.getRow(newRow3).createCell(31).setCellFormula("SUM(AF"+ startSum +":AF" + lastRow + ")");
					sheet.getRow(newRow3).createCell(35).setCellFormula("SUM(AJ"+ startSum +":AJ" + lastRow + ")");
					sheet.getRow(3).getCell(40).setCellFormula("SUM(AF"+ startSum +":AF" + lastRow + ")");
					sheet.getRow(4).getCell(40).setCellFormula("SUM(AJ"+ startSum +":AJ" + lastRow + ")");
					newRow3 += 1;
					sheet.createRow(newRow3).createCell(1).setCellValue("No.");
					sheet.getRow(newRow3).getCell(1).setCellStyle(NoStyle);
					for (int i = 2; i < 28; i++)
						sheet.getRow(newRow3).createCell(i).setCellStyle(NoStyle);
					sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 2, 27));
					sheet.getRow(newRow3).getCell(2).setCellValue("Work Description");
					sheet.getRow(newRow3).createCell(27).setCellStyle(NoStyle);

				}
				first = newRow3;
				Integer m = 1;
				Integer newRow4 = newRow3;
				for (WorkHistoryMaster workHistoryMaster : workHistoryMasters) {

					if (workHistoryMaster.getProjectName() != null
							&& !workHistoryMaster.getProjectName().toString().isEmpty()) {

						List<String> x = new ArrayList<>();
						if (sheetNum == 1) {
							x = Arrays.asList(new String[] { "期間", "概要", "体制", "担当作業", "作業環境", "詳細" });
						} else {

							x = Arrays.asList(new String[] { "Time Period", "Overview", "Framework", "Work In-charge",
									"Work Environment", "Details" });
						}
						// Create rows and apply styles
						for (int i = 1; i <= 6; i++) {
							// Create the row and apply the outline style to all cells
							Row row = sheet.createRow(newRow3 + i);
							for (int j = 0; j <= 27; j++) {
								row.createCell(j);
							}

							// Set the value for the relevant cell and apply styles
							row.createCell(2).setCellValue(x.get(i - 1));
//						    row.getCell(2).setCellStyle(headerStyle); // Apply style with bottom border for "Details"

							if (i == 6) { // Assuming 6 corresponds to "Details"

								for (int j = 2; j <= 5; j++) {
									row.getCell(j).setCellStyle(bottomBorderStyle); // Apply bottom border style to
																					// merged cells
								}
							} else {
								row.getCell(2).setCellStyle(headerStyle); // Apply the regular header style
							}

							// Merge cells from column 2 to 5
							sheet.addMergedRegion(new CellRangeAddress(newRow3 + i, newRow3 + i, 2, 5));

							row.getCell(1).setCellStyle(outlineStyleColNum);
							if (i == 2 || i == 6) { // Assuming "Details" is in the last row
								row.setHeightInPoints(60); // Adjust the height as needed
							}
						}

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(1).setCellValue(m++);
						sheet.getRow(newRow3).getCell(1).setCellStyle(numFont);
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3 + 5, 1, 1));
						if (workHistoryMaster.getProjectTimeFrom() != null) {
							sheet.getRow(newRow3).createCell(6).setCellValue(workHistoryMaster.getProjectTimeFrom());
							sheet.getRow(newRow3).getCell(6).setCellStyle(dateStyle); // Apply date style
						} else {
							sheet.getRow(newRow3).createCell(6).setCellValue("");
						}

						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 8));
						sheet.getRow(newRow3).createCell(9).setCellValue("~");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 10, 12));
						if (workHistoryMaster.getProjectTimeTo() != null) {
							sheet.getRow(newRow3).createCell(10).setCellValue(workHistoryMaster.getProjectTimeTo());
							sheet.getRow(newRow3).getCell(10).setCellStyle(dateStyle); // Apply date style
						} else {
							sheet.getRow(newRow3).createCell(10).setCellValue("");
						}
						sheet.getRow(newRow3).createCell(13).setCellValue("(");
						sheet.getRow(newRow3).getCell(13).setCellStyle(rightAlignedStyle);
						// Merge cells from column 14 to 16 for the specified row (newRow3)
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 14, 16));

						// Define the formula to be applied to the first cell in the merged region
						// (e.g., column 14, row newRow3)
						String formulaJp = "DATEDIF(G" + (newRow3 + 1) + ", K" + (newRow3 + 1)
								+ ", \"Y\") & \" 年 \" & DATEDIF(G" + (newRow3 + 1) + ", K" + (newRow3 + 1)
								+ ", \"YM\") & \" ヶ月\"";
						// Define the formula to be applied to the first cell in the merged region
						// (e.g., column 14, row newRow3)
						String formulaEng = "DATEDIF(G" + (newRow3 + 1) + ", K" + (newRow3 + 1)
								+ ", \"Y\") & \" year \" & DATEDIF(G" + (newRow3 + 1) + ", K" + (newRow3 + 1)
								+ ", \"YM\") & \" months\"";

						// Apply the formula to the first cell in the merged region (column 14, newRow3)
						Cell cell1 = sheet.getRow(newRow3).createCell(14);
						if (sheetNum == 1) {
							cell1.setCellFormula(formulaJp);
						} else {
							cell1.setCellFormula(formulaEng);
						}
//						cell1.setCellFormula(formulaJp);

						// Set the style for the merged cells (columns 14 to 16, row newRow3)
						for (int col = 14; col <= 16; col++) {
							cell1 = sheet.getRow(newRow3).getCell(col);
							if (cell1 == null) {
								cell1 = sheet.getRow(newRow3).createCell(col);
							}
							// Apply the yellow color style to each cell in the merged range
							cell1.setCellStyle(colourYellow);
						}
						sheet.getRow(newRow3).createCell(17).setCellValue(")");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 18, 20));
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(18).setCellValue("業種／業務");
						else
							sheet.getRow(newRow3).createCell(18).setCellValue("Industry/Business");
						sheet.getRow(newRow3).getCell(18).setCellStyle(colourPink);

						sheet.getRow(newRow3).createCell(21)
								.setCellValue(workHistoryMaster.getIndustry() != null
										&& !workHistoryMaster.getIndustry().toString().isEmpty()
												? workHistoryMaster.getIndustry().toString()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 21, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);
						int targetRow = newRow3 + 1;
						int targetToInJpn = targetRow + 2;
						String formulaTotalCal =  "DATEDIF(G" + targetRow + ", K" + targetRow + ", \"M\")";

						Cell cellAutoTotalExp = sheet.getRow(newRow3).createCell(31);
						cellAutoTotalExp.setCellFormula(formulaTotalCal);
						
						String formulaJpCal =  "IF(W" + targetToInJpn + " = \"日本\", DATEDIF(G" + targetRow + ", K" + targetRow + ", \"M\"), 0)";
						
						String formulaEngCal =  "IF(W" + targetToInJpn + " = \"Japan\", DATEDIF(G" + targetRow + ", K" + targetRow + ", \"M\"), 0)";

						Cell cellAutoExp = sheet.getRow(newRow3).createCell(35);
						if(sheetNum == 1) {
							cellAutoExp.setCellFormula(formulaJpCal);
						}else {
							cellAutoExp.setCellFormula(formulaEngCal);
						}
						

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(6)
								.setCellValue(workHistoryMaster.getTechnicalDescription() != null
										&& !workHistoryMaster.getTechnicalDescription().isEmpty()
												? workHistoryMaster.getTechnicalDescription()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));

						for (int j = 6; j <= 27; j++) {
							Cell cell = sheet.getRow(newRow3).getCell(j);
							cell.setCellStyle(wrapTextStyleforOverView);

						}

						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);
						newRow3 += 1;
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(6).setCellValue("役割");

						else
							sheet.getRow(newRow3).createCell(6).setCellValue("Role");
//						sheet.getRow(newRow3).getCell(6).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).getCell(6).setCellStyle(colourPink);
//						sheet.getRow(newRow3).createCell(7).setCellStyle(outlineStyle);

						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 7));
						sheet.getRow(newRow3).createCell(8).setCellValue(
								workHistoryMaster.getRole() != null && !workHistoryMaster.getRole().isEmpty()
										? workHistoryMaster.getRole().toString()
										: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 8, 11));
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(12).setCellValue("人数");
						else
							sheet.getRow(newRow3).createCell(12).setCellValue("No. of People");
//						sheet.getRow(newRow3).getCell(12).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).getCell(12).setCellStyle(colourPink);
//						sheet.getRow(newRow3).createCell(13).setCellStyle(outlineStyle);
//						sheet.getRow(newRow3).createCell(14).setCellStyle(outlineStyle);
//						sheet.getRow(newRow3).createCell(15).setCellStyle(outlineStyle);

						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 12, 15));
						sheet.getRow(newRow3).createCell(16)
								.setCellValue(workHistoryMaster.getNumberOfPeople() != null
										? workHistoryMaster.getNumberOfPeople()
										: 0);
						sheet.getRow(newRow3).getCell(16).setCellStyle(leftAlign);
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 16, 17));
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(18).setCellValue("作業場所");
						else
							sheet.getRow(newRow3).createCell(18).setCellValue("Work Place");
						sheet.getRow(newRow3).getCell(18).setCellStyle(colourPink);

						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 18, 21));
						if(sheetNum == 1) {
							sheet.getRow(newRow3).createCell(22)
							.setCellValue(workHistoryMaster.getWorkPlace() != null
									&& !workHistoryMaster.getWorkPlace().toString().isEmpty()
											? workHistoryMaster.getWorkPlace().toString().equals("Japan") ? "日本": "インド"
											: "");
						}else {
						sheet.getRow(newRow3).createCell(22)
								.setCellValue(workHistoryMaster.getWorkPlace() != null
										&& !workHistoryMaster.getWorkPlace().toString().isEmpty()
												? workHistoryMaster.getWorkPlace().toString()
												: "");
						}
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 22, 27));
						
						// Define the options for the dropdown list
						String[] optionsEng = {"Japan", "India"};  // The values for the dropdown
						String[] optionsJpns = {"日本", "インド"};  // Jpn,India

						if(sheetNum == 1) {
							// Create the DataValidationConstraint for the dropdown list
							DataValidationConstraint constraint = sheet.getDataValidationHelper()
							        .createExplicitListConstraint(optionsJpns);

							// Define the target cell range for the dropdown (merged cells from column 22 to 27)
							CellRangeAddressList addressList = new CellRangeAddressList(newRow3, newRow3, 22, 27);

							// Create the DataValidation object with the constraint and the range
							DataValidation validation = sheet.getDataValidationHelper()
							        .createValidation(constraint, addressList);

							// Apply the validation (dropdown) to the sheet
							sheet.addValidationData(validation);
						}else {
							// Create the DataValidationConstraint for the dropdown list
							DataValidationConstraint constraint = sheet.getDataValidationHelper()
							        .createExplicitListConstraint(optionsEng);

							// Define the target cell range for the dropdown (merged cells from column 22 to 27)
							CellRangeAddressList addressList = new CellRangeAddressList(newRow3, newRow3, 22, 27);

							// Create the DataValidation object with the constraint and the range
							DataValidation validation = sheet.getDataValidationHelper()
							        .createValidation(constraint, addressList);

							// Apply the validation (dropdown) to the sheet
							sheet.addValidationData(validation);
						}
					
						
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(6)
								.setCellValue(workHistoryMaster.getSalesManagerId() != null && employeeRepository
										.findById(workHistoryMaster.getSalesManagerId().longValue()) != null
												? employeeRepository
														.findById(workHistoryMaster.getSalesManagerId().longValue())
														.getFirstName()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(6)
								.setCellValue(workHistoryMaster.getWorkPlace() != null
										&& !workHistoryMaster.getWorkPlace().toString().isEmpty()
												? workHistoryMaster.getWorkPlace().toString()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);

						newRow3 += 1;
						for (int i = 6; i <= 26; i++)
							sheet.getRow(newRow3).createCell(i).setCellStyle(outlineStyleBottom);
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleBottomRight);
						last = newRow3;
						sheet.getRow(newRow3).getCell(6)
								.setCellValue(workHistoryMaster.getProjectDetail() != null
										&& !workHistoryMaster.getProjectDetail().isEmpty()
												? workHistoryMaster.getProjectDetail()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));
						// Apply the wrap text style to the merged region
						for (int j = 6; j <= 27; j++) {
							Cell cell = sheet.getRow(newRow3).getCell(j);
							cell.setCellStyle(wrapTextStyle);

						}

					}
				}
			}
			
//			sheet.getRow(first).createCell(27).setCellStyle(outlineStyleTopRight);
//			sheet.getRow(last).createCell(27).setCellStyle(outlineStyleBottomRight);

			sheetNum++;
		}
		inputStream.close();

		ByteArrayOutputStream os = new ByteArrayOutputStream();
		workbook.write(os);
		workbook.close();
		byte[] b = os.toByteArray();
		os.close();
		return b;

	}

	@Autowired
	OuterEmployeeMasterRepository outerEmployeeMasterRepository;

	@Override
	public byte[] generateAndAddDataToCellsForOutemp(String outemployeeId) throws IOException {

		OuterEmployeeMaster employeeMaster = outerEmployeeMasterRepository.findByOutId(outemployeeId);
//		File xlsxFile = new File("/static/assets/excelTemplates/xxxx_Name.xlsx");
//		File xlsxFile = new File("/resources/templates/xxxx_Name.xlsx");
		InputStream inputStream = getClass().getResourceAsStream("/static/assets/excelTemplates/xxxx_Name.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
		XSSFColor color = new XSSFColor(new byte[] { (byte) 255, (byte) 235, (byte) 255 });

		XSSFFont font = workbook.createFont();
		font.setFontHeight(10);
		font.setFontName("Calibri");

		CellStyle wrap = workbook.createCellStyle();
		wrap.setWrapText(true);
		wrap.setVerticalAlignment(VerticalAlignment.TOP);
		wrap.setBorderRight(BorderStyle.THIN);
		wrap.setBorderTop(BorderStyle.THIN);
		wrap.setBorderBottom(BorderStyle.THIN);
		wrap.setBorderLeft(BorderStyle.THIN);

		CellStyle NoStyle = workbook.createCellStyle();
		NoStyle.setFillForegroundColor(color);
		NoStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		NoStyle.setBorderRight(BorderStyle.THIN);
		NoStyle.setBorderTop(BorderStyle.THIN);
		NoStyle.setBorderBottom(BorderStyle.THIN);
		NoStyle.setBorderLeft(BorderStyle.THIN);
		NoStyle.setAlignment(HorizontalAlignment.LEFT);
		NoStyle.setVerticalAlignment(VerticalAlignment.TOP);
		NoStyle.setFont(font);

		CellStyle outlineStyleBottomLeft = workbook.createCellStyle();
		outlineStyleBottomLeft.setBorderBottom(BorderStyle.THIN);
		outlineStyleBottomLeft.setBorderLeft(BorderStyle.THIN);

		CellStyle outlineStyleBottomRight = workbook.createCellStyle();
		outlineStyleBottomRight.setBorderBottom(BorderStyle.THIN);
		outlineStyleBottomRight.setBorderRight(BorderStyle.THIN);

		CellStyle outlineStyleTopBottomRight = workbook.createCellStyle();
		outlineStyleTopBottomRight.setBorderBottom(BorderStyle.THIN);
		outlineStyleTopBottomRight.setBorderRight(BorderStyle.THIN);
		outlineStyleTopBottomRight.setBorderTop(BorderStyle.THIN);

		CellStyle outlineStyleTopRight = workbook.createCellStyle();
		outlineStyleTopRight.setBorderRight(BorderStyle.THIN);
		outlineStyleTopRight.setBorderTop(BorderStyle.THIN);

		CellStyle 游ゴシックfont = workbook.createCellStyle();
		游ゴシックfont.setFont(font);
		游ゴシックfont.setAlignment(HorizontalAlignment.CENTER);
		游ゴシックfont.setVerticalAlignment(VerticalAlignment.CENTER);
		CellStyle outlineStyleTop = workbook.createCellStyle();
		outlineStyleTop.setBorderTop(BorderStyle.THIN);
		outlineStyleTop.setVerticalAlignment(VerticalAlignment.CENTER);

		CellStyle outlineStyleBottom = workbook.createCellStyle();
		outlineStyleBottom.setVerticalAlignment(VerticalAlignment.CENTER);
		outlineStyleBottom.setBorderBottom(BorderStyle.THIN);
		CellStyle outlineStyleLeft = workbook.createCellStyle();
		outlineStyleLeft.setBorderLeft(BorderStyle.THIN);
		CellStyle outlineStyleRight = workbook.createCellStyle();
		outlineStyleRight.setBorderRight(BorderStyle.THIN);
		outlineStyleRight.setVerticalAlignment(VerticalAlignment.CENTER);
		CellStyle outlineStyle = workbook.createCellStyle();
		outlineStyle.setBorderRight(BorderStyle.THIN);
		outlineStyle.setAlignment(HorizontalAlignment.LEFT);
		outlineStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		outlineStyle.setBorderTop(BorderStyle.THIN);
		outlineStyle.setBorderBottom(BorderStyle.THIN);
		outlineStyle.setBorderLeft(BorderStyle.THIN);

		CellStyle leftAlign = workbook.createCellStyle();
		leftAlign.setAlignment(HorizontalAlignment.LEFT);

		CellStyle numFont = workbook.createCellStyle();
		numFont.setBorderLeft(BorderStyle.THIN);
		numFont.setFont(font);
		numFont.setAlignment(HorizontalAlignment.CENTER);
		numFont.setVerticalAlignment(VerticalAlignment.CENTER);

		List<Sheet> sheets = new ArrayList<>();
		sheets.add(workbook.getSheetAt(0));
		sheets.add(workbook.getSheetAt(1));
		int sheetNum = 1;
		for (Sheet sheet : sheets) {
			Row row02 = sheet.getRow(2);
			row02.getCell(37).setCellValue(employeeMaster.getEmployeeMaster().getDob());

			Row row03 = sheet.getRow(3);
			row03.getCell(3).setCellValue(employeeMaster.getEmployeeMaster().getEmp_id());
			row03.getCell(13).setCellValue(employeeMaster.getEmployeeMaster().getGender());
			row03.getCell(17)
					.setCellValue(employeeMaster.getEmployeeMaster().getAge() != null
							? employeeMaster.getEmployeeMaster().getAge()
							: 0);
			row03.getCell(24)
					.setCellValue(employeeMaster.getEmployeeMaster().getNationality() != null
							? employeeMaster.getEmployeeMaster().getNationality()
							: "");

			Row row04 = sheet.getRow(4);
			row04.getCell(3).setCellValue(employeeMaster.getEmployeeMaster().getFirstName());
			row04.getCell(7).setCellValue(employeeMaster.getEmployeeMaster().getLastName());
			row04.getCell(17)
					.setCellValue(employeeMaster.getEmployeeMaster().getCurrent_experience() != null
							? employeeMaster.getEmployeeMaster().getCurrent_experience()
							: "");
			row04.getCell(24)
					.setCellValue(employeeMaster.getEmployeeMaster().getInJapan() != null
							? employeeMaster.getEmployeeMaster().getInJapan()
							: "");

			Row row05 = sheet.getRow(5);
			row05.getCell(3)
					.setCellValue(employeeMaster.getEmployeeMaster().getAddress() != null
							? employeeMaster.getEmployeeMaster().getAddress()
							: "");
			row05.getCell(15)
					.setCellValue(employeeMaster.getEmployeeMaster().getNearestStation() != null
							? employeeMaster.getEmployeeMaster().getNearestStation()
							: "");
			row05.getCell(24)
					.setCellValue(employeeMaster.getEmployeeMaster().getAvailableFrom() != null
							? employeeMaster.getEmployeeMaster().getAvailableFrom()
							: null);

			int lastRow = sheet.getLastRowNum();
			List<WorkHistoryMaster> workHistoryMasters = employeeMaster.getWorkHistoryMaster();
			int count = 0;
			workHistoryMasters.sort(Comparator.nullsLast(Comparator
					.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
			Collections.reverse(workHistoryMasters);

			if (!CollectionUtils.isEmpty(workHistoryMasters)) {
				int rowNum1 = 9;
				for (int i = 0; i < workHistoryMasters.size(); i++) {
					if (workHistoryMasters.get(i).getInstituteName() != null
							&& !workHistoryMasters.get(i).getInstituteName().isEmpty()) {
						sheet.shiftRows(rowNum1 + 1, lastRow, 1, true, true);
						sheet.createRow(rowNum1);
						count++;
						Row newRow = sheet.getRow(rowNum1);
						for (int l = 1; l < 28; l++) {
							newRow.createCell(l);
							newRow.getCell(l).setCellStyle(outlineStyle);
						}

						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 1, 14));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 15, 24));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 25, 27));

						newRow.getCell(1)
								.setCellValue(workHistoryMasters.get(i).getInstituteName() != null
										? workHistoryMasters.get(i).getInstituteName()
										: "");

						newRow.getCell(15)
								.setCellValue(workHistoryMasters.get(i).getMajor() != null
										? workHistoryMasters.get(i).getMajor()
										: "");

						newRow.getCell(25)
								.setCellValue(workHistoryMasters.get(i).getYearOfPassing() != null
										? workHistoryMasters.get(i).getYearOfPassing()
										: null);
						rowNum1++;
					}
				}
			}
			List<SkillsMaster> skillsMasters = employeeMaster.getSkillsMaster();
			Integer rowNum = 13 + count;
			if (!CollectionUtils.isEmpty(skillsMasters)) {
				for (int i = 0, rowNum1 = 13 + count; i < skillsMasters.size(); i++) {
					if (skillsMasters.get(i).getLanguageType() != null
							&& !skillsMasters.get(i).getLanguageType().isEmpty()) {
						lastRow = sheet.getLastRowNum();
						sheet.shiftRows(rowNum1 + 1, lastRow, 1, true, true);
						sheet.createRow(rowNum1);
						count++;
						Row newRow = sheet.getRow(rowNum1);
						for (int l = 1; l < 28; l++) {
							newRow.createCell(l);
							newRow.getCell(l).setCellStyle(outlineStyle);
						}
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 1, 5));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 6, 10));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 11, 15));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 16, 20));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 21, 27));

						newRow.getCell(1)
								.setCellValue(skillsMasters.get(i).getLanguageType() != null
										? skillsMasters.get(i).getLanguageType()
										: "");
						newRow.getCell(6)
								.setCellValue(skillsMasters.get(i).getSpeaking() != null
										? skillsMasters.get(i).getSpeaking().toString()
										: "");
						newRow.getCell(11)
								.setCellValue(skillsMasters.get(i).getReading() != null
										? skillsMasters.get(i).getReading().toString()
										: "");
						newRow.getCell(16)
								.setCellValue(skillsMasters.get(i).getWriting() != null
										? skillsMasters.get(i).getWriting().toString()
										: "");
						newRow.getCell(21)
								.setCellValue(skillsMasters.get(i).getDegreeCertification() != null
										? skillsMasters.get(i).getDegreeCertification()
										: "");

						rowNum = rowNum1;
						rowNum1++;
					}
				}

			}

			sheet.createRow(rowNum + 1);
			sheet.addMergedRegion(new CellRangeAddress(rowNum + 1, rowNum + 1, 1, 27));
			Row newRow = sheet.getRow(rowNum + 1);
			for (int i = 1; i < 28; i++)
				newRow.createCell(i).setCellStyle(outlineStyle);
			newRow.getCell(1).setCellValue("0-N.A、1-Beginner、2-Intermediate、3-Advanced");

			rowNum = 17 + count;

			if (!CollectionUtils.isEmpty(skillsMasters)) {
				for (int i = 0, rowNum1 = 17 + count; i < skillsMasters.size(); i++) {
					if (skillsMasters.get(i).getTechSkillName() != null
							&& !skillsMasters.get(i).getTechSkillName().isEmpty()) {
						sheet.shiftRows(rowNum1 + 1, lastRow, 1, true, true);
						sheet.createRow(rowNum1);
						count++;
						Row newRow2 = sheet.getRow(rowNum1);
						for (int l = 1; l < 28; l++) {
							newRow2.createCell(l);
							newRow2.getCell(l).setCellStyle(outlineStyle);
						}
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 1, 4));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 5, 14));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 15, 17));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 18, 20));
						sheet.addMergedRegion(new CellRangeAddress(rowNum1, rowNum1, 21, 27));
						newRow2.getCell(1).setCellValue(
								skillsMasters.get(i).getTechType() != null ? skillsMasters.get(i).getTechType() : "");
						newRow2.getCell(5)
								.setCellValue(skillsMasters.get(i).getTechSkillName() != null
										? skillsMasters.get(i).getTechSkillName()
										: "");
						newRow2.getCell(15).setCellValue(
								skillsMasters.get(i).getTechLevel() != null ? skillsMasters.get(i).getTechLevel() : "");
						newRow2.getCell(18)
								.setCellValue(skillsMasters.get(i).getTechExperienece() != null
										? skillsMasters.get(i).getTechExperienece()
										: "");
						newRow2.getCell(21)
								.setCellValue(skillsMasters.get(i).getDegreeCertification() != null
										? skillsMasters.get(i).getDegreeCertification()
										: "");

						rowNum = rowNum1;
						rowNum1++;
					}
				}
			}
			sheet.createRow(rowNum + 1);
			Integer newRow3 = rowNum + 1;
			sheet.addMergedRegion(new CellRangeAddress(rowNum + 1, rowNum + 1, 1, 27));
			Row newRow2 = sheet.getRow(rowNum + 1);
			for (int i = 1; i < 28; i++)
				newRow2.createCell(i).setCellStyle(outlineStyle);
			newRow2.getCell(1).setCellValue("0-N.A、1-Beginner、2-Intermediate、3-Advanced");
			count++;
			Integer first = 0;
			Integer last = 0;
			if (workHistoryMasters != null && !workHistoryMasters.isEmpty()) {

				workHistoryMasters.forEach(i -> {
					if (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()) {
						flag1 = 1;
						return;
					}
				});
				if (flag1 == 1) {
					newRow3 = newRow3 + 3;
					sheet.shiftRows(newRow3 + 1, lastRow, 5, true, true);

					List<String> s = workHistoryMasters.stream()
							.filter(i -> i.getProfileSummery() != null && !i.getProfileSummery().isEmpty())
							.map(i -> i.getProfileSummery()).collect(Collectors.toList());

					sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3 + 5, 1, 27));
					if (!CollectionUtils.isEmpty(s)) {
						sheet.getRow(newRow3).getCell(1).setCellValue(!CollectionUtils.isEmpty(s) ? s.get(0) : "");
						sheet.getRow(newRow3).getCell(1).setCellStyle(wrap);
						sheet.getRow(newRow3).getCell(27).setCellStyle(wrap);
						newRow3 += 1;
						sheet.createRow(newRow3).createCell(1).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(27).setCellStyle(wrap);
						newRow3 += 1;
						sheet.createRow(newRow3).createCell(1).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(27).setCellStyle(wrap);
						newRow3 += 1;
						sheet.createRow(newRow3).createCell(1).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(27).setCellStyle(wrap);
						newRow3 += 1;
						sheet.createRow(newRow3).createCell(1).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(27).setCellStyle(wrap);
						newRow3 += 1;
						sheet.createRow(newRow3).createCell(1).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(27).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(2).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(3).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(4).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(5).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(6).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(7).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(8).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(9).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(10).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(11).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(12).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(13).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(14).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(15).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(16).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(17).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(18).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(19).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(20).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(21).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(22).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(23).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(24).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(25).setCellStyle(wrap);
						sheet.getRow(newRow3).createCell(26).setCellStyle(wrap);

						newRow3 += 2;
					}
				}
			}
			newRow3 += 1;
			if (workHistoryMasters != null && !workHistoryMasters.isEmpty()
					&& !workHistoryMasters.stream()
							.filter(i -> i.getProjectName() != null && !i.getProjectName().isEmpty())
							.collect(Collectors.toList()).isEmpty()) {
				newRow3 += 2;
				if (sheetNum == 1) {
					sheet.createRow(newRow3).createCell(1).setCellValue("■業務経歴（No.1から新しい順番で記載）");
					newRow3 += 1;
					sheet.createRow(newRow3).createCell(1).setCellValue("No.");
					sheet.getRow(newRow3).getCell(1).setCellStyle(NoStyle);
					for (int i = 2; i < 28; i++)
						sheet.getRow(newRow3).createCell(i).setCellStyle(NoStyle);
					sheet.getRow(newRow3).getCell(2).setCellValue("作業内容");
					sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 2, 27));
					sheet.getRow(newRow3).createCell(27).setCellStyle(NoStyle);

				} else {
					sheet.createRow(newRow3).createCell(1)
							.setCellValue("■Work Experience（Listed in order from the newest in No.1)");
					newRow3 += 1;
					sheet.createRow(newRow3).createCell(1).setCellValue("No.");
					sheet.getRow(newRow3).getCell(1).setCellStyle(NoStyle);
					for (int i = 2; i < 28; i++)
						sheet.getRow(newRow3).createCell(i).setCellStyle(NoStyle);
					sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 2, 27));
					sheet.getRow(newRow3).getCell(2).setCellValue("Work Description");
					sheet.getRow(newRow3).createCell(27).setCellStyle(NoStyle);

				}
				first = newRow3;
				Integer m = 1;
				Integer newRow4 = newRow3;
				for (WorkHistoryMaster workHistoryMaster : workHistoryMasters) {

					if (workHistoryMaster.getProjectName() != null
							&& !workHistoryMaster.getProjectName().toString().isEmpty()) {

						List<String> x = new ArrayList<>();
						if (sheetNum == 1) {
							x = Arrays.asList(new String[] { "期間", "概要", "体制", "担当作業", "作業環境", "詳細" });
						} else {

							x = Arrays.asList(new String[] { "Time Period", "Overview", "Framework", "Work In-charge",
									"Work Environment", "Details" });
						}
						for (int i = 1; i <= 6; i++) {
							for (int j = 0; j <= 27; j++) {
								sheet.createRow(newRow3 + i).createCell(j).setCellStyle(outlineStyle);
							}
						}
						for (int i = 1; i <= 6; i++) {
							sheet.createRow(newRow3 + i).createCell(2).setCellValue(x.get(i - 1));
							for (int j = 1; j < 7; j++)
								if (j != 2)
									sheet.getRow(newRow3 + i).createCell(j).setCellStyle(outlineStyle);
							sheet.getRow(newRow3 + i).getCell(2).setCellStyle(outlineStyle);
							sheet.addMergedRegion(new CellRangeAddress(newRow3 + i, newRow3 + i, 2, 5));
						}

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(1).setCellValue(m++);
						sheet.getRow(newRow3).getCell(1).setCellStyle(numFont);
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3 + 5, 1, 1));
//			sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 2, 6));
						sheet.getRow(newRow3).createCell(6)
								.setCellValue(workHistoryMaster.getProjectTimeFrom() != null
										&& !workHistoryMaster.getProjectTimeFrom().toString().isEmpty()
												? workHistoryMaster.getProjectTimeFrom().toString()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 8));
						sheet.getRow(newRow3).createCell(9).setCellValue("~");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 10, 12));
						sheet.getRow(newRow3).createCell(10)
								.setCellValue(workHistoryMaster.getProjectTimeTo() != null
										&& !workHistoryMaster.getProjectTimeTo().toString().isEmpty()
												? workHistoryMaster.getProjectTimeTo().toString()
												: "");
						sheet.getRow(newRow3).createCell(13).setCellValue("(");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 14, 16));
						sheet.getRow(newRow3).createCell(17).setCellValue(")");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 18, 20));
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(18).setCellValue("業種／業務");
						else
							sheet.getRow(newRow3).createCell(18).setCellValue("Industry/Business");
						sheet.getRow(newRow3).getCell(18).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(19).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(20).setCellStyle(outlineStyle);

						sheet.getRow(newRow3).createCell(21)
								.setCellValue(workHistoryMaster.getIndustry() != null
										&& !workHistoryMaster.getIndustry().toString().isEmpty()
												? workHistoryMaster.getIndustry().toString()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 21, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(6)
								.setCellValue(workHistoryMaster.getProjectDetail() != null
										&& !workHistoryMaster.getProjectDetail().isEmpty()
												? workHistoryMaster.getProjectDetail()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);
						newRow3 += 1;
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(6).setCellValue("役割");

						else
							sheet.getRow(newRow3).createCell(6).setCellValue("Role");
						sheet.getRow(newRow3).getCell(6).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(7).setCellStyle(outlineStyle);

						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 7));
						sheet.getRow(newRow3).createCell(8).setCellValue(
								workHistoryMaster.getRole() != null && !workHistoryMaster.getRole().isEmpty()
										? workHistoryMaster.getRole().toString()
										: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 8, 11));
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(12).setCellValue("人数");
						else
							sheet.getRow(newRow3).createCell(12).setCellValue("No. of People");
						sheet.getRow(newRow3).getCell(12).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(13).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(14).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(15).setCellStyle(outlineStyle);

						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 12, 15));
						sheet.getRow(newRow3).createCell(16)
								.setCellValue(workHistoryMaster.getNumberOfPeople() != null
										? workHistoryMaster.getNumberOfPeople()
										: 0);
						sheet.getRow(newRow3).getCell(16).setCellStyle(leftAlign);
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 16, 17));
						if (sheetNum == 1)
							sheet.getRow(newRow3).createCell(18).setCellValue("作業場所");
						else
							sheet.getRow(newRow3).createCell(18).setCellValue("Work Place");
						sheet.getRow(newRow3).getCell(18).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(19).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(20).setCellStyle(outlineStyle);
						sheet.getRow(newRow3).createCell(21).setCellStyle(outlineStyle);

						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 18, 21));
						sheet.getRow(newRow3).createCell(22)
								.setCellValue(workHistoryMaster.getWorkPlace() != null
										&& !workHistoryMaster.getWorkPlace().toString().isEmpty()
												? workHistoryMaster.getWorkPlace().toString()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 22, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(6)
								.setCellValue(workHistoryMaster.getSalesManagerId() != null && employeeRepository
										.findById(workHistoryMaster.getSalesManagerId().longValue()) != null
												? employeeRepository
														.findById(workHistoryMaster.getSalesManagerId().longValue())
														.getFirstName()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);

						newRow3 += 1;
						sheet.getRow(newRow3).createCell(6)
								.setCellValue(workHistoryMaster.getWorkPlace() != null
										&& !workHistoryMaster.getWorkPlace().toString().isEmpty()
												? workHistoryMaster.getWorkPlace().toString()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleRight);

						newRow3 += 1;
						for (int i = 6; i <= 26; i++)
							sheet.getRow(newRow3).createCell(i).setCellStyle(outlineStyleBottom);
						sheet.getRow(newRow3).createCell(27).setCellStyle(outlineStyleBottomRight);
						last = newRow3;
						sheet.getRow(newRow3).getCell(6)
								.setCellValue(workHistoryMaster.getProjectDetail() != null
										&& !workHistoryMaster.getProjectDetail().isEmpty()
												? workHistoryMaster.getProjectDetail()
												: "");
						sheet.addMergedRegion(new CellRangeAddress(newRow3, newRow3, 6, 27));

					}
				}
			}
//			sheet.getRow(first).createCell(27).setCellStyle(outlineStyleTopRight);
//			sheet.getRow(last).createCell(27).setCellStyle(outlineStyleBottomRight);

			sheetNum++;
		}
		inputStream.close();

		ByteArrayOutputStream os = new ByteArrayOutputStream();
		workbook.write(os);
		workbook.close();
		byte[] b = os.toByteArray();
		os.close();
		return b;

	}
}
