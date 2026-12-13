package day3;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import org.json.JSONObject;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONTokener;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CookiesDemo {
	
	//@Test
	void cookies()
	{
		given()
		
		.when()
			.get("https://www.google.com/")
		.then()
			.cookie("AEC","Aaa9EJpEofqzoUVlx1GUfstvTaps_q3LjCRIULkWFykA3DSPZK81mi0kbw")
			.log().all();
		
	}
	
	@Test
	void getcookiesinfo()
	{
		Response res = given()
		
		.when()
			.get("https://www.google.com/");
		
		//get single cookie info
//		String cookie_value = res.getCookie("AEC");
//		System.out.println("value of cookie is "+cookie_value);
		
		//get all cookies info
		Map<String,String>cookies_values = res.getCookies();
		//System.out.println(cookies_values.keySet());
		
		for(String k:cookies_values.keySet())
		{
			String cookie_values = res.getCookie(k);
			System.out.println(k+ "        "+cookie_values);
		}
	
	}

}
