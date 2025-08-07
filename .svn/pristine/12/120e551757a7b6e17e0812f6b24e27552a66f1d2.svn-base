package com.indosakura.employeeskillsheet.service.impl;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.xwpf.usermodel.IBodyElement;
//import org.apache.pdfbox.pdmodel.PDPageContentStream;
//import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBorder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcBorders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBorder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTextAlignment;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STVerticalJc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class NewReportGen {
	@Autowired
	EmployeeRepository employeeRepository;

//	public byte[] convert() throws Exception {
//
//		XWPFDocument document = generateResumeRepoort();
//
//		PdfOptions options = PdfOptions.create();
//		ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
//
//		PDDocument pdfDocument = new PDDocument();
//		PDPage pdfPage = new PDPage(PDRectangle.A4); // Use A4 size or adjust as needed
//		pdfDocument.addPage(pdfPage);
//        PDType1Font font = PDType1Font.HELVETICA_BOLD;
//
//		PDPageContentStream contentStream = new PDPageContentStream(pdfDocument, pdfPage);
//		contentStream.setFont(font, 12);
//
//		float yStart = pdfPage.getMediaBox().getHeight() - 50;
//
//		for (XWPFParagraph paragraph : document.getParagraphs()) {
//			contentStream.beginText();
//			contentStream.newLineAtOffset(50, yStart);
//			contentStream.showText(paragraph.getText().replace("\n", "").replace("\r", ""));
//			contentStream.endText();
//			yStart -= 14; // Adjust line spacing
//		}
//
//		// Iterate through the tables in the XWPF document and add them to the PDF
//		for (XWPFTable table : document.getTables()) {
//			drawTable(contentStream, 50, yStart - 20, table);
//			yStart -= (table.getNumberOfRows() * 20) + 20; // Adjust vertical position
//		}
//
//		contentStream.close();
//		pdfDocument.save(arrayOutputStream);
//		pdfDocument.close();
//
////		PdfConverter.getInstance().convert(document , arrayOutputStream , options);
//		System.out.println(arrayOutputStream);
//		byte[] i = arrayOutputStream.toByteArray();
//		return i;
//
//	}
	 private static int getMaxNumCols(XWPFTable table) {
	        int maxNumCols = 0;
	        for (XWPFTableRow row : table.getRows()) {
	            int numCols = row.getTableCells().size();
	            if (numCols > maxNumCols) {
	                maxNumCols = numCols;
	            }
	        }
	        return maxNumCols;
	    }
	public byte[] convert() throws Exception {

		XWPFDocument document = generateResumeRepoort();
        List<XWPFParagraph> paragraphs = document.getParagraphs();
        ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
        // Open PDF file
        Document pdfDocument = new Document();
        PdfWriter.getInstance(pdfDocument, arrayOutputStream);
        pdfDocument.open();

        // Write content of DOCX file to PDF file
        for (IBodyElement element : document.getBodyElements()) {
            if (element instanceof XWPFParagraph) {
                XWPFParagraph paragraph = (XWPFParagraph) element;
                pdfDocument.add(new Paragraph(paragraph.getText()));
            } else if (element instanceof XWPFTable) {
                XWPFTable table = (XWPFTable) element;
                addTableToDocument(table, pdfDocument);
            }
        }
        document.close();
        pdfDocument.close();
        byte[] i = arrayOutputStream.toByteArray();
        arrayOutputStream.close();
        return i;
//		try {
//
//			ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
//			// Create a new document
//			PdfOptions pdfOptions = PdfOptions.create();
//			XWPFDocument document = generateResumeRepoort();
//			PdfConverter.getInstance().convert(document, arrayOutputStream, pdfOptions);
//			document.close();
//			System.out.println(arrayOutputStream);
//			byte[] i = arrayOutputStream.toByteArray();
//			arrayOutputStream.close();
//			return i;
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return null;
	}
	private static void addTableToDocument(XWPFTable table, Document document) throws DocumentException {
        int maxNumCols = getMaxNumCols(table);
        PdfPTable pdfTable = new PdfPTable(maxNumCols);
        for (XWPFTableRow row : table.getRows()) {
            int numCols = row.getTableCells().size();
            for (int i = 0; i < maxNumCols; i++) {
                PdfPCell pdfCell;
                if (i < numCols) {
                    XWPFTableCell cell = row.getCell(i);
                    pdfCell = new PdfPCell(new Phrase(cell.getText()));
                } else {
                    pdfCell = new PdfPCell(new Phrase(""));
                }
                pdfTable.addCell(pdfCell);
            }
        }
        document.add(pdfTable);
    }
