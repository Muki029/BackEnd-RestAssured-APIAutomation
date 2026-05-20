package models.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProductsRequestPOSTPUT {

    String title, images, thumbnail, description, brand, category;
    double price, discountPercentage, rating;
    int stock;
}
