package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class NameBook2 {

    // Method to fetch data from Excel
    public Object[][] getData() throws EncryptedDocumentException, IOException {
        FileInputStream file = new FileInputStream("C:\\Users\\HP\\Desktop\\Sele_Exel\\Book2.xlsx");
        Workbook workBook = WorkbookFactory.create(file);
        Sheet sh = workBook.getSheet("Sheet2");

        int row = sh.getPhysicalNumberOfRows();
        int col = sh.getRow(0).getPhysicalNumberOfCells();
       
        Object[][] obj = new Object[row - 1][col];

        for (int i = 1; i < row; i++) {
            for (int j = 0; j < col; j++) {

            }
        }
        return obj;
    }

//      Reverse string
    	public void reverseString(Object[][] data) {
        for (Object[] row : data) {
            for (Object cell : row) {
                if (cell instanceof String) {
                    String str = (String) cell;
                    String reversed = new StringBuilder(str).reverse().toString();
                    System.out.println("Reversed: " + reversed);
                }
            }
        }
    }

//      Remove duplicate characters from string
    	public void reverseDuplicate(Object[][] data) {
    		for (Object[] row : data) {
    			for (Object cell : row) {
    				if (cell instanceof String) {
    					String str = (String) cell;
    					Set<Character> set = new LinkedHashSet<>();
                    for (char c : str.toCharArray()) {
                        set.add(c);
                    }
                    StringBuilder sb = new StringBuilder();
                    for (char c : set) {
                        sb.append(c);
                    }
                    System.out.println("Without Duplicates: " + sb.toString());
                }
            }
        }
    }

//      Count characters in string
    	public void countCharacters(Object[][] data) {
    		for (Object[] row : data) {
    			for (Object cell : row) {
    				if (cell instanceof String) {
    					String str = (String) cell;
    					System.out.println("Length: " + str.length());
                }
            }
        }
    }
}


