package javaCollection;

import java.util.HashMap;
import java.util.Map;

public class Topic_01_Map_Ex2 {
    public static void main(String[] args) {
        String text = "Java is fun and Java is powerful programming language";
        HashMap<String, Integer> wordCount = new HashMap<>();
        String[] words = text.toLowerCase().split(" ");
        for(String word: words){
           wordCount.merge(word, 1, (oldValue, one) -> oldValue + one);
        }
        System.out.println("Word counter: " + wordCount);
    }
}
