package HTTPrequests;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.asserts.*;


import org.testng.annotations.*;

public class reqres {
	int id;
	@Test(priority=1)
	void getUsers() {
		given()
			.header("x-api-key", "reqres-free-v1")
	   .when()
		 	.get("https://reqres.in/api/users")
		 	.then()
		 	.body("page",equalTo(1))
		 	.statusCode(200).log().all() ;
		
	}
	
	@Test(priority=2)
	void postUser() { 
		HashMap<String,String> data = new HashMap<String,String>();
		data.put("name","Saritha");
		data.put("job","QA");
		id = given()
			.header("x-api-key", "reqres-free-v1")
			.contentType("application/json")
			.body (data)
		 .when()
		 	.post("https://reqres.in/api/users")
		 	.jsonPath().getInt("id");
		 //.then()
		 	//.body("page",equalTo(1))
		 	//.statusCode(201)
		 	//.log().all() ;
		
	}
	
	@Test(priority = 3, dependsOnMethods={"postUser"}) 
	void putUser() { 
		HashMap<String,String> data = new HashMap<String,String>();
		data.put("name","Test");
		data.put("job","Dev");
	    given()
			.header("x-api-key", "reqres-free-v1")
			.contentType("application/json")
			.body (data)
		 .when()
		 	.put("https://reqres.in/api/users/"+id)
		 	
		 .then()
		 	.statusCode(200)
		 	.log().all() ;
		
	}
   
	@Test(priority = 4, dependsOnMethods={"postUser"}) 
	void deleteUser() { 
	    given()
			.header("x-api-key", "reqres-free-v1")
			.contentType("application/json")
		 .when()
		 	.delete("https://reqres.in/api/users/"+id)
		 	
		 .then()
		 	.statusCode(204)
		 	.log().all() ;
		
	}
 
}
