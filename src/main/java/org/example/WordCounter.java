package org.example;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class WordCounter {


    public static Map<String, Integer> calculateWord() {

        String text =
                "Which book is this, which author wrote it, and which edition is it? " +
                        "Mustafa Kemal founded modern Turkey. Mustafa Kemal was a visionary leader. " +
                        "Mustafa Kemal inspired many. I like Turkish coffee; Turkish culture is rich.";

        return calculateWordInternal(text);
    }


    private static Map<String, Integer> calculateWordInternal(String text) {
        Map<String, Integer> counts = new HashMap<>();
        if (text == null) return counts;


        text = text
                .replace("?", " ")
                .replace(".", " ")
                .replace(",", " ")
                .replace("!", " ")
                .replaceAll("\\d+", " ");


        String[] words = text.toLowerCase(Locale.ROOT).trim().split("\\s+");

        for (String w : words) {
            if (w.isEmpty()) continue; // boş kelimeyi atla
            counts.put(w, counts.getOrDefault(w, 0) + 1);
        }
        return counts;
    }
}
