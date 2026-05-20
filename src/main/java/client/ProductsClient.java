package client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.request.ProductsRequestPOSTPUT;
import utils.Configuration;

public class ProductsClient {
    public Response getAllProducts() {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.BASE_URL_PRODUCTS)
                .thenReturn();
    }

    public Response getSingleProduct(String id) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .get(Configuration.BASE_URL_PRODUCTS + "/" + id)
                .thenReturn();
    }

    public Response postProduct(ProductsRequestPOSTPUT requestBody) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(Configuration.BASE_URL_PRODUCTS + "/add")
                .thenReturn();
    }

    public Response updateProduct(ProductsRequestPOSTPUT requestBody, String id) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .put(Configuration.BASE_URL_PRODUCTS + "/" + id)
                .thenReturn();
    }
    public Response deleteProduct(String id){
        return RestAssured
                .given()
                .when().log().all()
                .delete(Configuration.BASE_URL_PRODUCTS + "/" + id)
                .thenReturn();
    }
}
