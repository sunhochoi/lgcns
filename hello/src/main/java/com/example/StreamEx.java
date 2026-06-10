package com.example;

import java.util.Arrays;
import java.util.List;

public class StreamEx {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("JS", "TS", "Java", "JS");
        list.stream().filter(s -> s.length() > 2);

    }
}
