package Homework1;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class PetstoreTests {
    @BeforeMethod
    public void setup() {
        RestAssured.baseURI ="https://petstore.swagger.io/v2";
    }


    @Test
    public void postRequest() {

        given()
                .log().all()
                .basePath("/store")
                .contentType(ContentType.JSON)
                .body(Constants.jsonRequest)
                .when()
                .post("/order")
                .then()
                .log().all()
                .statusCode(200)
                .body("id", notNullValue())
                .body("petId", equalTo(12333))
                .body("quantity", equalTo(3))
                .body("shipDate", notNullValue())
                .body("status", equalTo("placed"))
                .body("complete", equalTo(true));
    }


    @Test
    public void updatePetWithFormParams()  {
        int petId = 2;

        given()
                .pathParam("petId", petId)
                .formParam("name", "ketiiiiiiiiiiiiiiiiiii")
                .formParam("status", "available")
                .contentType("application/x-www-form-urlencoded")
                .when()
                .post("/pet/{petId}")
                .then()
                .log().all()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("type", not(emptyString()))
                .body("message", equalTo(String.valueOf(petId)));
    }


    @Test
    public void petNotFoundShouldReturn404() {
        int nonExistingPetId = 222221;

        given()
                .pathParam("petId", nonExistingPetId)
                .accept("application/json")
                .when()
                .get("/pet/{petId}")
                .then()
                .log().all()
                .statusCode(404)
                .body("code", equalTo(1));
    }


    @Test
    public void userLogin(){
      Response response= given()
                .basePath("/user/login")
                .queryParam("username", "tuta")
                .queryParam("password", "ragaca")
      .when()
                .get()
      .then().log().body()
              .statusCode(200).extract().response();
      
      String message = response.path("message");
      String onlyDigits = message.replaceAll("\\D+", "");
      System.out.println("Extracted digits : " + onlyDigits );
      Assert.assertNotNull(onlyDigits);
      Assert.assertEquals(onlyDigits.length(),10); //პირობაში 10 წერია , ისე 13 ია,ფეილდეება
    }



}


