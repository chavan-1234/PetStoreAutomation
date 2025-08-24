package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserendPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTest {
	
	
	 @Test(priority = 1, dataProvider = "data",dataProviderClass = DataProviders.class)
	public void testpostuser(String userid, String username, String fname, String lname, String useremail, String pwd, String ph){ 
		 
		        User userpayload= new User();
		        
		        userpayload.setId(Integer.parseInt(userid));
		        userpayload.setUsername(username);
		        userpayload.setFirstname(fname);
		        userpayload.setLastname(lname);
		        userpayload.setEmail(useremail);
		        userpayload.setPassword(pwd);
		        userpayload.setPhone(ph);
		        
		        
		             Response     response     = UserendPoints.createUser(userpayload);
		              Assert.assertEquals( response.statusCode() ,200);       
		              
	 }
		
	 
	    @Test (     priority = 2 ,dataProvider = "username" , dataProviderClass = DataProviders.class)
	    
	    public void testdeleteuserbyname(String username) {
	    	
	    	    Response     response     =UserendPoints.deleteUser(username);
	    	    Assert.assertEquals( response.statusCode() ,200);  
	    	
	    }
	 
	}

	
	
	
	
	
	
	
	

