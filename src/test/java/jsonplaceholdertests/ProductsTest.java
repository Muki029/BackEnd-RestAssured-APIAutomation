package jsonplaceholdertests;

import client.ProductsClient;
import data.ProductsDataFactoryPOSTPUT;
import io.restassured.response.Response;
import models.request.ProductsRequestPOSTPUT;
import models.response.Meta;
import models.response.ProductsResponseDELETE;
import models.response.ProductsResponseGET;
import models.response.ProductsResponsePOSTPUT;
import objectBuilder.ProductsPOSTPUT;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class ProductsTest {
    @Test

    public void getAllProductsTest() {
        Response getAllProducts = new ProductsClient()
                .getAllProducts();

        List<ProductsResponseGET> response = getAllProducts.getBody().jsonPath().getList("products", ProductsResponseGET.class);

        assertEquals(200, getAllProducts.statusCode());
        assertFalse(response.isEmpty());
    }

    @Test
    public void getSingleProductTest() {
        Response getAllProducts = new ProductsClient()
                .getSingleProduct("3");

        ProductsResponseGET response = getAllProducts.body().as(ProductsResponseGET.class);

        assertEquals(200, getAllProducts.statusCode());
        assertEquals(3, response.getId());
        assertEquals("Powder Canister", response.getTitle());
        assertEquals("beauty", response.getCategory());
        assertEquals(14.99, response.getPrice(), 0.0);
        assertEquals(9.84, response.getDiscountPercentage(), 0.0);
        assertEquals(4.64, response.getRating(), 0.0);
        assertEquals(89, response.getStock());
        assertEquals(29.27, response.getDimensions().getWidth(), 0.0);
        assertEquals("No return policy", response.getReturnPolicy());
        assertEquals("Would buy again!", response.getReviews().get(0).getComment());
        assertEquals(1, response.getReviews().get(2).getRating());
        assertEquals("8418883906837", response.getMeta().getBarcode());
        assertEquals("avery.perez@x.dummyjson.com", response.getReviews().get(2).getReviewerEmail());
    }

    @Test
    public void postProductHealthCheck() {
        ProductsRequestPOSTPUT postProductBody = new ProductsDataFactoryPOSTPUT(ProductsPOSTPUT.createProductsBody())
                .createRequest();

        Response responseBody = new ProductsClient()
                .postProduct(postProductBody);

        ProductsResponsePOSTPUT response = responseBody.body().as(ProductsResponsePOSTPUT.class);

        assertEquals(201, responseBody.statusCode());
        assertEquals("test product", response.getTitle());
        assertEquals(9.99, response.getPrice(), 0.0);
        assertEquals(9.99, response.getDiscountPercentage(), 0.0);
        assertEquals(10, response.getStock());
        assertEquals(9.99, response.getRating(), 0.0);
        assertEquals("https://rhiannonbosse.com/wp-content/uploads/2020/03/RhisBeautyFaves1.jpg", response.getImages());
        assertEquals("https://rhiannonbosse.com/wp-content/uploads/2020/03/RhisBeautyFaves1.jpg", response.getThumbnail());
        assertEquals("test description", response.getDescription());
        assertEquals("test brand", response.getBrand());
        assertEquals("test category", response.getCategory());
        assertEquals(195, response.getId());
    }

    @Test
    public void postProductCustomValues() {
        ProductsRequestPOSTPUT postProductBody1 = new ProductsDataFactoryPOSTPUT(ProductsPOSTPUT.createProductsBody())
                .setTitle("Razer Viper V3")
                .setPrice(59.99)
                .setDiscountPercentage(9.90)
                .setStock(4)
                .setRating(69.89)
                .setImages("https://www.poimaneamshopraam.com")
                .setThumbnail("https://www.nijasbratveruvaj.com")
                .setBrand("Razer Viper")
                .setCategory("Gaming Mouse")
                .createRequest();

        Response responseBody = new ProductsClient()
                .postProduct(postProductBody1);

        ProductsResponsePOSTPUT response = responseBody.body().as(ProductsResponsePOSTPUT.class);

        assertEquals("Razer Viper V3", response.getTitle());
        assertEquals(59.99, response.getPrice(), 0.0);
        assertEquals(9.90, response.getDiscountPercentage(), 0.0);
        assertEquals(4, response.getStock());
        assertEquals(69.89, response.getRating(), 0.0);
        assertEquals("https://www.poimaneamshopraam.com", response.getImages());
        assertEquals("https://www.nijasbratveruvaj.com", response.getThumbnail());
        assertEquals("Razer Viper", response.getBrand());
        assertEquals("Gaming Mouse", response.getCategory());
        assertEquals(195, response.getId());
    }

    @Test
    public void updateProduct() {
        ProductsRequestPOSTPUT updateProductBody = new ProductsDataFactoryPOSTPUT(ProductsPOSTPUT.createProductsBody())
                .setTitle("updated title")
                .setPrice(59.99)
                .setDiscountPercentage(9.90)
                .setStock(4)
                .setRating(69.89)
                .setImages("updated images")
                .setThumbnail("updated thumbnail")
                .setBrand("updated brand")
                .setCategory("updated category")
                .createRequest();


        Response responseBody = new ProductsClient()
                .updateProduct(updateProductBody, "3");

        ProductsResponsePOSTPUT response = responseBody.body().as(ProductsResponsePOSTPUT.class);
        assertEquals("updated title", response.getTitle());
        assertEquals(59.99, response.getPrice(), 0.0);
        assertEquals(9.90, response.getDiscountPercentage(), 0.0);
        assertEquals(4, response.getStock());
        assertEquals(69.89, response.getRating(), 0.0);
        assertEquals("updated images", response.getImages());
        assertEquals("updated thumbnail", response.getThumbnail());
        assertEquals("updated brand", response.getBrand());
        assertEquals("updated category", response.getCategory());
        assertEquals(3, response.getId());
    }

    @Test
    public void deleteProduct() {
        Response deleteProduct = new ProductsClient()
                .deleteProduct("3");

        ProductsResponseDELETE response = deleteProduct.body().as(ProductsResponseDELETE.class);

        assertTrue(response.getIsDeleted());

    }

}
