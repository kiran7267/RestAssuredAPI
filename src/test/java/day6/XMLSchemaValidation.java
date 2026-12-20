package day6;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.containsString;
import io.restassured.http.Header;
import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.matcher.RestAssuredMatchers;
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
public class XMLSchemaValidation {
	


		 @Test
		void xmlschemavalidation() {
			given()
			.header("User-Agent", "Mozilla/5.0")
			.header("Accept", "application/xml")

			.when()
			.get("https://www.w3schools.com/xml/cd_catalog.xml")

			.then()
			.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("xmlschema.xsd"));
		}

}
