package api.utilities;



	import java.io.FileInputStream;
	import java.io.IOException;
	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class Excelutility {

	    private String filePath;

	    public Excelutility(String filePath) {
	        this.filePath = filePath;
	    }

	    // Get total rows (excluding header)
	    public int getRowCount(String sheetName) throws IOException {
	        FileInputStream fis = new FileInputStream(filePath);
	        Workbook workbook = new XSSFWorkbook(fis);
	        Sheet sheet = workbook.getSheet(sheetName);
	        int rowCount = sheet.getLastRowNum();  // zero-based
	        workbook.close();
	        fis.close();
	        return rowCount;
	    }

	    // Get total columns in a row
	    public int getColumnCount(String sheetName, int rowIndex) throws IOException {
	        FileInputStream fis = new FileInputStream(filePath);
	        Workbook workbook = new XSSFWorkbook(fis);
	        Sheet sheet = workbook.getSheet(sheetName);
	        Row row = sheet.getRow(rowIndex);
	        int colCount = row.getLastCellNum();
	        workbook.close();
	        fis.close();
	        return colCount;
	    }

	    // Get single cell value
	    public String getCellData(String sheetName, int rowIndex, int colIndex) throws IOException {
	        FileInputStream fis = new FileInputStream(filePath);
	        Workbook workbook = new XSSFWorkbook(fis);
	        Sheet sheet = workbook.getSheet(sheetName);
	        Row row = sheet.getRow(rowIndex);
	        Cell cell = row.getCell(colIndex);

	        String data = "";
	        if (cell != null) {
	            switch (cell.getCellType()) {
	                case STRING:
	                    data = cell.getStringCellValue();
	                    break;
	                case NUMERIC:
	                    data = String.valueOf((int) cell.getNumericCellValue());
	                    break;
	                case BOOLEAN:
	                    data = String.valueOf(cell.getBooleanCellValue());
	                    break;
	                default:
	                    data = "";
	            }
	        }

	        workbook.close();
	        fis.close();
	        return data;
	    }

	    // Get entire sheet data (for DataProvider)
	    public Object[][] getSheetData(String sheetName) throws IOException {
	        FileInputStream fis = new FileInputStream(filePath);
	        Workbook workbook = new XSSFWorkbook(fis);
	        Sheet sheet = workbook.getSheet(sheetName);

	        int rowCount = sheet.getLastRowNum();      // excluding header
	        int colCount = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rowCount][colCount];

	        for (int i = 1; i <= rowCount; i++) {   // start from row 1 (skip header)
	            Row row = sheet.getRow(i);
	            for (int j = 0; j < colCount; j++) {
	                Cell cell = row.getCell(j);
	                if (cell == null) {
	                    data[i - 1][j] = "";
	                } else if (cell.getCellType() == CellType.STRING) {
	                    data[i - 1][j] = cell.getStringCellValue();
	                } else if (cell.getCellType() == CellType.NUMERIC) {
	                    data[i - 1][j] = String.valueOf((int) cell.getNumericCellValue());
	                } else if (cell.getCellType() == CellType.BOOLEAN) {
	                    data[i - 1][j] = String.valueOf(cell.getBooleanCellValue());
	                } else {
	                    data[i - 1][j] = "";
	                }
	            }
	        }

	        workbook.close();
	        fis.close();
	        return data;
	    }
	}



