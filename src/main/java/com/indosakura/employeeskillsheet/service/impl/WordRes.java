package com.indosakura.employeeskillsheet.service.impl;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.TableWidthType;
import org.apache.poi.xwpf.usermodel.TextAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableCell.XWPFVertAlign;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBorder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTblWidth;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;

@Service
public class WordRes {

	@Autowired
	private EmployeeRepository employeeRepository;

	private static void setTableCellBackgroundColor(XWPFTableCell cell, Color color) {
		CTTcPr tcPr = cell.getCTTc().isSetTcPr() ? cell.getCTTc().getTcPr() : cell.getCTTc().addNewTcPr();
		CTShd ctShd = tcPr.isSetShd() ? tcPr.getShd() : tcPr.addNewShd();
		ctShd.setFill(colorToHex(color));
	}

	private static String colorToHex(Color color) {
		return String.format("%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
	}

	private static void setCellWidthAndWrapContent(XWPFTableCell cell, int width) {
		CTTcPr tcPr = cell.getCTTc().isSetTcPr() ? cell.getCTTc().getTcPr() : cell.getCTTc().addNewTcPr();

		// Set the preferred width for the cell
		if (!tcPr.isSetTcW()) {
			tcPr.addNewTcW();
		}
		tcPr.getTcW().setW(BigInteger.valueOf(width));
		tcPr.getTcW().setType(STTblWidth.DXA);

		// Enable text wrapping
		cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
		cell.setParagraph(cell.getParagraphs().get(0));
	}

	private static void setColumnWidthAndTextWrap(XWPFTable table, int colIndex, int width) {
		CTTblWidth tblWidth = CTTblWidth.Factory.newInstance();
		tblWidth.setW(BigInteger.valueOf(width));
		tblWidth.setType(STTblWidth.DXA);

		for (int row = 0; row < table.getRows().size(); row++) {
			XWPFTableCell cell = table.getRow(row).getCell(colIndex);
			if (cell.getCTTc().isSetTcPr()) {
				cell.getCTTc().getTcPr().unsetTcW();
			} else {
				cell.getCTTc().addNewTcPr();
			}
			cell.getCTTc().getTcPr().setTcW(tblWidth);

			// Enable text wrap
			if (!cell.getCTTc().getTcPr().isSetNoWrap()) {
				cell.getCTTc().getTcPr().addNewNoWrap();
			}
			cell.getCTTc().getTcPr().getNoWrap().setVal(true);
		}
	}

	public ByteArrayOutputStream generateWordReportWithTablesforNewFormat() {
		try {
			XWPFDocument document = new XWPFDocument();

//			XWPFStyles styles = document.createStyles();
//
//			CTFonts fonts = CTFonts.Factory.newInstance();
//			fonts.setAscii("Noto Sans JP");
//			fonts.setHAnsi("Noto Sans JP");
//			fonts.setCs("Noto Sans JP");
//
//			styles.setDefaultFonts(fonts);

			EmployeeMaster employeeMaster = employeeRepository.findByEmpId("2");

			CTSectPr addNewSectPr = document.getDocument().getBody().addNewSectPr();
			CTPageMar addNewPgMar = addNewSectPr.addNewPgMar();
			addNewPgMar.setLeft(BigInteger.valueOf(720L));
			addNewPgMar.setTop(BigInteger.valueOf(720L));
			addNewPgMar.setRight(BigInteger.valueOf(720L));
			addNewPgMar.setBottom(BigInteger.valueOf(720L));
			addNewPgMar.setFooter(BigInteger.valueOf(0L));
			addNewPgMar.setHeader(BigInteger.valueOf(0L));

			// XWPFHeader header = document.createHeader(HeaderFooterType.FIRST);
			XWPFParagraph title = document.createParagraph();
			title.setAlignment(ParagraphAlignment.CENTER);
			XWPFRun titleRun = title.createRun();
			titleRun.setColor("000000");
			titleRun.setText("RESUME");
			titleRun.setBold(true);
			titleRun.setFontSize(15);

			List<XWPFTableCell> grayColorElements = new ArrayList<>();

			XWPFTable profileTable = document.createTable(2, 11);
			profileTable.setWidth("100%");
			profileTable.removeInsideHBorder();
			profileTable.removeInsideVBorder();
			profileTable.removeTopBorder();
			profileTable.removeLeftBorder();
			profileTable.removeRightBorder();
			XWPFTableRow profileTable1 = profileTable.getRow(0);
			XWPFTableRow profileTable2 = profileTable.getRow(1);

			XWPFTableCell profileTable1Cell1 = profileTable1.getCell(0);

			XWPFParagraph profileTable1Cell1para = profileTable1Cell1.addParagraph();
			XWPFRun run = profileTable1Cell1para.createRun();
			run.setBold(true);
			run.setText("PROFILE");
			// profileTable1Cell1.setText("PROFILE");
			mergeCellVertically(profileTable, 0, 0, 1);
			profileTable1Cell1.getCTTc().addNewTcPr().addNewTcBorders().addNewRight().setVal(STBorder.SINGLE);
			grayColorElements.add(profileTable1Cell1);

			XWPFTableCell profileTable1Cell2 = profileTable1.getCell(1);
			profileTable1Cell2.removeParagraph(0);
			XWPFParagraph profileTable1Cell2para = profileTable1Cell2.addParagraph();
			XWPFRun run1 = profileTable1Cell2para.createRun();
			run1.setBold(true);
			run1.setText("NAME:  ");
			// profileTable1Cell2.setText("NAME:");
			mergeCellHorizontally(profileTable, 0, 1, 1);
			profileTable1Cell2.setWidth("3%");

			String firstName = employeeMaster.getFirstName() != null ? employeeMaster.getFirstName() : "";
			String middleName = employeeMaster.getMiddleName() != null ? " " + employeeMaster.getMiddleName() : "";
			String lastName = employeeMaster.getLastName() != null ? " " + employeeMaster.getLastName() : "";

			XWPFTableCell profileTable1Cell3 = profileTable1.getCell(2);
			profileTable1Cell3.removeParagraph(0);
			XWPFParagraph xf = profileTable1Cell3.addParagraph();
			xf.setWordWrapped(true);
			xf.createRun().setText("PAVAN S K" + "DHEERAJ K A" + "ARVIND KUMAR");
			// setCellWidthAndWrapContent(profileTable1Cell3, 50);

			XWPFTableCell profileTable1Cell4 = profileTable1.getCell(3);
			profileTable1Cell4.removeParagraph(0);
			XWPFRun run3 = profileTable1Cell4.addParagraph().createRun();
			run3.setBold(true);
			run3.setText("AGE:  ");
			// profileTable1Cell4.setText("AGE:");
//			profileTable1Cell4.setWidth("3%");

			XWPFTableCell profileTable1Cell5 = profileTable1.getCell(4);
			profileTable1Cell5.setText(employeeMaster.getAge().toString());

			XWPFTableCell profileTable1Cell6 = profileTable1.getCell(5);
			profileTable1Cell6.removeParagraph(0);
			XWPFRun run4 = profileTable1Cell6.addParagraph().createRun();
			run4.setBold(true);
			run4.setText("GENDER:  ");
//			profileTable1Cell6.setText("GENDER:");
//			profileTable1Cell6.setWidth("5%");

			XWPFTableCell profileTable1Cell7 = profileTable1.getCell(6);
			profileTable1Cell7.setText(employeeMaster.getGender());

			XWPFTableCell profileTable1Cell8 = profileTable1.getCell(7);
			profileTable1Cell8.removeParagraph(0);
			XWPFRun run5 = profileTable1Cell8.addParagraph().createRun();
			run5.setBold(true);
			run5.setText("NATIONALITY:  ");
			// profileTable1Cell8.setText("NATIONALITY:");
//			profileTable1Cell8.setWidth("10%");

			XWPFTableCell profileTable1Cell9 = profileTable1.getCell(8);
			profileTable1Cell9.setText(employeeMaster.getNationality());
			mergeCellHorizontally(profileTable, 0, 8, 10);

			profileTable2.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight().setVal(STBorder.SINGLE);
			XWPFTableCell profileTable1Cell10 = profileTable2.getCell(1);
			profileTable1Cell10.removeParagraph(0);
			XWPFRun run6 = profileTable1Cell10.addParagraph().createRun();
			run6.setText("ADD:  ");
			run6.setBold(true);

			// profileTable1Cell10.setText("ADD:");
			mergeCellHorizontally(profileTable, 1, 1, 1);
			profileTable1Cell10.setWidth("3%");

			String postalCode = employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode().toString() : "";
			String city = employeeMaster.getCity() != null ? " ," + employeeMaster.getCity() : "";
			String state = employeeMaster.getState() != null ? " ," + employeeMaster.getState() : "";

			XWPFTableCell profileTable1Cell11 = profileTable2.getCell(2);
			profileTable1Cell11.setText(postalCode + city + state);
			mergeCellHorizontally(profileTable, 1, 2, 4);

			XWPFTableCell profileTable1Cell14 = profileTable2.getCell(3);
			profileTable1Cell14.removeParagraph(0);
			XWPFRun run7 = profileTable1Cell14.addParagraph().createRun();
			run7.setBold(true);
			run7.setText("NEAREST STATION:  ");
			// profileTable1Cell14.setText("NEAREST STATION:");
			mergeCellHorizontally(profileTable, 1, 3, 5);
			XWPFTableCell profileTable1Cell15 = profileTable2.getCell(4);
			profileTable1Cell15.removeParagraph(0);
			profileTable1Cell15.setText(employeeMaster.getNearestStation());
			mergeCellHorizontally(profileTable, 1, 4, 7);

			profileTable2.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight().setVal(STBorder.SINGLE);
			profileTable2.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);
			profileTable2.getCell(1).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);
			profileTable2.getCell(2).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);
			profileTable2.getCell(3).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);
			profileTable2.getCell(4).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);

			XWPFTable certTable = document.createTable(2, 7);
			certTable.setWidth("100%");
			certTable.removeInsideHBorder();
			certTable.removeInsideVBorder();
			certTable.removeTopBorder();
			certTable.removeLeftBorder();
			certTable.removeRightBorder();
			XWPFTableRow certTable1 = certTable.getRow(0);
			XWPFTableRow certTable2 = certTable.getRow(1);
			XWPFTableCell certTableCell1 = certTable1.getCell(0);
			certTableCell1.removeParagraph(0);
			XWPFRun run8 = certTableCell1.addParagraph().createRun();
			run8.setBold(true);
			run8.setText("CERTIFICATION");
