package day6;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.containsString;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.xml.XmlPath;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONTokener;
import org.testng.Assert;
import static org.hamcrest.Matchers.*;
public class JSONSchemaValidation {
	
	@Test
	void jsonSchemaValidation()
	{
		given()
		
		.when()
			.get("http://localhost:3000/students")
		
		.then()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("jsonschema.json"));
		
		
	}

}
