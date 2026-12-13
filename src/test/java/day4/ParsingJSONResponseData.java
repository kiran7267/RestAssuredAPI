package day4;

import io.restassured.http.Header;
import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ParsingJSONResponseData {
	
	//approach 1
	//@Test
	void testJSONResponse()
	{
		
		given()
			.contentType(ContentType.JSON)
		
		.when()
		.get("http://localhost:3000/students")
		
		.then()
		.statusCode(200)
		.header("Content-Type", "application/json")
		.body("[0].name", equalTo("john"));
		
	}
	
	
	//approach 2
	@Test
	void testJSONResponse1()
	{
		
		Response res = given()
			.contentType(ContentType.JSON)
		
		.when()
		.get("http://localhost:3000/students");
//		
//		Assert.assertEquals(res.getStatusCode(),200);
//		Assert.assertEquals(res.header("Content-Type"),"application/json");
//		String studentname = res.jsonPath().get("[0].name").toString();
//		Assert.assertEquals(studentname, "john");
		
		//JSONObject class
		JSONArray jo = new JSONArray(res.asString());
		
		//print all students name
//		for(int i=0;i<jo.length();i++)
//		{
//			String studentname = jo.getJSONObject(i).get("name").toString();
//			System.out.println(studentname);
//		}
		
		//search for student
		boolean status = false;
		for(int i=0;i<jo.length();i++)
			{
				String studentname = jo.getJSONObject(i).get("name").toString();
				if(studentname.equals("john"))
				{
					status=true;
					break;
				}
			}
		Assert.assertEquals(status, true);
	}

}
