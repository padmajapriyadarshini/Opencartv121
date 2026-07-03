package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	
	//data provider 1
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException
	{
		String path=".\\testData\\Opencart_LoginData.xlsx";	//taking xlfile fro testdata
		
		ExcelUtility xlutil=new ExcelUtility(path);	//creating an object of utility
		
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1", 1);
		
		String logindata[][]=new String[totalrows][totalcols];	//create a two dimentional array
		
		for(int i=1;i<=totalrows;i++)	//
		{
			for(int j=0;j<totalcols;j++)
			{
				logindata[i-1][j]=xlutil.getCellData("Sheet1",i,j);
			}
		}
		
		return logindata;	//return 2 dimention array
	}
	
}




//
