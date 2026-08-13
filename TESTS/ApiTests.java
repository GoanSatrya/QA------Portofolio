import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiTests {

    @Test
    public void testGetSingleUser() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
        .when()
            .get("/users/2")
        .then()
            .statusCode(200) 
            .body("name", equalTo("Ervin Howell")) 
            .body("email", equalTo("Shanna@melissa.tv")) 
            .log().all(); 
    }

    @Test
    public void testCreatePost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        String requestBody = "{\n" +
                "    \"title\": \"foo\",\n" +
                "    \"body\": \"bar\",\n" +
                "    \"userId\": 1\n" +
                "}";

        given()
            .header("Content-Type", "application/json") 
            .body(requestBody) 
        .when()
            .post("/posts") 
        .then()
            .statusCode(201) 
            .body("title", equalTo("foo")) 
            .body("id", notNullValue()) 
            .log().all();
    }
}