//	private void drawTable(PDPageContentStream contentStream, float x, float y, XWPFTable table) throws IOException {
//		float margin = 50;
//		float yStart = y;
//		int rows = table.getNumberOfRows();
//		int cols = table.getRow(0).getTableCells().size();
//		float tableWidth = 500; // Adjust as needed
//		float tableHeight = 20 * rows;
//		float colWidth = tableWidth / (float) cols;
//		float cellMargin = 5f;
//
//		for (int i = 0; i < rows; i++) {
//			yStart -= tableHeight;
//			XWPFTableRow row = table.getRow(i);
//			for (int j = 0; j < cols; j++) {
//				float nextX = x + j * colWidth;
//				String text = row.getCell(j).getText();
//				contentStream.beginText();
//				contentStream.setFont(PDType1Font.HELVETICA, 12);
//				contentStream.newLineAtOffset(nextX + cellMargin, yStart - cellMargin);
//				contentStream.showText(text);
//				contentStream.endText();
//			}
//		}
//	}

	public XWPFDocument generateResumeRepoort() {

		EmployeeMaster e = employeeRepository.findById(4l);
		if (e != null)
			try (XWPFDocument document = new XWPFDocument()) {
//				document.createStyles();
//				document.createHeader(null);
//				document.createFooter(null);
				
				// Create a new document
				XWPFParagraph paragraph = document.createParagraph();
				paragraph.setStyle("Heading1");
				XWPFRun run = paragraph.createRun();
				run.setStyle("Heading1");
				run.setText("Report Title");
				createTableForBasicInfo(document, e);

				document.createParagraph().createRun().addBreak();
				if (e.getWorkHistoryMaster().stream()
						.filter(i -> (i.getInstituteName() != null && !i.getInstituteName().isEmpty()))
						.collect(Collectors.toList()).size() > 0) {
					createTableForEducationalDetails(document,
							e.getWorkHistoryMaster().stream()
									.filter(i -> (i.getInstituteName() != null && !i.getInstituteName().isEmpty()))
									.collect(Collectors.toList()));

					document.createParagraph().createRun().addBreak();
				}
				if (e.getSkillsMaster().stream()
						.filter(i -> (i.getLanguageType() != null && !i.getLanguageType().isEmpty()))
						.collect(Collectors.toList()).size() > 0) {
					createTableForLanguageSkill(document,
							e.getSkillsMaster().stream()
									.filter(i -> (i.getLanguageType() != null && !i.getLanguageType().isEmpty()))
									.collect(Collectors.toList()));

					document.createParagraph().createRun().addBreak();
				}
				if (e.getSkillsMaster().stream().filter(i -> (i.getTechType() != null && !i.getTechType().isEmpty()))
						.collect(Collectors.toList()).size() > 0) {
					createTableForTechnicalSkill(document,
							e.getSkillsMaster().stream()
									.filter(i -> (i.getTechType() != null && !i.getTechType().isEmpty()))
									.collect(Collectors.toList()));
				}
				document.createParagraph().createRun().addBreak();
//
				document.createParagraph().createRun().addBreak();
				if (e.getWorkHistoryMaster().stream()
						.filter(i -> (i.getProjectName() != null && !i.getProjectName().isEmpty()))
						.collect(Collectors.toList()).size() > 0) {
					createTableForWorkExperience(document,
							e.getWorkHistoryMaster().stream()
									.filter(i -> (i.getProjectName() != null && !i.getProjectName().isEmpty()))
									.collect(Collectors.toList()));
				}
				// Save the document to a file
				ByteArrayOutputStream out = new ByteArrayOutputStream();
				document.write(out);
				document.close();
				return document;

			} catch (Exception execption) {
				execption.printStackTrace();
			}
		return null;

	}

	/**
	 * @param document
	 * @param list
	 * @return
	 */
	private void createTableForWorkExperience(XWPFDocument document, List<WorkHistoryMaster> list) {
		// Create a new table with 7 rows and 4 columns
		Integer x = 1;
		for (WorkHistoryMaster workHistoryMaster : list) {
			XWPFTable table = document.createTable(7, 9);
			table.getCTTbl().addNewTblGrid();
			// Set table width
			CTTblPr tblPr = table.getCTTbl().getTblPr();
			CTTblWidth tblWidth = tblPr.addNewTblW();
			tblWidth.setType(STTblWidth.PCT);
			tblWidth.setW(BigInteger.valueOf(100 * 50)); // Set the table width

			// Merge cells vertically in the first column for rows 1 to 6
			for (int row = 1; row < 7; row++) {
				XWPFTableCell cell = table.getRow(row).getCell(0);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();
				if (row == 0) {
					tcPr.addNewVMerge().setVal(STMerge.RESTART);
				} else {
					tcPr.addNewVMerge().setVal(STMerge.CONTINUE);
				}

			}

			// Merge cells horizontally in the first row starting from the second column
			for (int col = 1; col < 9; col++) { // Start from column index 1
				XWPFTableCell cell = table.getRow(0).getCell(col);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				if (col == 1) {
					tcPr.addNewHMerge().setVal(STMerge.RESTART);
				} else {
					tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
				}
			}

			int columnIndex = 0; // Index of the column to set width for
			int widthInTwips = (int) (1.05 * 567); // Convert cm to twips (1 cm = 567 twips)

			// Set the width of the specified column from the 1st row to the 7th row
			for (int row = 1; row < 7; row++) {
				XWPFTableCell cell = table.getRow(row).getCell(columnIndex);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				tblWidth = tcPr.addNewTcW();
				tblWidth.setW(BigInteger.valueOf(widthInTwips));
				tblWidth.setType(STTblWidth.DXA);
			}

			columnIndex = 1; // Index of the column to set width for
			widthInTwips = (int) (3.25 * 567); // Convert cm to twips (1 cm = 567 twips)

			// Set the width of the specified column from the 2nd row to the 7th row
			for (int row = 1; row < 7; row++) {
				XWPFTableCell cell = table.getRow(row).getCell(columnIndex);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				tblWidth = tcPr.addNewTcW();
				tblWidth.setW(BigInteger.valueOf(widthInTwips));
				tblWidth.setType(STTblWidth.DXA);
			}

			// Merge cells horizontally in the second row starting from the second column
//		for (int col = 2; col < 9; col++) { // Start from column index 1
//			XWPFTableCell cell = table.getRow(1).getCell(col);
//			CTTcPr tcPr = cell.getCTTc().addNewTcPr();
//
//			if (col == 2) {
//				tcPr.addNewHMerge().setVal(STMerge.RESTART);
//			} else {
//				tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
//			}
//		}

			// Merge cells horizontally in the fourth row starting from the second column
			for (int col = 2; col < 9; col++) { // Start from column index 1
				XWPFTableCell cell = table.getRow(4).getCell(col);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				if (col == 2) {
					tcPr.addNewHMerge().setVal(STMerge.RESTART);
				} else {
					tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
				}
			}

			// Merge cells horizontally in the fourth row starting from the second column
			for (int col = 2; col < 9; col++) { // Start from column index 1
				XWPFTableCell cell = table.getRow(5).getCell(col);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				if (col == 2) {
					tcPr.addNewHMerge().setVal(STMerge.RESTART);
				} else {
					tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
				}
			}

			// Merge cells horizontally in the fourth row starting from the second column
			for (int col = 2; col < 9; col++) { // Start from column index 1
				XWPFTableCell cell = table.getRow(6).getCell(col);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				if (col == 2) {
					tcPr.addNewHMerge().setVal(STMerge.RESTART);
				} else {
					tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
				}
			}

			// Merge cells horizontally in the second row (Overview) starting from the
			// second column
			for (int col = 2; col < 9; col++) { // Start from column index 1
				XWPFTableCell cell = table.getRow(2).getCell(col);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				if (col == 2) {
					tcPr.addNewHMerge().setVal(STMerge.RESTART);
				} else {
					tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
				}
			}

			// Merge cells horizontally in the fourth row starting from the third column
			for (int col = 3; col < 5; col++) { // Start from column index 2
				XWPFTableCell cell = table.getRow(3).getCell(col);
				CTTcPr tcPr = cell.getCTTc().addNewTcPr();

				if (col == 3) {
					tcPr.addNewHMerge().setVal(STMerge.RESTART);
				} else {
					tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
				}
				// Set the width of the merged cell to 2.25 cm
				widthInTwips = (int) (2.25 * 567); // Convert cm to twips (1 cm = 567 twips)
				tblWidth = tcPr.addNewTcW();
				tblWidth.setW(BigInteger.valueOf(widthInTwips));
				tblWidth.setType(STTblWidth.DXA);
			}

			// Merge cells horizontally in the second column for row 6
			XWPFTableCell cell = table.getRow(0).getCell(1);
			CTTcPr tcPr = cell.getCTTc().addNewTcPr();
			tcPr.addNewHMerge().setVal(STMerge.RESTART);

			// Add content to the merged cells
			table.getRow(0).getCell(0).setText("Sl. No.");
			table.getRow(0).getCell(1).setText("Work Description");
			table.getRow(1).getCell(0).setText(x.toString());
			table.getRow(1).getCell(1).setText("Time Period");
			table.getRow(1).getCell(2)
					.setText(workHistoryMaster.getProjectTimeFrom() != null
							? workHistoryMaster.getProjectTimeFrom().toString()
							: " ");
			table.getRow(1).getCell(3).setText("  ~  ");
			table.getRow(1).getCell(4)
					.setText(workHistoryMaster.getProjectTimeTo() != null
							? workHistoryMaster.getProjectTimeTo().toString()
							: " ");
			table.getRow(1).getCell(6).setText("Industry/Business");
			table.getRow(1).getCell(7).setText(
					workHistoryMaster.getIndustry() != null ? workHistoryMaster.getIndustry().toString() : " ");
			table.getRow(2).getCell(1).setText("Overview");
			table.getRow(2).getCell(2)
					.setText(workHistoryMaster.getProjectDetail() != null
							? workHistoryMaster.getProjectDetail().toString()
							: " ");
			table.getRow(3).getCell(1).setText("Framework");
			table.getRow(3).getCell(2).setText("Role");
			table.getRow(3).getCell(3)
					.setText(workHistoryMaster.getRole() != null ? workHistoryMaster.getRole().toString() : " ");
			table.getRow(3).getCell(5).setText("No. of People");
			table.getRow(3).getCell(6)
					.setText(workHistoryMaster.getNumberOfPeople() != null
							? workHistoryMaster.getNumberOfPeople().toString()
							: " ");
			table.getRow(3).getCell(7).setText("Work Place");
			table.getRow(3).getCell(8).setText(
					workHistoryMaster.getWorkPlace() != null ? workHistoryMaster.getWorkPlace().toString() : " ");
			table.getRow(4).getCell(1).setText("Work In-charge");
			if (workHistoryMaster.getSalesManagerId() != null) {
				EmployeeMaster l = employeeRepository
						.findById(Long.parseLong(workHistoryMaster.getSalesManagerId().toString()));
				String firstName = l.getFirstName();
				String middleName = l.getMiddleName() != null ? l.getMiddleName() : "";
				String lastName = l.getLastName() != null ? l.getLastName() : "";
				table.getRow(3).getCell(2)
						.setText(l.getFirstName() != null ? firstName + " " + middleName + " " + lastName : " ");
			}
			table.getRow(5).getCell(1).setText("Work Environment");
			table.getRow(5).getCell(2).setText(
					workHistoryMaster.getIndustry() != null ? workHistoryMaster.getIndustry().toString() : " ");
			table.getRow(6).getCell(1).setText("Details");
			table.getRow(6).getCell(2)
					.setText(workHistoryMaster.getTechnicalDescription() != null
							? workHistoryMaster.getTechnicalDescription().toString()
							: " ");

			// Adjust cell properties and apply borders
			for (int row = 0; row < 7; row++) {
				for (int col = 0; col < 9; col++) {
					cell = table.getRow(row).getCell(col);
					CTTc cttc = cell.getCTTc();
					tcPr = cttc.addNewTcPr();
					tcPr.addNewVAlign().setVal(STVerticalJc.CENTER);
					cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);

					CTTcBorders borders = tcPr.addNewTcBorders();
					CTBorder topBorder = borders.addNewTop();
					topBorder.setVal(STBorder.SINGLE);
					topBorder.setSz(BigInteger.valueOf(2)); // Border size in points

					CTBorder bottomBorder = borders.addNewBottom();
					bottomBorder.setVal(STBorder.SINGLE);
					bottomBorder.setSz(BigInteger.valueOf(2));

					CTBorder leftBorder = borders.addNewLeft();
					leftBorder.setVal(STBorder.SINGLE);
					leftBorder.setSz(BigInteger.valueOf(2));

					CTBorder rightBorder = borders.addNewRight();
					rightBorder.setVal(STBorder.SINGLE);
					rightBorder.setSz(BigInteger.valueOf(2));
				}
			}
			x++;
		}
	}

	private XWPFTable createTableForTechnicalSkill(XWPFDocument document, List<SkillsMaster> list) {
		int numRows = list.size() + 1;
		int numCols = 5;
		XWPFTable table = document.createTable(numRows, numCols);
		table.getCTTbl().addNewTblGrid();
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
						run.setText("Type");
					} else if (row == 0 && col == 1) {
						run.setText("Skill Name");
					} else if (row == 0 && col == 2) {
						run.setText("Level");
					} else if (row == 0 && col == 3) {
						run.setText("Experience");
					} else if (row == 0 && col == 4) {
						run.setText("Qualifications");
					} else {
						run.setText(" ");
					}
					if (row > 0 && list.get(row - 1).getTechType() != null
							&& !list.get(row - 1).getTechType().isEmpty()) {
						if (col == 0) {
							run.setText(list.get(row - 1).getTechType());
						}
						if (col == 1) {
							run.setText(list.get(row - 1).getTechSkillName() != null
									&& !list.get(row - 1).getTechSkillName().isEmpty()
											? list.get(row - 1).getTechSkillName()
											: " ");
						}
						if (col == 2) {
							run.setText(list.get(row - 1).getTechLevel() != null
									&& !list.get(row - 1).getTechLevel().isEmpty() ? list.get(row - 1).getTechLevel()
											: " ");
						}
						if (col == 3) {
							run.setText(list.get(row - 1).getTechExperienece() != null
									&& !list.get(row - 1).getTechExperienece().isEmpty()
											? list.get(row - 1).getTechExperienece()
											: " ");
						}
						if (col == 4) {
							run.setText(list.get(row - 1).getTechDegree() != null
									&& !list.get(row - 1).getTechDegree().isEmpty() ? list.get(row - 1).getTechDegree()
											: " ");
						}
					}

					// Set text alignment to center both vertically and horizontally
					paragraph.setAlignment(ParagraphAlignment.CENTER);
					paragraph.setStyle(fontFamily);
					cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
				}
			}
		}
		return table;

	}

	private XWPFTable createTableForLanguageSkill(XWPFDocument document, List<SkillsMaster> list) {
		int numRows = list.size() + 1;
		int numCols = 5;
		XWPFTable table = document.createTable(numRows, numCols);
		table.getCTTbl().addNewTblGrid();
		// Create the language skills rating legend
		XWPFParagraph legendParagraph = document.createParagraph();
		legendParagraph.setStyle("Heading1");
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
						run.setText("Degree Certification (if any)");
					} else {
						run.setText(" ");
					}

					// Dheeraj
					if (row > 0 && list.get(row - 1).getLanguageType() != null
							&& !list.get(row - 1).getLanguageType().isEmpty()) {
						if (col == 0) {
							run.setText(list.get(row - 1).getLanguageType());
						}
						if (col == 1) {
							run.setText(
									list.get(row - 1).getSpeaking() != null ? list.get(row - 1).getSpeaking().toString()
											: " ");
						}
						if (col == 2) {
							run.setText(
									list.get(row - 1).getReading() != null ? list.get(row - 1).getReading().toString()
											: " ");
						}
						if (col == 3) {
							run.setText(
									list.get(row - 1).getWriting() != null ? list.get(row - 1).getWriting().toString()
											: " ");
						}
						if (col == 4) {
							run.setText(list.get(row - 1).getDegreeCertification() != null
									&& !list.get(row - 1).getDegreeCertification().isEmpty()
											? list.get(row - 1).getDegreeCertification().toString()
											: " ");
						}
					}
					// Dheeraj
					// Set text alignment to center both vertically and horizontally
					paragraph.setAlignment(ParagraphAlignment.CENTER);
					cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
				}
			}
		}
		return table;
	}

	/**
	 * @param document
	 * @param e
	 * @return
	 */
	private XWPFTable createTableForEducationalDetails(XWPFDocument document, List<WorkHistoryMaster> list) {
		int numRows = list.size() + 1;
		int numCols = 3;
		XWPFTable table = document.createTable(numRows, numCols);
		table.getCTTbl().addNewTblGrid();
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
					run.setStyle("Heading1");
					// Set text size and font
					run.setFontSize(textSize);
					run.setFontFamily(fontFamily);

					cell.setColor("D2EAF1");
					run.setBold(false);

					if (row == 0 && col == 0) {
						run.setText("Institute Name");
					} else if (row == 0 && col == 1) {
						run.setText("Major");
					} else if (row == 0 && col == 2) {
						run.setText("Year Of Passing");
					} else {
						run.setText(" ");
					}

					// Dheeraj
					if (row > 0 && list.get(row - 1).getInstituteName() != null
							&& !list.get(row - 1).getInstituteName().isEmpty()) {
						if (col == 0) {
							run.setText(list.get(row - 1).getInstituteName());
						}
						if (col == 1) {
							run.setText(list.get(row - 1).getMajor() != null && !list.get(row - 1).getMajor().isEmpty()
									? list.get(row - 1).getMajor()
									: " ");
						}
						if (col == 2) {
							run.setText(list.get(row - 1).getYearOfPassing() != null
									? list.get(row - 1).getYearOfPassing().toString()
									: " ");
						}
					}
					// Dheeraj
					// Set text alignment to center both vertically and horizontally
					paragraph.setAlignment(ParagraphAlignment.CENTER);
					paragraph.setStyle("Heading1");
					cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
				}
			}
		}
		return table;
	}

	/**
	 * @param document
	 * @param e
	 * @return
	 */
	private XWPFTable createTableForBasicInfo(XWPFDocument document, EmployeeMaster e) {
		int numRows = 3;
		int numCols = 8;
		XWPFTable table = document.createTable(numRows, numCols);
		table.getCTTbl().addNewTblGrid();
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
					run.setStyle("Heading1");

					// Set text size and font
					run.setFontSize(textSize);
					run.setFontFamily(fontFamily);

					cell.setColor("D2EAF1");
					run.setBold(false);

					if (row == 0 && col == 0) {
						run.setText("Name(Furigana)");
					} else if (row == 1 && col == 0) {
						run.setText("Name");
					} else if (row == 2 && col == 0) {
						run.setText("Address");
					} else if (row == 0 && col == 2) {
						run.setText("Gender");
					} else if (row == 1 && col == 2) {
						run.setText("Experience");
					} else if (row == 2 && col == 3) {
						run.setText("Nearest Station");
					} else if (row == 0 && col == 4) {
						run.setText("Age");
					} else if (row == 0 && col == 6) {
						run.setText("Nationality");

					} else if (row == 1 && col == 6) {
						run.setText("In Japan");
					} else if (row == 2 && col == 6) {
						run.setText("Available From");
					} else {
						run.setText(" ");
					}

					// Dheeraj
					if (row == 0 && col == 1) {
						String firstName = e.getFirstName() != null && !e.getFirstName().isEmpty() ? e.getFirstName()
								: " ";
						String middleName = e.getMiddleName() != null && !e.getMiddleName().isEmpty()
								? e.getMiddleName()
								: " ";
						String lastName = e.getLastName() != null && !e.getLastName().isEmpty() ? e.getLastName() : " ";
						run.setText(firstName + " " + middleName + " " + lastName);
					} else if (row == 0 && col == 5) {
						run.setText(e.getAge() != null ? e.getAge().toString() : "   ");
					} else if (row == 0 && col == 3) {
						run.setText(e.getGender() != null && !e.getGender().isEmpty() ? e.getGender() : "   ");
					} else if (row == 0 && col == 7) {
						run.setText(e.getNationality() != null && !e.getNationality().isEmpty() ? e.getNationality()
								: "   ");
					} else if (row == 1 && col == 1) {
						String firstName = e.getFirstName() != null && !e.getFirstName().isEmpty() ? e.getFirstName()
								: " ";
						String middleName = e.getMiddleName() != null && !e.getMiddleName().isEmpty()
								? e.getMiddleName()
								: " ";
						String lastName = e.getLastName() != null && !e.getLastName().isEmpty() ? e.getLastName() : " ";
						run.setText(firstName + " " + middleName + " " + lastName);
					} else if (row == 1 && col == 3) {
						run.setText(e.getCurrent_experience() != null && !e.getCurrent_experience().isEmpty()
								? e.getCurrent_experience()
								: "  ");
					} else if (row == 1 && col == 7) {
						run.setText(e.getInJapan() != null && !e.getInJapan().isEmpty() ? e.getInJapan() : "  ");
					} else if (row == 2 && col == 1) {
						run.setText(e.getAddress() != null && !e.getAddress().isEmpty() ? e.getAddress() : "  ");
					} else if (row == 2 && col == 3) {
						run.setText(e.getNearestStation() != null && !e.getNearestStation().isEmpty()
								? e.getNearestStation()
								: "  ");
					} else if (row == 2 && col == 4) {
						run.setText(e.getNearestStation() != null && !e.getNearestStation().isEmpty()
								? e.getNearestStation()
								: "  ");
					} else if (row == 2 && col == 7) {
						run.setText(e.getAvailableFrom() != null ? e.getAvailableFrom().toString() : "  ");
					}
					// Dheeraj
					// Set text alignment to center both vertically and horizontally
					paragraph.setAlignment(ParagraphAlignment.CENTER);
					paragraph.setStyle("Heading1");
					cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
				}
			}
		}
		return table;
	}
}
