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
public class FileUploadandDownload {
	
	@Test
	void singleFileUpload()
	{
		
		File myfile = new File("C:\\Users\\DELL\\Desktop\\practice.txt");
		
		given()
			.multiPart("file",myfile)
		
		.when()
			.post("http://localhost:8080/uploadFile")
		
		.then()
			.statusCode(200)
			.body("fileName", equalTo("practice.txt"))
			.log().all();
	}
	
	//@Test
	void multipleFilesUpload()
	{
		
		File myfile1 = new File("C:\\Users\\DELL\\Desktop\\practice1.txt");
		File myfile2 = new File("C:\\Users\\DELL\\Desktop\\practice2.txt");
		
		given()
			.multiPart("files",myfile1)
			.multiPart("files",myfile2)
		
		.when()
			.post("http://localhost:8080/uploadMultipleFiles")
		
		.then()
			.statusCode(200)
			.body("[0].fileName", equalTo("practice1.txt"))
			.log().all();
	}

}
