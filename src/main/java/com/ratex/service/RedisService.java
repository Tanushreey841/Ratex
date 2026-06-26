package com.ratex.service;

public interface RedisService {

    void save(String key, Object value);

    Object get(String key);

    void delete(String key);

    boolean exists(String key);

    void clearCache();

}