package models.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductsResponseDELETE {

    String deletedOn,title,thumbnail, description, brand,category,sku,warrantyInformation,shippingInformation,availabilityStatus,returnPolicy;
    double price, discountPercentage, rating;
    int id, stock,weight,minimumOrderQuantity;
    Boolean isDeleted;
    List<String> images;
    List<String> tags;
    List<Reviews> reviews;
    Meta meta;
    Dimensions dimensions;
}
