package org.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCounter {

    public static String countCharsFrom(String originalText){

        validate(originalText);

        if (originalText.isBlank()){
            return originalText;
        }

        String cleanedText = originalText.toLowerCase();

        String[] splitText = cleanedText.split("");
        Map<String, Integer> countingCharsMap = new LinkedHashMap<>();

        for (String unit : splitText){
            if (countingCharsMap.containsKey(unit)){
                countingCharsMap.replace(unit, countingCharsMap.get(unit) +1);
                continue;
            }

            countingCharsMap.put(unit, 1);
        }

        return writingStringUsingMap(countingCharsMap, originalText);
    }

    private static String writingStringUsingMap(Map<String, Integer> mapData, String originalText){

        StringBuilder SB = new StringBuilder();
        SB.append(originalText + "\n");

        mapData.forEach((key, value) ->  {
            SB.append("\"" +key + "\" - " + value + "\n");
        });
        return SB.toString();
    }

    private static void validate (String text){
        if (text == null){
            throw new IllegalArgumentException("Null is sent to the formatter which isn't allowed");
        }
    }
}