//			certTableCell1.setText("CERTIFICATION");
			certTableCell1.setVerticalAlignment(XWPFVertAlign.CENTER);

			grayColorElements.add(certTableCell1);

			mergeCellVertically(certTable, 0, 0, 1);
			certTable1.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight().setVal(STBorder.SINGLE);
			certTable2.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight().setVal(STBorder.SINGLE);

			List<SkillsMaster> skills = employeeMaster.getSkillsMaster();
			if (skills != null && !skills.isEmpty()) {
				XWPFTableCell certTableCell2 = certTable1.getCell(1);
				certTableCell2.removeParagraph(0);
//				certTableCell2.setText("TECHNICAL CERTIFICATION:");
				XWPFRun run9 = certTableCell2.addParagraph().createRun();
				run9.setBold(true);
				run9.setText("TECHNICAL CERTIFICATION:");
				mergeCellHorizontally(certTable, 0, 1, 2);

				List<String> techcert = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty() && i.getTechDegree() != null
								&& !i.getTechDegree().isEmpty())
						.map(i -> i.getTechDegree()).collect(Collectors.toList());

				if (techcert != null && !techcert.isEmpty()) {
					String lgcert = techcert.get(0);
					for (int i = 1; i < techcert.size(); i++)
						lgcert += " ," + techcert.get(i);
					XWPFTableCell certTableCell3 = certTable1.getCell(2);
					certTableCell3.setText(lgcert);
					mergeCellHorizontally(certTable, 0, 2, 10);
				}

				XWPFTableCell certTableCell4 = certTable2.getCell(1);
				certTableCell4.removeParagraph(0);
