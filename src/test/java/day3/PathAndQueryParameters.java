package day3;
import org.testng.annotations.Test;

import org.json.JSONObject;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import org.json.JSONTokener;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class PathAndQueryParameters {
	
	@Test
	void queryPathParam() {
		
		given()
			.pathParam("mypath","users")
			.queryParam("page",2)
			.queryParam("id", 5)
			
		.when()
			.get("https://reqres.in/api/{mypath}")
		
		.then()
			.statusCode(200)
			.log().all();
		
	}
	

}
