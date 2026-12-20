package day6;

import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;

import org.testng.annotations.Test;

import day6.POJO;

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

//pojo > serialize > json object > deserialize > pojo

public class SerializationDeserialization {

	//@Test
	void serialization() {

		// created java object using pojo class
		POJO data = new POJO(); // pojo

		data.setName("test2");
		data.setLocation("france");
		data.setPhone("23212");
		String courseArr[] = { "c", "c++" };
		data.setCourses(courseArr);

		// convert java object > json object (serialization)
		ObjectMapper objMapper = new ObjectMapper();
		String jsondata = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);
		System.out.println(jsondata);

	}
	
	@Test
	void deserialization() {

		// created java object using pojo class
		String jsondata = "{\r\n"
				+ "			  \"courses\" : [ \"c\", \"c++\" ],\r\n"
				+ "			  \"location\" : \"france\",\r\n"
				+ "			  \"name\" : \"test2\",\r\n"
				+ "			  \"phone\" : \"23212\"\r\n"
				+ "			}";
		
		
		//convert json data > pojo object
		
		ObjectMapper objMapper = new ObjectMapper();
		
		POJO stupojo = objMapper.readValue(jsondata, POJO.class);
		
		System.out.println(stupojo.getName());;
		System.out.println(stupojo.getCourses()[0]);
		System.out.println(stupojo.getCourses()[1]);
		System.out.println(stupojo.getLocation());
		System.out.println(stupojo.getPhone());
		

	}

}
