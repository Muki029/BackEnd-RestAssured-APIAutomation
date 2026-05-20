package data;

import models.request.JsonPlaceHolderRequestPOSTPUT;

public class JsonPlaceDataFactoryPOSTPUT {

    private JsonPlaceHolderRequestPOSTPUT request;

    public JsonPlaceDataFactoryPOSTPUT(JsonPlaceHolderRequestPOSTPUT requestbody) {
        request = requestbody;
    }

    public JsonPlaceDataFactoryPOSTPUT setTitle(String value) {
        request.setTitle(value);
        return this;
    }

    public JsonPlaceDataFactoryPOSTPUT setBody(String value) {
        request.setBody(value);
        return this;
    }

    public JsonPlaceHolderRequestPOSTPUT createRequest()
    {
        return request;
    }
}
