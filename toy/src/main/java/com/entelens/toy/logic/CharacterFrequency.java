package com.entelens.toy.logic;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequency {

    public static void main(String[] args) {

        String input = "java stream concept";

        Map<Character, Long> frequencyMap =
                input.chars()                         // IntStream
                     .mapToObj(c -> (char) c)          // Character stream
                     .filter(c -> c != ' ')            // ignore spaces
                     .collect(Collectors.groupingBy(Function.identity(),
                             Collectors.counting()
                     ));

        frequencyMap.forEach((k, v) ->
                System.out.println(k + " -> " + v));
    }
}
