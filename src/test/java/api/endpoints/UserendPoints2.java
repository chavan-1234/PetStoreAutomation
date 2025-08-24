package api.endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response; 
  import  static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payload.User;


public class UserendPoints2 {
         // created for perform create ,read, update,delete request to  the user api
	  
	
	
	      public static ResourceBundle    geturl(){
	            	
	            	
	    	ResourceBundle routes=ResourceBundle.getBundle("routes");
	            	return routes;
	            }
	            
	            
	      public static  Response  createUser(User payload){
	    	  
	        	 // post -> need body   
	    	      String   post_url      = geturl().getString("post_url");  // data from properties file
	    	  
	    	 
	        Response respons=given()
	        	    .contentType(ContentType.JSON)
	        	    .accept(ContentType.JSON)
	        	    .body(payload)
	        	    
	        	    .when()
	        	    
	        	    .post(post_url);
	        	    
	        	    return respons;
	        
	           }
	      
	      
	       public static Response readUser(String userName) {
	    	   String   get_url      = geturl().getString("get_url");
	    	   Response     response     =  given () 
	    	    .pathParam("username", userName)
        	    
        	    .when()
        	    .get(get_url);
	    	   
	    	   
	    	   return  response;
	    	   
	       }
	
	           
	          public static Response updateuser(String userName, User payload) {
	        	  
	        	//put  -> need body
	        	  String   update_url      = geturl().getString("update_url");
	        Response response  = given()
	        	    .contentType(ContentType.JSON)
	        	    .accept(ContentType.JSON)
	        	    .pathParam("username", userName)
	        	    .body(payload)
	        	    
	        	    .when()
	        	   . put(update_url);
	        	   
	        	  return response;
	        	  
	          }
	          
	          
	          public static Response deleteUser(String userName) {
	        	  String   delete_url      = geturl().getString("delete_url");
	        	Response     response   =  given()
	        	    .pathParam("username", userName)
	        	    
	        	    .when()
	        	      .delete(delete_url);
	        	
	        	return response;
	        	
	        	  
	          }
}