//				certTableCell4.setText("LANGUAGE CERTIFICATION:");
				XWPFRun run10 = certTableCell4.addParagraph().createRun();
				run10.setBold(true);
				run10.setText("LANGUAGE CERTIFICATION: ");
				mergeCellHorizontally(certTable, 1, 1, 2);

				List<String> langcert = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty()
								&& i.getDegreeCertification() != null && !i.getDegreeCertification().isEmpty())
						.map(i -> i.getDegreeCertification()).collect(Collectors.toList());

				if (langcert != null && !langcert.isEmpty()) {
					String lgcert = langcert.get(0);
					for (int i = 1; i < langcert.size(); i++)
						lgcert += " ," + langcert.get(i);
					XWPFTableCell certTableCell3 = certTable2.getCell(2);
					certTableCell3.setText(lgcert);
					mergeCellHorizontally(certTable, 1, 2, 10);
				}

			}
			certTable2.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight().setVal(STBorder.SINGLE);
			certTable2.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);
			certTable2.getCell(1).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);
			certTable2.getCell(2).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);

			XWPFTable expTable = document.createTable(1, 10);
			expTable.setWidth("100%");

			expTable.removeInsideHBorder();
			expTable.removeInsideVBorder();
			expTable.removeTopBorder();
			expTable.removeLeftBorder();
			expTable.removeRightBorder();

			XWPFTableRow expTable1 = expTable.getRow(0);
			XWPFTableCell expTableCell1 = expTable1.getCell(0);
			expTableCell1.removeParagraph(0);
			XWPFRun run11 = expTableCell1.addParagraph().createRun();
			run11.setBold(true);
			run11.setText("EXPERIENCE");
			expTableCell1.getCTTc().addNewTcPr().addNewTcBorders().addNewRight().setVal(STBorder.SINGLE);
			// expTableCell1.setText("EXPERIENCE");
			expTableCell1.setVerticalAlignment(XWPFVertAlign.CENTER);
			grayColorElements.add(expTableCell1);

			XWPFTableCell expTableCell2 = expTable1.getCell(1);
			expTableCell2.removeParagraph(0);
			mergeCellHorizontally(expTable, 0, 1, 11);

			String exp1 = employeeMaster.getCurrent_experience() != null ? employeeMaster.getCurrent_experience() : "0";
			Long jpnExpYears = 0l;
			Long indExpYears = 0l;
			Long jpnExpMonths = 0l;
			Long indExpMonths = 0l;
			for (WorkHistoryMaster i : employeeMaster.getWorkHistoryMaster()) {
				if (i.getWorkPlace() != null && !i.getWorkPlace().isEmpty() && i.getProjectTimeFrom() != null
						&& i.getProjectTimeTo() != null) {

					long diffInMillies = Math.abs(i.getProjectTimeTo().getTime() - i.getProjectTimeFrom().getTime());
					long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
					long year = diff / 365;
					long m = diff % 365;
					m = m / 30;
					System.out.println("YEARS: " + year + "." + m);
					if (i.getWorkPlace().equalsIgnoreCase("India")) {
						indExpYears += year;
						indExpMonths += m;
					} else if (i.getWorkPlace().equalsIgnoreCase("Japan")) {
						jpnExpYears += year;
						jpnExpMonths += m;
					}
				}
			}

			if (exp1.contains("YEARS") || exp1.contains("years") || exp1.contains("Years"))
				exp1 += " （ JAPAN EXP ： " + jpnExpYears + "." + jpnExpMonths + " Yrs ；　INDIA EXP ： " + indExpYears + "."
						+ indExpMonths + "Yrs ）";
			else
				exp1 += " YEARS （ JAPAN EXP ： " + jpnExpYears + "." + jpnExpMonths + " Yrs ；　INDIA EXP ： " + indExpYears
						+ "." + indExpMonths + "Yrs ）";

			XWPFRun run12 = expTableCell2.addParagraph().createRun();
			run12.setText(exp1);
			// expTableCell2.setText(exp1);
			expTableCell1.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);
			expTableCell2.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom().setVal(STBorder.SINGLE);

			if (skills != null && !skills.isEmpty()) {

				List<SkillsMaster> langcertObj = skills.stream()
						.filter(i -> i.getLanguageType() != null && !i.getLanguageType().isEmpty())
						.collect(Collectors.toList());

				if (langcertObj != null && !langcertObj.isEmpty()) {

					XWPFTable langTable = document.createTable(0, 11);
					langTable.setWidth("100%");
					langTable.removeInsideHBorder();
					langTable.removeInsideVBorder();
					langTable.removeTopBorder();
					langTable.removeLeftBorder();
					langTable.removeRightBorder();

					XWPFTableRow langTablerow1 = langTable.getRow(0);
					XWPFTableCell langTableCell1 = langTablerow1.getCell(0);
					XWPFRun run13 = langTableCell1.addParagraph().createRun();
					run13.setBold(true);
					run13.setText("LANGUAGES");
//					langTableCell1.setText("LANGUAGES");

					grayColorElements.add(langTableCell1);

					for (int i = 0; i < 3; i++)
						langTablerow1.createCell();
					XWPFTableCell langTableCell2 = langTablerow1.getCell(1);
					langTableCell2.removeParagraph(0);
					XWPFRun run14 = langTableCell2.addParagraph().createRun();
					run14.setBold(true);
					run14.setText("LANG NAME");
//					langTableCell1.setText("LANGUAGES"
//					langTableCell2.setText("LANG NAME");
					mergeCellHorizontally(langTable, 0, 1, 3);

					for (int i = 0; i < 3; i++)
						langTablerow1.createCell();
					XWPFTableCell langTableCell3 = langTablerow1.getCell(2);
					langTableCell3.removeParagraph(0);
					XWPFRun run15 = langTableCell3.addParagraph().createRun();
					run15.setBold(true);
					run15.setText("CERTIFICATION");
//					langTableCell3.setText("CERTIFICATION");
					mergeCellHorizontally(langTable, 0, 2, 5);

					for (int i = 0; i < 2; i++)
						langTablerow1.createCell();
					XWPFTableCell langTableCell4 = langTablerow1.getCell(3);
					langTableCell4.removeParagraph(0);
					XWPFRun run16 = langTableCell4.addParagraph().createRun();
					run16.setBold(true);
					run16.setText("SKILL LEVEL");
//					langTableCell4.setText("SKILL LEVEL");
					mergeCellHorizontally(langTable, 0, 3, 5);
					Integer count = 0;
					for (int i = 0; i < langcertObj.size(); i++) {
						if (langcertObj.get(i).getLanguageType() != null
								&& !langcertObj.get(i).getLanguageType().isEmpty()) {
							++count;
							XWPFTableRow langTablerow2 = langTable.createRow();
							langTablerow2.createCell();
							XWPFTableCell langTablecell1 = langTablerow2.getCell(1);
							langTablecell1.setText(langcertObj.get(i).getLanguageType());
							mergeCellHorizontally(langTable, count, 1, 3);
							for (int j = 0; j < 3; j++) {
								langTablerow2.createCell();
							}
							XWPFTableCell langTablecell2 = langTablerow2.getCell(2);
							langTablecell2.setText(langcertObj.get(i).getDegreeCertification() != null
									&& !langcertObj.get(i).getDegreeCertification().isEmpty()
											? langcertObj.get(i).getDegreeCertification()
											: "");
							mergeCellHorizontally(langTable, count, 2, 6);
							for (int j = 0; j < 2; j++) {
								langTablerow2.createCell();
							}

							Integer reading = langcertObj.get(i).getReading() != null ? langcertObj.get(i).getReading()
									: 0;
							Integer writing = langcertObj.get(i).getWriting() != null ? langcertObj.get(i).getWriting()
									: 0;
							Integer speaking = langcertObj.get(i).getSpeaking() != null
									? langcertObj.get(i).getSpeaking()
									: 0;

							Integer avg = (reading + writing + speaking) / 3;

							XWPFTableCell langTablecell3 = langTablerow2.getCell(3);
							langTablecell3.setText(avg.toString());
							mergeCellHorizontally(langTable, count, 3, 5);

						}
					}
					mergeCellVertically(langTable, 0, 0, count);
					for (int i = 0; i < count + 1; i++) {
						langTable.getRow(i).getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
								.setVal(STBorder.SINGLE);
					}
					langTable.getRow(count).getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
					langTable.getRow(count).getCell(1).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
					langTable.getRow(count).getCell(2).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
					langTable.getRow(count).getCell(3).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
				}

				List<SkillsMaster> techObj = skills.stream()
						.filter(i -> i.getTechType() != null && !i.getTechType().isEmpty())
						.collect(Collectors.toList());

				if (techObj != null && !techObj.isEmpty()) {
					XWPFTable techTable = document.createTable(0, 11);
					techTable.setWidth("100%");
					techTable.removeInsideHBorder();
					techTable.removeInsideVBorder();
					techTable.removeTopBorder();
					techTable.removeLeftBorder();
					techTable.removeRightBorder();

					XWPFTableRow techTablerow1 = techTable.getRow(0);
					XWPFTableCell techTableCell1 = techTablerow1.getCell(0);
					techTableCell1.removeParagraph(0);
					XWPFRun run17 = techTableCell1.addParagraph().createRun();
					run17.setBold(true);
					run17.setText("TECH SKILLS");
//					techTableCell1.setText("TECH SKILLS");
					techTableCell1.setVerticalAlignment(XWPFVertAlign.CENTER);
					grayColorElements.add(techTableCell1);

					for (int i = 0; i < 3; i++)
						techTablerow1.createCell();
					XWPFTableCell langTableCell2 = techTablerow1.getCell(1);
					langTableCell2.removeParagraph(0);
					XWPFRun run18 = langTableCell2.addParagraph().createRun();
					run18.setBold(true);
					run18.setText("TECHNOLOGY");
//					langTableCell2.setText("TECHNOLOGY");
					mergeCellHorizontally(techTable, 0, 1, 3);

					for (int i = 0; i < 3; i++)
						techTablerow1.createCell();
					XWPFTableCell langTableCell3 = techTablerow1.getCell(2);
					langTableCell3.removeParagraph(0);
					XWPFRun run19 = langTableCell3.addParagraph().createRun();
					run19.setBold(true);
					run19.setText("SKILLS");
//					langTableCell3.setText("SKILLS");
					mergeCellHorizontally(techTable, 0, 2, 5);

					for (int i = 0; i < 2; i++)
						techTablerow1.createCell();
					XWPFTableCell langTableCell4 = techTablerow1.getCell(3);
					langTableCell4.removeParagraph(0);
					XWPFRun run20 = langTableCell4.addParagraph().createRun();
					run20.setBold(true);
					run20.setText("EXP");
//					langTableCell4.setText("EXP");
					mergeCellHorizontally(techTable, 0, 3, 7);

					Integer count = 0;
					for (int i = 0; i < techObj.size(); i++) {
						if (techObj.get(i).getTechType() != null && !techObj.get(i).getTechType().isEmpty()) {
							++count;
							XWPFTableRow techTablerow2 = techTable.createRow();
							techTablerow2.createCell();
							XWPFTableCell techTablecell1 = techTablerow2.getCell(1);
							techTablecell1.setText(techObj.get(i).getTechType());
							mergeCellHorizontally(techTable, count, 1, 3);

							techTablerow2.createCell();
							XWPFTableCell techTablecell2 = techTablerow2.getCell(2);
							techTablecell2.setText(techObj.get(i).getTechSkillName() != null
									&& !techObj.get(i).getTechSkillName().isEmpty() ? techObj.get(i).getTechSkillName()
											: "");
							mergeCellHorizontally(techTable, count, 2, 5);

							for (int j = 0; j < 5; j++) {
								techTablerow2.createCell();
							}
							XWPFTableCell techTablecell3 = techTablerow2.getCell(3);
							techTablecell3.setText(techObj.get(i).getTechExperienece() != null
									&& !techObj.get(i).getTechExperienece().isEmpty()
											? techObj.get(i).getTechExperienece()
											: "");
							mergeCellHorizontally(techTable, count, 3, 7);

						}
					}
					mergeCellVertically(techTable, 0, 0, count);
					for (int i = 0; i < count + 1; i++) {
						techTable.getRow(i).getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
								.setVal(STBorder.SINGLE);
					}
					techTable.getRow(count).getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
					techTable.getRow(count).getCell(1).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
					techTable.getRow(count).getCell(2).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
					techTable.getRow(count).getCell(3).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
				}

			}

			XWPFTable selfPRTable = document.createTable(0, 11);
			selfPRTable.setWidth("100%");
			selfPRTable.removeInsideHBorder();
			selfPRTable.removeInsideVBorder();
			selfPRTable.removeTopBorder();
			selfPRTable.removeLeftBorder();
			selfPRTable.removeRightBorder();

			XWPFTableRow selfPRTableTablerow1 = selfPRTable.getRow(0);
			XWPFTableCell selfPRTableTableCell1 = selfPRTableTablerow1.getCell(0);
			selfPRTableTableCell1.removeParagraph(0);
			XWPFRun run21 = selfPRTableTableCell1.addParagraph().createRun();
			run21.setBold(true);
			run21.setText("SELF PR");
