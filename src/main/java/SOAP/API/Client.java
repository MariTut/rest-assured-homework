package SOAP.API;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class Client {

    public static Response getEmployee(String id) {

        return given()
                .spec(Base.REQ_SPEC_SOAPP)
                .header("SoapAction", "interfaces.RestAndSoap.steps.soap.springboot.example.com/exampleSoapHttp/getEmployeeByIdRequest")
                .body(id)
                .when()
                .post();
    }


    public static Response updateEmployee(String updateRequestXMl) {

        return given()
                .spec(Base.REQ_SPEC_SOAPP)
                .header("SoapAction", "interfaces.RestAndSoap.steps.soap.springboot.example.com/exampleSoapHttp/updateEmployeeRequest")
                .body(updateRequestXMl)
                .when()
                .post();
    }


}
