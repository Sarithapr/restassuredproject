import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.Assert;
import org.testng.annotations.*;
public class reqres2 {
	@Test
	void getUsers() {
		given()
		 .when()
		 .get("https://reqres.in/api/users")
		 .then()
		 .statusCode(200);
		
	}
 
 
}