//			selfPRTableTableCell1.setText("SELF PR");
			selfPRTableTableCell1.setVerticalAlignment(XWPFVertAlign.CENTER);
			grayColorElements.add(selfPRTableTableCell1);

			List<WorkHistoryMaster> whm = employeeMaster.getWorkHistoryMaster();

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

			for (int i = 0; i < 11; i++)
				selfPRTableTablerow1.createCell();
			XWPFTableCell selfPRTableTableCell2 = selfPRTableTablerow1.getCell(1);
			selfPRTableTableCell2.setText(x);
			mergeCellHorizontally(selfPRTable, 0, 1, 10);

			selfPRTable.getRow(0).getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
					.setVal(STBorder.SINGLE);
			selfPRTable.getRow(0).getCell(1).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
					.setVal(STBorder.SINGLE);
			selfPRTable.getRow(0).getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
					.setVal(STBorder.SINGLE);

			List<WorkHistoryMaster> whm1 = whm.stream()
					.filter(i -> i.getProjectName() != null && !i.getProjectName().isEmpty()
							&& i.getProjectTimeFrom() != null && i.getProjectTimeTo() != null)
					.collect(Collectors.toList());

			whm1.sort(Comparator.nullsLast(Comparator
					.comparing(event -> Optional.ofNullable(event.getProjectTimeFrom()).orElse(new Date(0)))));
			Collections.reverse(whm1);
			if (whm1 != null && !whm1.isEmpty()) {
				XWPFParagraph title2 = document.createParagraph();
				title2.setAlignment(ParagraphAlignment.CENTER);
				XWPFRun titleRun2 = title2.createRun();
				titleRun2.setColor("000000");
				titleRun2.setText("PROFESSIONAL EXP");
				titleRun2.setBold(true);
				titleRun2.setFontSize(15);

				XWPFTable professionalExpTable = document.createTable(1, 11);
				professionalExpTable.removeInsideHBorder();
				professionalExpTable.removeInsideVBorder();
				professionalExpTable.setWidth("100%");
				XWPFTableRow professionalExpTable1 = professionalExpTable.getRow(0);

				XWPFTableCell professionalExpTablecell1 = professionalExpTable1.getCell(0);
				professionalExpTablecell1.setVerticalAlignment(XWPFVertAlign.CENTER);
				professionalExpTablecell1.removeParagraph(0);
				XWPFParagraph professionalExpTableparacell1 = professionalExpTablecell1.addParagraph();
				professionalExpTableparacell1.setAlignment(ParagraphAlignment.CENTER);
				professionalExpTableparacell1.setVerticalAlignment(TextAlignment.CENTER);
				XWPFRun run22 = professionalExpTableparacell1.createRun();
				run22.setBold(true);
				run22.setText("DURATION");
//				professionalExpTablecell1.setText("DURATION");
				professionalExpTablecell1.setWidth("15%");
				professionalExpTablecell1.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
						.setVal(STBorder.SINGLE);
				professionalExpTablecell1.getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
						.setVal(STBorder.SINGLE);
				grayColorElements.add(professionalExpTablecell1);

				XWPFTableCell professionalExpTablecell2 = professionalExpTable1.getCell(1);
				professionalExpTablecell2.removeParagraph(0);
				professionalExpTablecell2.setVerticalAlignment(XWPFVertAlign.CENTER);
				XWPFParagraph professionalExpTablecell2para = professionalExpTablecell2.addParagraph();
				professionalExpTablecell2para.setAlignment(ParagraphAlignment.CENTER);
				professionalExpTablecell2para.setVerticalAlignment(TextAlignment.CENTER);

				XWPFRun run23 = professionalExpTablecell2para.createRun();
				run23.setBold(true);
				run23.setText("EXPERIENCE DETAILS");
//				professionalExpTablecell2.setText("EXPERIENCE DETAILS");
				mergeCellHorizontally(professionalExpTable, 0, 1, 12);
				professionalExpTablecell2.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
						.setVal(STBorder.SINGLE);
				grayColorElements.add(professionalExpTablecell2);

				professionalExpTable1.setRepeatHeader(true);

				Integer l = 1;
				for (WorkHistoryMaster w : whm1) {
					XWPFTableRow professionalExpTable11 = professionalExpTable.createRow();
					XWPFTableCell professionalExpTablecell11 = professionalExpTable11.getCell(0);

					professionalExpTablecell11
							.setText(w.getProjectTimeFrom1() != null && !w.getProjectTimeFrom1().isEmpty()
									? w.getProjectTimeFrom1()
									: "N/A");

					professionalExpTablecell11.getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
							.setVal(STBorder.SINGLE);

					XWPFTableCell professionalExpTablecell12 = professionalExpTable11.getCell(1);
					professionalExpTablecell12.removeParagraph(0);
					XWPFRun run24 = professionalExpTablecell12.addParagraph().createRun();
					run24.setBold(true);
					run24.setText("PRJ NAME:");
//					professionalExpTablecell12.setText("PRJ NAME:");
					professionalExpTablecell12.setWidth("14%");

					XWPFTableCell professionalExpTablecell113 = professionalExpTable11.createCell();
					for (int i = 0; i < 10; i++)
						professionalExpTable11.createCell();
					professionalExpTablecell113.setText(
							w.getProjectName() != null && !w.getProjectName().isEmpty() ? w.getProjectName() : "");
					mergeCellHorizontally(professionalExpTable, l, 2, 8);
					XWPFTableCell professionalExpTablecell114 = professionalExpTable11.getCell(3);
					professionalExpTablecell114.removeParagraph(0);
					XWPFRun run25 = professionalExpTablecell114.addParagraph().createRun();
					run25.setBold(true);
					run25.setText("CLIENT NAME:");
					// professionalExpTablecell114.setText("CLIENT NAME:");
					mergeCellHorizontally(professionalExpTable, l, 3, 4);

					String clientName = w.getClientId() != null ? w.getClient().getClientname()
							: w.getClientName() != null ? w.getClientName() : "";

					XWPFTableCell professionalExpTablecell115 = professionalExpTable11.getCell(4);
					professionalExpTablecell115.setText(clientName);
					mergeCellHorizontally(professionalExpTable, l, 4, 5);

					l++;

					XWPFTableRow professionalExpTable12 = professionalExpTable.createRow();
					professionalExpTable12.getCell(0).setText("~");
					professionalExpTable12.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
							.setVal(STBorder.SINGLE);

					XWPFTableCell professionalExpTable121 = professionalExpTable12.getCell(1);
					professionalExpTable121.removeParagraph(0);
					XWPFRun run26 = professionalExpTable121.addParagraph().createRun();
					run26.setBold(true);
					run26.setText("OUTLINE:");
//					professionalExpTable121.setText("OUTLINE:");

					XWPFTableCell professionalExpTable122 = professionalExpTable12.createCell();
					professionalExpTable122.setText(w.getProjectDetail() != null ? w.getProjectDetail() : "");
					mergeCellHorizontally(professionalExpTable, l, 2, 12);

					l++;

					XWPFTableRow professionalExpTable13 = professionalExpTable.createRow();
					professionalExpTable13.getCell(0)
							.setText(w.getProjectTimeTo1() != null && !w.getProjectTimeTo1().isEmpty()
									? w.getProjectTimeTo1()
									: "In Progress");
					professionalExpTable13.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
							.setVal(STBorder.SINGLE);

					XWPFTableCell professionalExpTable123 = professionalExpTable13.getCell(1);
					professionalExpTable123.removeParagraph(0);
					XWPFRun run27 = professionalExpTable123.addParagraph().createRun();
					run27.setBold(true);
					run27.setText("TECHNOLOGIES:");
//					professionalExpTable123.setText("TECHNOLOGIES:");

					XWPFTableCell professionalExpTable124 = professionalExpTable13.createCell();
					professionalExpTable124
							.setText(w.getTechnicalDescription() != null ? w.getTechnicalDescription() : "");
					mergeCellHorizontally(professionalExpTable, l, 2, 12);

					l++;

					XWPFTableRow professionalExpTable131 = professionalExpTable.createRow();

					if (w.getProjectTimeFrom() != null) {
						Date joining = w.getProjectTimeFrom();
						Date release = w.getProjectTimeTo();

						if (release == null)
							release = new Date();
						long diffInMillies = Math.abs(release.getTime() - joining.getTime());
						long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
						long year = diff / 365;
						long m = diff % 365;
						m = m / 30;
						m += year * 12;

						professionalExpTable131.getCell(0).setText(m + " months");
					}
					professionalExpTable131.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewRight()
							.setVal(STBorder.SINGLE);
					professionalExpTable131.getCell(0).getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);
					XWPFTableCell professionalExpTable125 = professionalExpTable131.getCell(1);
					professionalExpTable125.removeParagraph(0);
					XWPFRun run28 = professionalExpTable125.addParagraph().createRun();
					run28.setBold(true);
					run28.setText("TEAM:");
//					professionalExpTable125.setText("TEAM:");

					professionalExpTable125.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);

					XWPFTableCell professionalExpTable126 = professionalExpTable131.createCell();
					professionalExpTable126
							.setText(w.getNumberOfPeople() != null ? w.getNumberOfPeople().toString() : "");
					mergeCellHorizontally(professionalExpTable, l, 2, 4);

					professionalExpTable126.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);

					XWPFTableCell professionalExpTable127 = professionalExpTable131.createCell();
					professionalExpTable127.removeParagraph(0);
					XWPFRun run29 = professionalExpTable127.addParagraph().createRun();
					run29.setBold(true);
					run29.setText("POSITION:");
