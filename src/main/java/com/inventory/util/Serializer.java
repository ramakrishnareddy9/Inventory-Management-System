package com.inventory.util;

public interface Serializer<T> {
    String serialize(T object);

    T deserialize(String data);
}
