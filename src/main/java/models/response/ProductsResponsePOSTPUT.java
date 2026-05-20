package models.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProductsResponsePOSTPUT {
    String title, images, thumbnail, description, brand, category;
    double price, discountPercentage, rating;
    int id, stock;
}
