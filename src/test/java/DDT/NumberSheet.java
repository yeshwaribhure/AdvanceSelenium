package DDT;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.testng.annotations.Test;



public class NumberSheet {


	public static void checkEvenOdd() throws EncryptedDocumentException, IOException {
        FileInputStream file = new FileInputStream("C:\\Users\\HP\\Desktop\\Sele_Exel\\Book1.xlsx");
        Workbook workBook = WorkbookFactory.create(file);
        Sheet sh = workBook.getSheet("Sheet1");

        int row = sh.getPhysicalNumberOfRows();
        int col = sh.getRow(0).getPhysicalNumberOfCells();

        String[][] str = new String[row][col];

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                str[i-1][j]=sh.getRow(i).getCell(j).toString();
                  
                float temp = Float.parseFloat(str[i][j]);
                if(temp % 2==0) {
                	System.out.println("even "+temp);
                }
                else {
                	System.out.println("odd "+temp);
                }
                
            }
        }
        
    }

//    evenodd
//    @Test
//    public void EvenOdd() {
//        int n = 3;
//		int num = n;
//        if (num % 2 == 0) {
//            System.out.println("Even");
//        } else {	
//            System.out.println("Odd");
//        }
//    }

//    prime
    @Test
    public void Prime() {
        int num = 7;
        int dev= 2;
        while(num>dev) {
        	if(num%dev==0) {
        		break;
        	}
        	dev++;
        }
        if (num == dev) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}