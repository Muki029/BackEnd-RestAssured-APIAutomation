package client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.request.EmployeeRequestPOSTPUT;
import utils.Configuration;

public class EmployeeClient {
    public Response getAllEmployees() {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.BASE_URL_EMPLOYEE + "/employees")
                .thenReturn();
    }

    public Response getSingleEmployee(String id) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.BASE_URL_EMPLOYEE + "/employee/" + id)
                .thenReturn();
    }
    public Response postNewEmployee(EmployeeRequestPOSTPUT requestBody){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(Configuration.BASE_URL_EMPLOYEE + "/create")
                .thenReturn();
    }

    public Response updateEmployee(EmployeeRequestPOSTPUT requestbody, String id){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestbody)
                .put(Configuration.BASE_URL_EMPLOYEE + "/update/" + id)
                .thenReturn();
    }

    public Response deleteEmployee(String id){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .delete(Configuration.BASE_URL_EMPLOYEE + "/delete/" + id)
                .thenReturn();
    }
}
