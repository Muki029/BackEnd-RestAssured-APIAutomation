package objectBuilder;

import models.request.ProductsRequestPOSTPUT;

public class ProductsPOSTPUT {
    public static ProductsRequestPOSTPUT createProductsBody() {
        return ProductsRequestPOSTPUT.builder()
                .title("test product")
                .price(9.99)
                .discountPercentage(9.99)
                .stock(10)
                .rating(9.99)
                .images("https://rhiannonbosse.com/wp-content/uploads/2020/03/RhisBeautyFaves1.jpg")
                .thumbnail("https://rhiannonbosse.com/wp-content/uploads/2020/03/RhisBeautyFaves1.jpg")
                .description("test description")
                .brand("test brand")
                .category("test category")
                .build();
    }
}
