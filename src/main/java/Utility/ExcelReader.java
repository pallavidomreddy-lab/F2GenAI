package Utility;

import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelReader {

	private static final Logger logger = LoggerFactory.getLogger(ExcelReader.class);
	private Workbook workbook;

	public ExcelReader(String filePath) {
		try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
			this.workbook = WorkbookFactory.create(fileInputStream);
			logger.info("Excel file loaded successfully: {}", filePath);
		} catch (IOException e) {
			logger.error("Failed to initialize ExcelReader: {}", e.getMessage(), e);
			throw new RuntimeException("Failed to initialize ExcelReader: " + e.getMessage(), e);
		}
	}

	/**
	 * The method returns a list of maps i.e. rows. keys are column headers and the values are cell values.
	 * @param sheetName
	 * @return Rows Map with Key as column header and Values are values
	 */
	public List<Map<String, String>> getRowsBasedOnHeaders(String sheetName) {
		List<Map<String, String>> rowsData = new ArrayList<>();
		Sheet sheet = null;

		try {
			sheet = workbook.getSheet(sheetName);

			if (sheet == null) {
				String message = "Sheet not found: " + sheetName;
				logger.error(message);
				throw new IllegalArgumentException(message);
			}

			Row headerRow = sheet.getRow(0);
			if (headerRow == null) {
				String message = "Header row not found.";
				logger.error(message);
				throw new IllegalArgumentException(message);
			}

			List<String> headers = new ArrayList<>();
			for (Cell cell : headerRow) {
				headers.add(cell.toString());
			}

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null) continue;

				Map<String, String> rowData = new LinkedHashMap<>();
				for (int j = 0; j < headers.size(); j++) {
					Cell cell = row.getCell(j, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
					rowData.put(headers.get(j), cell != null ? cell.toString() : "");
				}
				rowsData.add(rowData);
			}

			logger.info("Data successfully read from sheet: {}", sheetName);
		} catch (IllegalArgumentException e) {
			logger.error("Error reading Excel sheet or headers: {}", e.getMessage(), e);
			throw new RuntimeException("Error reading Excel sheet or headers: " + e.getMessage(), e);
		} catch (Exception e) {
			logger.error("Unexpected error while reading Excel sheet: {}", e.getMessage(), e);
			throw new RuntimeException("Unexpected error while reading Excel sheet: " + e.getMessage(), e);
		}

		return rowsData;
	}

	public void close() {
		if (workbook != null) {
			try {
				workbook.close();
				logger.info("Excel workbook closed successfully.");
			} catch (IOException e) {
				logger.error("Failed to close Excel workbook: {}", e.getMessage(), e);
				throw new RuntimeException("Failed to close Excel workbook: " + e.getMessage(), e);
			}
		}
	}
}
