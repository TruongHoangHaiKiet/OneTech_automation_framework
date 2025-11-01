package javaCollection;

import java.util.HashMap;
import java.util.Map;

public class Topic_01_Map_Ex1 {
    public static void main(String[] args) {
        HashMap<String, Double> studentScore = new HashMap<>();
        studentScore.put("Std1", 6.5);
        studentScore.put("Std2", 7.5);
        studentScore.put("Std3", 8.0);
        studentScore.put("Std4", 9.5);
        studentScore.get("Std3");
        studentScore.replace("Std3", 8.0, 9.0);
        displayMap(studentScore);
    }

    public static void displayMap (Map<String, Double> map){
        for(Map.Entry<String,Double> entry: map.entrySet()){
            System.out.println("Tên sinh viên: " + entry.getKey() + " - Điểm: " + entry.getValue());
        }
    }

}
