package client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.request.JsonPlaceHolderRequestPOSTPUT;
import utils.Configuration;

public class JsonPlaceHolderClient {

    public Response updatePost(JsonPlaceHolderRequestPOSTPUT requestBody, String id) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .put(Configuration.BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();
    }

    public Response PostAPost(JsonPlaceHolderRequestPOSTPUT requestBody) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(Configuration.BASE_URL_JSONPLACE)
                .thenReturn();
    }
    public Response getSinglePost(String id) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();
    }

    public Response getAllPosts(){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.BASE_URL_JSONPLACE)
                .thenReturn();
    }

    public Response deletePost(String id){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .delete(Configuration.BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();
    }
    public Response patchPost(JsonPlaceHolderRequestPOSTPUT requestBody , String id){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .patch(Configuration.BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();
    }
}
