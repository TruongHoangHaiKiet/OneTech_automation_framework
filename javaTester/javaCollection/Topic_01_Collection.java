package javaCollection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.*;

public class Topic_01_Collection {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Dell");
        linkedList.add("Asus");
        linkedList.add("HP");
        displayCollection(linkedList);

        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C#");
        displayCollection(arrayList);
        Collections.addAll(arrayList, "Security", "SQL", "Katalon");
        displayCollection(arrayList);
    }

    public static void displayCollection(Collection<String> collection){
        System.out.println("---------------------------");
        Iterator<String> itr = collection.iterator();
        while (itr.hasNext()){
            System.out.println((String)itr.next());
        }
    }
}
