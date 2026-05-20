package models.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductsResponseGET {

    String title,thumbnail, description, brand,category,sku,warrantyInformation,shippingInformation,availabilityStatus,returnPolicy;
    double price, discountPercentage, rating;
    int id, stock,weight,minimumOrderQuantity;;
    List<String> images;
    List<String> tags;
    List<Reviews> reviews;
    Meta meta;
    Dimensions dimensions;
}
