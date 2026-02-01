package Linkedlist;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamString {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("java", "spring", "ai", "cloud", "os");

        List<String> result = names.stream()
                .map(String::toUpperCase)
                .sorted((s1, s2) -> s1.length() - s2.length())
                .collect(Collectors.toList());

        System.out.println(result);
    }
}

