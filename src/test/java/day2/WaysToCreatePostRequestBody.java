
package day2;

import org.testng.annotations.Test;

import org.json.JSONObject;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import org.json.JSONTokener;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class WaysToCreatePostRequestBody {

    String id;
    
    //1. post body using hashmap

    //@Test(priority = 1)
    void postUsingHashMap() {

        HashMap<String, Object> data = new HashMap<>();

        data.put("name", "scott");
        data.put("location", "france");
        data.put("phone", "23212");

        String courseArr[] = {"c", "c++"};
        data.put("courses", courseArr);

        id = given()
                .contentType("application/json")
                .body(data)
            .when()
                .post("http://localhost:3000/students")
            .then()
                .statusCode(201)
                .body("name", equalTo("scott"))
                .body("location", equalTo("france"))
                .body("phone", equalTo("23212"))
                .body("courses[0]", equalTo("c"))
                .body("courses[1]", equalTo("c++"))
                .extract()
                .path("id");
    }

    @Test(priority = 2)
    void deleteUser() {

        given()
            .when()
            .delete("http://localhost:3000/students/" + id)
            .then()
            .statusCode(200)
            .log().all();
    }
    
    
    // 2. post body using org.json library
    //@Test(priority = 1)
    void postUsingJsonLibrary() {

        JSONObject data = new JSONObject();

        data.put("name", "test1");
        data.put("location", "france");
        data.put("phone", "23212");
        String courseArr[] = {"c", "c++"};
        data.put("courses", courseArr);

        id = given()
                .contentType("application/json")
                .body(data)
            .when()
                .post("http://localhost:3000/students")
            .then()
                .statusCode(201)
                .body("name", equalTo("test1"))
                .body("location", equalTo("france"))
                .body("phone", equalTo("23212"))
                .body("courses[0]", equalTo("c"))
                .body("courses[1]", equalTo("c++"))
                .extract()
                .path("id");
    }
    
 // 3. post body using POJO (plain old java object) class
    //@Test(priority = 1)
    void postUsingPOJOClass() {

        POJO data = new POJO();

        data.setName("test2");
        data.setLocation("france");
        data.setPhone("23212");
        String courseArr[] = {"c", "c++"};
        data.setCourses(courseArr);

        id = given()
                .contentType("application/json")
                .body(data)
            .when()
                .post("http://localhost:3000/students")
            .then()
                .statusCode(201)
                .body("name", equalTo("test2"))
                .body("location", equalTo("france"))
                .body("phone", equalTo("23212"))
                .body("courses[0]", equalTo("c"))
                .body("courses[1]", equalTo("c++"))
                .extract()
                .path("id");
    }
    
 // 4. post body using external JSON file
    @Test(priority = 1)
    void postUsingExternalJsonFile() throws FileNotFoundException {

        File f = new File(".\\body.json");
        FileReader fr = new FileReader(f);
        JSONTokener jt = new JSONTokener(fr);
        JSONObject data = new JSONObject(jt);

        id = given()
                .contentType("application/json")
                .body(data.toString())
            .when()
                .post("http://localhost:3000/students")
            .then()
                .statusCode(201)
                .body("name", equalTo("test3"))
                .body("location", equalTo("france"))
                .body("phone", equalTo("23212"))
                .body("courses[0]", equalTo("c"))
                .body("courses[1]", equalTo("c++"))
                .extract()
                .path("id");
    }
    
    
}
