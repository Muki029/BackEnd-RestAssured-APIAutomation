package objectBuilder;

import models.request.JsonPlaceHolderRequestPOSTPUT;

public class JsonPlaceHolderPOSTPUT {

    public static JsonPlaceHolderRequestPOSTPUT createBodyForJsonPlacePUT() {

        return JsonPlaceHolderRequestPOSTPUT.builder()
                .title("Default title")
                .body("Default body")
                .build();
         }

}
