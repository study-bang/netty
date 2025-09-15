package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Map<String, String> map = new HashMap<>();
        System.out.println(map.keySet());

        String uuid = UUID.randomUUID().toString().replace("-", "");
        System.out.println(uuid);
        System.out.println(uuid.length());
    }
}