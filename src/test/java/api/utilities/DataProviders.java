package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
   
	   @DataProvider(name="data")
	public String [][] getalldata() throws IOException{
		
		   // path of the excel file
		    String path  =System.getProperty("user.dir")+ "//testdata//userdata.xlsx";
		    
		    Excelutility xl=new Excelutility(path);
		            int rownum   = xl.getRowCount("sheet1");
		            
		                 int  colcount  =   xl.getColumnCount("sheet1", 1);
		    		  String apidata [][]=new String[rownum][colcount];
		    		  
		    		    for(int i=1; i<=rownum; i++) {
		    		    	
		    		    	for(int j=0; j<colcount; j++) {
		    		    		
		    		    		   xl.getCellData("sheet1", i, j);
		    		    		   
		    		    	}
		    		    }
		    		return apidata;
		    		
		    		  
	}
	    @ DataProvider(  name ="username")
	      public String [] getusernames() throws IOException {
	    	  String path  =System.getProperty("user.dir")+ "//testdata//userdata.xlsx";
	    	  
	    	  Excelutility xl= new Excelutility(path);
	    	    int rownum =  xl.getRowCount("sheet1");
	    	      
	    	    String apidata[]= new String[rownum];
	    	    
	    	    for(int i=0; i<=rownum; i++) {
	    	    	       apidata[i-1] =xl.getCellData("sheet1", i, 1);
	    	    }
	    	    
	    	    
	    	         return apidata;
	    	         
	    	  		
	      }
}
