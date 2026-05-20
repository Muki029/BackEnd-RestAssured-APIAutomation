package data;

import models.request.ProductsRequestPOSTPUT;

public class ProductsDataFactoryPOSTPUT {

    private ProductsRequestPOSTPUT request;

    public ProductsDataFactoryPOSTPUT(ProductsRequestPOSTPUT requestBody) {
        request = requestBody;
    }

    public ProductsDataFactoryPOSTPUT setTitle(String value) {
        request.setTitle(value);
        return this;
    }

    public ProductsDataFactoryPOSTPUT setDescription(String value) {
        request.setDescription(value);
        return this;
    }

    public ProductsDataFactoryPOSTPUT setPrice(double value) {
        request.setPrice(value);
        return this;
    }
    public ProductsDataFactoryPOSTPUT setDiscountPercentage(double value){
        request.setDiscountPercentage(value);
        return this;
    }
    public ProductsDataFactoryPOSTPUT setStock(int value){
        request.setStock(value);
        return this;
    }
    public ProductsDataFactoryPOSTPUT setRating(double value){
        request.setRating(value);
        return this;
    }
    public ProductsDataFactoryPOSTPUT setImages(String value){
        request.setImages(value);
        return this;
    }
    public ProductsDataFactoryPOSTPUT setThumbnail(String value){
        request.setThumbnail(value);
        return this;
    }
    public ProductsDataFactoryPOSTPUT setBrand(String value){
        request.setBrand(value);
        return this;
    }
    public ProductsDataFactoryPOSTPUT setCategory(String value){
        request.setCategory(value);
        return this;
    }


    public ProductsRequestPOSTPUT createRequest() {
        return request;
    }
}
