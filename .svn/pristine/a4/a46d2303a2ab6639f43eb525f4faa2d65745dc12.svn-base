package com.indosakura.employeeskillsheet.service;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;


public interface ExcelService {

	byte[] generateAndAddDataToCells(String empId) throws EncryptedDocumentException, IOException, InvalidFormatException;

	byte[] generateAndAddDataToCellsForOutemp(String outemployeeId) throws IOException;

}
