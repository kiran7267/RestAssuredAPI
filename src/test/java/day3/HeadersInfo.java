package day3;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import org.json.JSONObject;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONTokener;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class HeadersInfo {
	
	//@Test
	void getheaders() {
		
				given()
				
				.when()
					.get("https://www.google.com/")
				
				.then()
					.header("Content-Type","text/html; charset=ISO-8859-1")
					.and()
					.header("Content-Encoding", "gzip")
					.and()
					.header("Server", "gws");
					
	}
	
	@Test
	void getheadersinfo() {
		
				Response res = given()
				
				.when()
					.get("https://www.google.com/");
				
				//get single header info
//				String headervalue = res.getHeader("Content-Encoding");
//				System.out.println("value of header is "+headervalue);
				
				//get all headers info
				Headers myheaders = res.getHeaders();
				
				for(Header hd:myheaders)
				{
					System.out.println(hd.getName()+"          "+hd.getValue());
				}
				
				
				
					
	}

}
