package lab5.common.dto;

import lab5.common.models.HumanBeing;

import java.util.List;

public class CollectionResponse {
    private final List<HumanBeing> collection;
    private final String message;

    public CollectionResponse(List<HumanBeing> collection, String message) {
        this.collection = collection;
        this.message = message;
    }

    public List<HumanBeing> getCollection(){
        return collection;
    }

    public String getMessage(){
        return message;
    }

    public boolean isEmpty(){
        return collection == null || collection.isEmpty();
    }
}
