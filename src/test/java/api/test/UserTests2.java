package api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.google.gson.JsonObject;

import api.endpoints.UserendPoints;
import api.endpoints.UserendPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests2 {

	
	
	  Faker faker;
	  User userPayload;
	  public Logger logger;
	  
	    @BeforeClass
	
	  public void setUp() {
	    	
	    	 faker=new Faker();
	    	  userPayload=new User();
	    	  
	    	  userPayload.setId(faker.idNumber().hashCode());
	    	  userPayload.setUsername(faker.name().username());
	    	  userPayload.setFirstname(faker.name().firstName());
	    	  userPayload.setLastname(faker.name().lastName());
		       userPayload.setEmail(faker.internet().safeEmailAddress());
		       userPayload.setPassword(faker.internet().password(5,10));
		       userPayload.setPhone(faker.phoneNumber().cellPhone());
		       
		       logger= LogManager.getLogger(this.getClass());
		       
		       
	  }
	    
	    
	    @Test(priority = 1)
	    
	    public void  testpostUser() {
	    	
	    	logger.info("*********** creating user ************");
	    	        Response response = UserendPoints2.createUser(userPayload);
	    	         response.then().log().all();
	    	        
	    	        Assert.assertEquals(response.getStatusCode(), 200);
	    	        logger.info("*********** user is created  ************");
	    }
	    
	         @Test(priority = 2)
	         
	         public void testgetUserByname() {
	        	 
	        	 logger.info("*********** reading  user info ************");
	        	     Response response = UserendPoints2.readUser( this.userPayload.getUsername() );
	        	     response.then().log().all();
	        	     //Assert.assertEquals(response.getStatusCode(), 200);
	        	     logger.info("***********  user info is displayed ************");
	         }
	     
	    
	         @Test(priority = 3)
	         
	         public void testUserupdateByname() {
	        	 logger.info("*********** updating user ************");
	        	 
	        	 userPayload.setFirstname(faker.name().firstName());
		    	  userPayload.setLastname(faker.name().lastName());
			       userPayload.setEmail(faker.internet().safeEmailAddress());
			       
			       Response response  =UserendPoints2.updateuser(this.userPayload.getUsername(), userPayload);
			       
			       Assert.assertEquals(response.getStatusCode(), 200);
			       
			      JSONObject js=new JSONObject(response.asString());
			      
			      
			      for(int i=0; i<js.length(); i++) {
			    	  
			    	  System.out.println();
			      }
			      
			      logger.info("*********** user is updated ************");
	         }
	    
	    
	         
	         @Test(priority = 4)
	         
	         public void testdeleteUserbyname() {
	        	 logger.info("*********** deleting user ************");
	        	      Response response = UserendPoints2.deleteUser(this.userPayload.getUsername());
	        	      
	        	    //  Assert.assertEquals(response.getStatusCode(), 404);
	        	      logger.info("***********  user is deleted ************");
	         }
	    
	    
	    
	    
	    
	    
	    
	    
}
