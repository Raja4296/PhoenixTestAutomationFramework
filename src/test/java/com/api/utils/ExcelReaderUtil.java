package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.api.request.model.UserCredentials;

public class ExcelReaderUtil {

	public static Iterator<UserCredentials> loadTestData(String path) {
		// TODO Auto-generated method stub
		InputStream is = Thread.currentThread().getContextClassLoader()
				.getResourceAsStream(path);

		XSSFWorkbook myWb=null;
		try {
			myWb = new XSSFWorkbook(is);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		XSSFSheet mySheet = myWb.getSheet("LoginTestData");
		XSSFRow headerRow;
		XSSFCell myCell;
		
		//store data in ArrayList<UserCredentials>
		headerRow=mySheet.getRow(0);
		
		int usernameIndex = -1;
		int passwordIndex = -1;
		for(Cell c:headerRow) {
			if(c.getStringCellValue().trim().equalsIgnoreCase("username")) {
				usernameIndex = c.getColumnIndex();
			}
			
			if(c.getStringCellValue().trim().equalsIgnoreCase("password")) {
				passwordIndex= c.getColumnIndex();
			}
		}
		
		int lastRowIndex=mySheet.getLastRowNum();
		XSSFRow myRow = null;
		ArrayList<UserCredentials> userCredsList = new ArrayList<UserCredentials>();
		for(int rowIndex=1; rowIndex<=lastRowIndex; rowIndex++) {
				
			UserCredentials userCreds = new UserCredentials(mySheet.getRow(rowIndex).getCell(usernameIndex).toString(),
					mySheet.getRow(rowIndex).getCell(passwordIndex).toString());
			userCredsList.add(userCreds);
		}
		return userCredsList.iterator();
		

//		int lastRowIndex = mySheet.getLastRowNum();
//		XSSFRow rowHeader = mySheet.getRow(0);
//		int lastCellIndex = rowHeader.getLastCellNum() - 1;
//
//		for (int i = 0; i <= lastRowIndex; i++) {
//			for (int j = 0; j <= lastCellIndex; j++) {
//				System.out.println(mySheet.getRow(i).getCell(j));
//			}
//		}	
		
	}
}