//					professionalExpTable127.setText("POSITION:");

					professionalExpTable127.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);

					String role = w.getRole() != null ? w.getRole() : "";

					XWPFTableCell professionalExpTable128 = professionalExpTable131.createCell();
					professionalExpTable128.setText(role);
					mergeCellHorizontally(professionalExpTable, l, 4, 6);
					professionalExpTable128.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);

					XWPFTableCell professionalExpTable129 = professionalExpTable131.createCell();
//					professionalExpTable129.setText("LOCATION:");
					professionalExpTable129.removeParagraph(0);
					XWPFRun run30 = professionalExpTable129.addParagraph().createRun();
					run30.setBold(true);
					run30.setText("LOCATION:");
					professionalExpTable129.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);

					XWPFTableCell professionalExpTable130 = professionalExpTable131.createCell();
					professionalExpTable130.setText(w.getWorkPlace() != null ? w.getWorkPlace() : "");
					mergeCellHorizontally(professionalExpTable, l, 6, 12);
					professionalExpTable130.getCTTc().addNewTcPr().addNewTcBorders().addNewBottom()
							.setVal(STBorder.SINGLE);

					l++;

				}
			}
			grayColorElements.stream().forEach(i ->

			{
				setTableCellBackgroundColor(i, Color.decode("#d3d3d3"));
			});

			ByteArrayOutputStream os = new ByteArrayOutputStream();

			document.write(os);

			document.close();
			return os;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	static void mergeCellVertically(XWPFTable table, int col, int fromRow, int toRow) {
		for (int rowIndex = fromRow; rowIndex <= toRow; rowIndex++) {
			XWPFTableCell cell = table.getRow(rowIndex).getCell(col);
			CTVMerge vmerge = CTVMerge.Factory.newInstance();
			if (rowIndex == fromRow) {
				// The first merged cell is set with RESTART merge value
				vmerge.setVal(STMerge.RESTART);
			} else {
				// Cells which join (merge) the first one, are set with CONTINUE
				vmerge.setVal(STMerge.CONTINUE);
				// and the content should be removed
				for (int i = cell.getParagraphs().size(); i > 0; i--) {
					cell.removeParagraph(0);
				}
				cell.addParagraph();
			}
			// Try getting the TcPr. Not simply setting an new one every time.
			CTTcPr tcPr = cell.getCTTc().getTcPr();
			if (tcPr == null)
				tcPr = cell.getCTTc().addNewTcPr();
			tcPr.setVMerge(vmerge);
		}
	}

	// merging horizontally by setting grid span instead of using CTHMerge
	static void mergeCellHorizontally(XWPFTable table, int row, int fromCol, int toCol) {
		XWPFTableCell cell = table.getRow(row).getCell(fromCol);
		// Try getting the TcPr. Not simply setting an new one every time.
		CTTcPr tcPr = cell.getCTTc().getTcPr();
		if (tcPr == null)
			tcPr = cell.getCTTc().addNewTcPr();
		// The first merged cell has grid span property set
		if (tcPr.isSetGridSpan()) {
			tcPr.getGridSpan().setVal(BigInteger.valueOf(toCol - fromCol + 1));
		} else {
			tcPr.addNewGridSpan().setVal(BigInteger.valueOf(toCol - fromCol + 1));
		}
		// Cells which join (merge) the first one, must be removed
		for (int colIndex = toCol; colIndex > fromCol; colIndex--) {
			table.getRow(row).removeCell(colIndex); // use only this for apache poi versions greater than 4.1.1
			// table.getRow(row).getCtRow().removeTc(colIndex); // use this for apache poi
			// versions up to 4.1.1
			// table.getRow(row).removeCell(colIndex);
		}
	}

	static void createFormattedTableCell(XWPFTableCell cell, String text, String fontFamily, int fontSize,
			ParagraphAlignment align) {
		XWPFParagraph paragraph = cell.getParagraphArray(0);
		if (paragraph == null) {
			paragraph = cell.addParagraph();
		}
		paragraph.setIndentationFirstLine(0);
		paragraph.setIndentationLeft(0);

		XWPFRun run = paragraph.createRun();
		run.setFontFamily(fontFamily);
		run.setFontSize(fontSize);
		String[] lines = text.split("\n");
		if (lines.length > 1) {
			run.setText(lines[0], 0);
			for (int i = 1; i < lines.length; i++) {
				XWPFParagraph pnew = cell.addParagraph();
				cell.addParagraph(pnew);
				pnew.setSpacingAfter(0);
				pnew.setSpacingBefore(0);
				XWPFRun run2 = pnew.createRun();
				run2.setText(lines[i], 0);
				run2.setFontFamily(fontFamily);
				run2.setFontSize(fontSize);
				pnew.setAlignment(align);
			}
		} else {
			run.setText(text);
		}
		paragraph.setAlignment(align);
		paragraph.setSpacingBeforeLines(1);
		paragraph.setSpacingAfterLines(1);
		paragraph.setSpacingBefore(1);
		paragraph.setSpacingAfter(1);

		cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);

	}
}
