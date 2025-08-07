package com.indosakura.employeeskillsheet.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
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
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.indosakura.employeeskillsheet.repository.OuterEmployeeMasterRepository;
import com.indosakura.employeeskillsheet.service.SearchExcelExportService;

@Service
public class SearchExportImpl implements SearchExcelExportService {

	private final EmployeeRepository employeeRepository;
	private final Logger log = LoggerFactory.getLogger(ResumeExcelServiceImpl.class);

	public SearchExportImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public byte[] generateAllExcelData() throws Exception {
		List<EmployeeMaster> allEmployees = employeeRepository.searchInnerEmp();

		InputStream fs = getClass().getResourceAsStream("/static/assets/excelTemplates/Employee List.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFFont font = workbook.createFont();
		font.setFontHeight(10);
		font.setFontName("Calibri");
		Sheet sheet = workbook.getSheet("All");

		XSSFCellStyle headerStyle = workbook.createCellStyle();
		XSSFColor lightGreen = new XSSFColor(new byte[] { (byte) 229, (byte) 251, (byte) 229 }, null); // Light green
																										// color
		headerStyle.setFillForegroundColor(lightGreen);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		headerStyle.setAlignment(HorizontalAlignment.CENTER);

		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		headerStyle.setWrapText(true);

		// Set border for the header cells
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		XSSFColor greyColor = new XSSFColor(new byte[] { (byte) 192, (byte) 192, (byte) 192 }, null); // Grey color for
																										// the border
		headerStyle.setLeftBorderColor(greyColor);
		headerStyle.setRightBorderColor(greyColor);
		headerStyle.setTopBorderColor(greyColor);
		headerStyle.setBottomBorderColor(greyColor);

		// Create a cell style for data cells
		XSSFCellStyle dataStyle = workbook.createCellStyle();
		dataStyle.setFillForegroundColor(lightGreen); // Set the background color for data cells
		dataStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		int serialNumber = 1; // Initialize the serial number

		for (int i = 0; i < allEmployees.size(); i++) {
			EmployeeMaster employeeMaster = allEmployees.get(i);
			if (employeeMaster.getEmp_id() != null && !employeeMaster.getEmp_id().isEmpty()) {
				Row dataRow = sheet.createRow(i + 1);

				// Set the serial number
				dataRow.createCell(0).setCellValue(serialNumber);
				serialNumber++; // Increment the serial number

				dataRow.createCell(1).setCellValue(employeeMaster.getEmp_id());
				String middleName = employeeMaster.getMiddleName() != null ? " "+employeeMaster.getMiddleName() : "";
				String lastName = employeeMaster.getLastName() != null ? " "+employeeMaster.getLastName() : "";
				dataRow.createCell(2).setCellValue(employeeMaster.getFirstName()+middleName+lastName);

				dataRow.createCell(4).setCellValue(employeeMaster.getDepartment());

				// Format the Join Date as "YYYY-MM-DD"
				Cell joinDateCell = dataRow.createCell(8);
				joinDateCell.setCellValue(employeeMaster.getJoiningDate());
				XSSFCellStyle dateCellStyle = workbook.createCellStyle();
				XSSFDataFormat dataFormat = workbook.createDataFormat();
				dateCellStyle.setDataFormat(dataFormat.getFormat("yyyy-MM-dd"));
				joinDateCell.setCellStyle(dateCellStyle);

				// Format the Resign Date as "YYYY-MM-DD"
				Cell resignDateCell = dataRow.createCell(9);
				resignDateCell.setCellValue(employeeMaster.getReleaseDate());
				resignDateCell.setCellStyle(dateCellStyle);

				// Format the visa expiry Date as "YYYY-MM-DD"
				Cell visaExpiryDate = dataRow.createCell(20);
				visaExpiryDate.setCellValue(employeeMaster.getVisaExpiry());
				visaExpiryDate.setCellStyle(dateCellStyle);

				dataRow.createCell(11).setCellValue(employeeMaster.getCurrent_experience());

				String totalExperienceStr = employeeMaster.getCurrent_experience();

				if (totalExperienceStr != null) {
					try {
						// Remove non-numeric characters (e.g., "Years") before parsing
						totalExperienceStr = totalExperienceStr.replaceAll("[^\\d.]", "");
						double totalExperience = Double.parseDouble(totalExperienceStr);

						Date currentDate = new Date();
						Date joiningDate = employeeMaster.getJoiningDate();

						if (joiningDate != null) {
							long diffInMillies = Math.abs(currentDate.getTime() - joiningDate.getTime());
							long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
							long year = diff / 365;
							long m = diff % 365;
							m = m / 30;
							Double x = (Double) (m / 12.0d);
							Double roundOff = Math.round(x * 10.0) / 10.0;
							roundOff += year;
							double currentCompanyExperience = (currentDate.getTime() - joiningDate.getTime())
									/ (365.25 * 24 * 60 * 60 * 1000);
							double prvexp = totalExperience - roundOff;
							String formattedTotalExperience = String.format("%.1f yrs", prvexp);
							String formattedCurrentCompanyExperience = roundOff + " Years";

							// Set the formatted values as strings in the cells
							dataRow.createCell(10).setCellValue(formattedCurrentCompanyExperience);
							dataRow.createCell(7).setCellValue(formattedTotalExperience);
						} else {
							// Handle the case where joiningDate is null
							log.error("Joining date is null for employee: {}", employeeMaster.getEmp_id());
							dataRow.createCell(10).setCellValue("0.0 yrs");
							dataRow.createCell(7).setCellValue("0.0 yrs");
						}

					} catch (NumberFormatException e) {
						// Handle the exception (e.g., log an error, set a default value)
						log.error("Error parsing total experience: {}", totalExperienceStr, e);
						// Set default values as strings
						dataRow.createCell(10).setCellValue("0.0 yrs");
						dataRow.createCell(7).setCellValue("0.0 yrs");
					}
				} else {
					// Handle the case where totalExperienceStr is null
					// Set default values as strings
					dataRow.createCell(10).setCellValue("0.0 yrs");
					dataRow.createCell(7).setCellValue("0.0 yrs");
				}
				try {
					String inJapanValue = employeeMaster.getInJapan();

					// Check if inJapanValue is "yes" and set the corresponding value in the cell
					if (inJapanValue != null && !inJapanValue.isEmpty()) {
						if ("1".equalsIgnoreCase(inJapanValue)) {
							dataRow.createCell(12).setCellValue("Onsite");
						} else if ("0".equalsIgnoreCase(inJapanValue)) {
							// Assuming that any value other than "yes" is considered as "Offshore"
							dataRow.createCell(12).setCellValue("Offshore");
						} else {
							dataRow.createCell(12).setCellValue("N/A");

						}
					} else {
						// If inJapanValue is null, set the cell value to "N/A"
						dataRow.createCell(12).setCellValue("N/A");
					}
				} catch (Exception e) {
					log.error("Error handling inJapan value: {}", e.getMessage(), e);

					// If an exception occurs, set a default value (e.g., "Unknown")
					dataRow.createCell(12).setCellValue("Unknown");
				}

				// Format the Date of Birth as "YYYY-MM-DD"
				Cell dobCell = dataRow.createCell(15);
				dobCell.setCellValue(employeeMaster.getDob() != null ? employeeMaster.getDob().toString() : null);
				dobCell.setCellStyle(dateCellStyle);

				if (employeeMaster.getAge() != null) {
					dataRow.createCell(16).setCellValue(employeeMaster.getAge().toString());
				}
				// Format the Retire On date as "YYYY-MM-DD"
				if (employeeMaster.getDob() != null) {
					Cell retireOnCell = dataRow.createCell(17);
					Date x = employeeMaster.getDob();
					x.setYear(x.getYear() + 60);
					retireOnCell.setCellValue(employeeMaster.getDob() != null ? x.toString() : null);
					retireOnCell.setCellStyle(dateCellStyle);
				}

				dataRow.createCell(18).setCellValue(employeeMaster.getGender());
				dataRow.createCell(19).setCellValue(employeeMaster.getVisaType());

				dataRow.createCell(25).setCellValue(employeeMaster.getMobileNumber());
				dataRow.createCell(28).setCellValue(employeeMaster.getEmailId());
				dataRow.createCell(29).setCellValue(employeeMaster.getPersonalEmailId());
				dataRow.createCell(30).setCellValue(employeeMaster.getAddress());
				dataRow.createCell(31).setCellValue(employeeMaster.getPanCardNo());
				dataRow.createCell(27).setCellValue(employeeMaster.getSkypeId());
				dataRow.createCell(5).setCellValue(employeeMaster.getEmployeeRole());

			}
		}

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
	public byte[] generateAllOuterExcelData() throws Exception {
		List<OuterEmployeeMaster> x = outerEmployeeMasterRepository.getOuterEmployee();
		List<EmployeeMaster> allOuterEmployees = x.stream().map(i -> i.getEmployeeMaster())
				.filter(i -> i.getIsOuterEmployee().equals("1")).collect(Collectors.toList());

		InputStream fs = getClass().getResourceAsStream("/static/assets/excelTemplates/Outer Sheet.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fs);
		XSSFFont font = workbook.createFont();
		font.setFontHeight(10);
		font.setFontName("Calibri");

		XSSFCellStyle headerStyle = workbook.createCellStyle();
		XSSFColor lightGreen = new XSSFColor(new byte[] { (byte) 229, (byte) 251, (byte) 229 }, null);
		headerStyle.setFillForegroundColor(lightGreen);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setAlignment(HorizontalAlignment.CENTER);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		headerStyle.setWrapText(true);
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		XSSFColor greyColor = new XSSFColor(new byte[] { (byte) 192, (byte) 192, (byte) 192 }, null);
		headerStyle.setLeftBorderColor(greyColor);
		headerStyle.setRightBorderColor(greyColor);
		headerStyle.setTopBorderColor(greyColor);
		headerStyle.setBottomBorderColor(greyColor);

		XSSFCellStyle dataStyle = workbook.createCellStyle();
		dataStyle.setFillForegroundColor(lightGreen);
		dataStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		List<Sheet> sheets = new ArrayList<>();
		Sheet sheet = workbook.getSheetAt(0);
		sheets.add(sheet);
		int serialNumber = 1;

		for (int i = 0; i < allOuterEmployees.size(); i++) {
			EmployeeMaster employeeMaster = allOuterEmployees.get(i);

			// List<SkillsMaster> skillsMasterList = employeeMaster.getSkillsMaster();

			if (employeeMaster != null && employeeMaster.getOuteremp() != null
					&& employeeMaster.getOuteremp().getOuter_emp_id() != null
					&& !employeeMaster.getOuteremp().getOuter_emp_id().isEmpty()) {

				Row dataRow = sheet.createRow(serialNumber);

				// Set the serial number
				dataRow.createCell(0).setCellValue(serialNumber);
				dataRow.createCell(1).setCellValue(employeeMaster.getFirstName());

				Cell Dob = dataRow.createCell(2);
				Dob.setCellValue(employeeMaster.getDob());
				XSSFCellStyle dateCellStyle = workbook.createCellStyle();
				XSSFDataFormat dataFormat = workbook.createDataFormat();
				dateCellStyle.setDataFormat(dataFormat.getFormat("yyyy-MM-dd"));
				Dob.setCellStyle(dateCellStyle);

				Cell VisaExp = dataRow.createCell(8);
				VisaExp.setCellValue(employeeMaster.getVisaValidTo());
				VisaExp.setCellStyle(dateCellStyle);

				dataRow.createCell(3).setCellValue(employeeMaster.getAge());

				dataRow.createCell(4).setCellValue(x.get(i).getSpecialization());
				dataRow.createCell(5).setCellValue(employeeMaster.getGender());
				dataRow.createCell(6).setCellValue(employeeMaster.getNationality());
				dataRow.createCell(7).setCellValue(employeeMaster.getVisaType());

				dataRow.createCell(9).setCellValue(employeeMaster.getCurrent_experience());

				int profileStatus = employeeMaster.getOuteremp().getProfileStatus();
				dataRow.createCell(15).setCellValue(profileStatus == 1 ? "Shortlisted" : "Rejected");

				dataRow.createCell(17).setCellValue(x.get(i).getCurrentCtcInIndia());
				dataRow.createCell(18).setCellValue(x.get(i).getCurrentCtcInJapan());
				dataRow.createCell(19).setCellValue(x.get(i).getExpectedCtcInJapan());
				dataRow.createCell(20).setCellValue(x.get(i).getExpectedCtcInIndia());
				dataRow.createCell(21).setCellValue(x.get(i).getNoticePeriod());
				dataRow.createCell(22).setCellValue(x.get(i).getOffersInHand());

				List<SkillsMaster> skillsMasters = x.get(i).getSkillsMaster();
				StringBuilder certificationsBuilder = new StringBuilder();
				StringBuilder skillsNamesBuilder = new StringBuilder();

				// Check if the skillsMasters list is not empty
				if (!CollectionUtils.isEmpty(skillsMasters)) {
					// Iterate through the skillsMasters list
					for (SkillsMaster skillsMaster : skillsMasters) {
						// Assuming there's a method to get skill name and degree certification in
						// SkillsMaster
						String skillName = skillsMaster.getTechSkillName();
						String certification = skillsMaster.getDegreeCertification();

						// Check if the language type is "Japanese"
						if ("Japanese".equalsIgnoreCase(skillsMaster.getLanguageType()) && certification != null
								&& !certification.isEmpty()) {
							if (certificationsBuilder.length() > 0) {
								certificationsBuilder.append(", ");
							}
							certificationsBuilder.append(certification);
						}

						if (skillsNamesBuilder.length() > 0) {
							skillsNamesBuilder.append(", ");
						}
						skillsNamesBuilder.append(skillName);
					}

					// Display the certifications in cell 10
					dataRow.createCell(10).setCellValue(certificationsBuilder.toString());

					// Display all skill names in cell 10
					dataRow.createCell(11).setCellValue(skillsNamesBuilder.toString());
				}

				serialNumber++;
			}
		}

		ByteArrayOutputStream os = new ByteArrayOutputStream();
		workbook.write(os);
		workbook.close();
		byte[] b = os.toByteArray();
		os.close();
		return b;
	}
}
