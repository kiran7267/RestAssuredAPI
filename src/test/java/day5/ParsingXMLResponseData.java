
package day5;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.containsString;
import io.restassured.http.Header;
import io.restassured.http.ContentType;
import io.restassured.http.Headers;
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

public class ParsingXMLResponseData {

	// @Test
	void testXMLResponse() {
		given().header("User-Agent", "Mozilla/5.0").header("Accept", "application/xml")

				.when().get("https://www.w3schools.com/xml/cd_catalog.xml")

				.then().statusCode(200).header("Content-Type", containsString("xml"))
				.body("CATALOG.CD[0].TITLE", equalTo("Empire Burlesque"));
	}

	// approach 2
	//@Test
	void testXMLResponse1() {
		Response res = given().header("User-Agent", "Mozilla/5.0").header("Accept", "application/xml")

				.when().get("https://www.w3schools.com/xml/cd_catalog.xml");

		// res.then().statusCode(200); //built in rest assured validation
		Assert.assertEquals(res.getStatusCode(), 200); // testng assertion validation
		Assert.assertEquals(res.header("Content-Type"), "text/xml");
		// Extract XML value
		String title = res.xmlPath().get("CATALOG.CD[0].TITLE");

		// Print title
		System.out.println("CD Title: " + title);
		// Validate title
		Assert.assertEquals(title, "Empire Burlesque");
		System.out.println(res.getStatusCode());

	}
	
	@Test
		void testXMLResponse2() {
			Response res = given().header("User-Agent", "Mozilla/5.0").header("Accept", "application/xml")

					.when().get("https://www.w3schools.com/xml/cd_catalog.xml");

			XmlPath xmlobj = new XmlPath(res.asString()); 
			
			//verify total number of CDs
			List<String> allcdinfo = xmlobj.getList("CATALOG.CD");
			Assert.assertEquals(allcdinfo.size(),26);
			
			//verify title name is present in response
			List<String> alltitle = xmlobj.getList("CATALOG.CD.TITLE");
			
			boolean status=false;
			for(String title:alltitle)
			{
				if(title.equals("Empire Burlesque"))
				{
					status=true;
					break;
				}
			}
			
			Assert.assertEquals(status, true);
		}
}
