package jsonplaceholdertests;

import client.JsonPlaceHolderClient;
import data.JsonPlaceDataFactoryPOSTPUT;
import io.restassured.response.Response;
import models.request.JsonPlaceHolderRequestPOSTPUT;
import models.response.JsonPlaceHolderResponsePOSTPUT;
import models.response.JsonPlaceholderResponseGET;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static objectBuilder.JsonPlaceHolderPOSTPUT.*;
import static org.junit.Assert.*;

public class JsonPlaceHolderTest {
    @Test
    public void updatePostHealthCheckTest() {
        //create request body
        JsonPlaceHolderRequestPOSTPUT requestbody = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUT())
                .createRequest();

        //send request get response
        Response putResponse = new JsonPlaceHolderClient()
                .updatePost(requestbody, "1");

        JsonPlaceHolderResponsePOSTPUT response = putResponse.getBody().as(JsonPlaceHolderResponsePOSTPUT.class);

        //validate response
        assertEquals(200, putResponse.statusCode());
        assertEquals("Default title", response.getTitle());
        assertEquals("Default body", response.getBody());

    }

    @Test
    public void updateCustomValueTest() {
        //create request body with custom values
        JsonPlaceHolderRequestPOSTPUT requestbody = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUT())
                .setTitle("Custom title")
                .setBody("Custom body")
                .createRequest();

        //send request get response
        Response putResponse = new JsonPlaceHolderClient()
                .updatePost(requestbody, "1");

        //serialization
        JsonPlaceHolderResponsePOSTPUT response = putResponse.getBody().as(JsonPlaceHolderResponsePOSTPUT.class);


        //validate response
        assertEquals(200, putResponse.statusCode());
        assertEquals("Custom title", response.getTitle());
        assertEquals("Custom body", response.getBody());

    }

    // POST TEST
    @Test
    public void PostPostHealthCheckTest() {
        //create request body
        JsonPlaceHolderRequestPOSTPUT requestbody = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUT())
                .createRequest();

        //send request get response
        Response postResponse = new JsonPlaceHolderClient()
                .PostAPost(requestbody);

        //deserialization
        JsonPlaceHolderResponsePOSTPUT response = postResponse.getBody().as(JsonPlaceHolderResponsePOSTPUT.class);

        //validate response
        System.out.println("New post created with ID: " + response.getId());
        assertEquals(201, postResponse.statusCode());
        assertEquals("Default title", requestbody.getTitle());
        assertEquals("Default body", requestbody.getBody());

    }

    @Test
    public void PostPostCustomValuesTest() {
        //create request body
        JsonPlaceHolderRequestPOSTPUT requestbody = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUT())
                .setTitle("Learning Backend")
                .setBody("Learning Frontend")
                .createRequest();

        //send request get response
        Response postResponse = new JsonPlaceHolderClient()
                .PostAPost(requestbody);

        //deserialization
        JsonPlaceHolderResponsePOSTPUT response = postResponse.body().as(JsonPlaceHolderResponsePOSTPUT.class);

        //validate response
        System.out.println("New post created with ID: " + response.getId());
        assertEquals(201, postResponse.statusCode());
        assertEquals("Learning Backend", requestbody.getTitle());
        assertEquals("Learning Frontend", requestbody.getBody());

    }

    @Test
    public void getSinglePostTest() {
        Response getResponse = new JsonPlaceHolderClient()
                .getSinglePost("1");

        JsonPlaceholderResponseGET response = getResponse.body().as(JsonPlaceholderResponseGET.class);

        assertEquals(200, getResponse.getStatusCode());
        assertEquals(1, response.getId());
        assertEquals("sunt aut facere repellat provident occaecati excepturi optio reprehenderit", response.getTitle());
        assertEquals("quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto", response.getBody());
    }

    @Test
    public void getAllPostsTest() {
        Response getAllPosts = new JsonPlaceHolderClient()
                .getAllPosts();


        List<JsonPlaceholderResponseGET> responseList = getAllPosts.body().jsonPath().getList("", JsonPlaceholderResponseGET.class);

        assertEquals(200, getAllPosts.getStatusCode());
        assertFalse(responseList.isEmpty());

    }

    @Test
    public void deletePost() {
        Response deletePost = new JsonPlaceHolderClient()
                .deletePost("1");

        assertEquals(200, deletePost.getStatusCode());
    }

    @Test
    public void patchPost() {
        //create request body
        JsonPlaceHolderRequestPOSTPUT requestBody = JsonPlaceHolderRequestPOSTPUT
                .builder()
                .body("New body")
                .build();

        //send request get response
        Response patchResponse = new JsonPlaceHolderClient()
                .patchPost(requestBody, "1");

        //deserialization
        JsonPlaceHolderResponsePOSTPUT response = patchResponse.getBody().as(JsonPlaceHolderResponsePOSTPUT.class);

        //validate response
        assertEquals(200, patchResponse.getStatusCode());
        assertEquals("New body", response.getBody());
    }
}
