package org.example;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCounter {
    private Map<String, String> cache = new HashMap<>();

    public String countCharsFrom(String text){

        validate(text);

        if (text.isBlank()){
            return text;
        } else if (cache.containsKey(text)){
            return cache.get(text);
        }

        cache.computeIfAbsent(text, k -> writingStringUsingMap(countCharsForMap(text), text));

        return cache.get(text);
    }

    private LinkedHashMap countCharsForMap (String text){

        String cleanedText = text.toLowerCase();
        LinkedHashMap<String, Integer> countingCharsMap = new LinkedHashMap<>();
        String[] splitText = cleanedText.split("");

        for (String unit : splitText){
            countingCharsMap.computeIfPresent(unit, (k, v) -> v + 1);
            countingCharsMap.putIfAbsent(unit, 1);
        }
        return countingCharsMap;
    }

    private String writingStringUsingMap(Map<String, Integer> mapData, String originalText){

        StringBuilder SB = new StringBuilder();
        SB.append(originalText).append("\n");

        mapData.forEach((key, value) ->  {
            SB.append("\"").append(key).append("\" - ").append(value).append("\n");
        });
        return SB.toString();
    }

    private void validate (String text){
        if (text == null){
            throw new IllegalArgumentException("Null is sent to the formatter which isn't allowed");
        }
    }
}
