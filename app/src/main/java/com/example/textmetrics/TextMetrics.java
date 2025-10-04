package com.example.textmetrics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextMetrics {

    public static int countSentences(String text) {
        Pattern pattern = Pattern.compile("[.!?]");
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    public static int countWords(String text) {
        if (text.trim().isEmpty()) return 0;
        String[] words = text.split("[\\s,\\.]+");
        return words.length;
    }

    public static int countChars(String text) {
        return text.length();
    }

    public static int countNumbers(String text) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }
}
