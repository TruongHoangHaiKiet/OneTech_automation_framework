package javaCollection;

import java.util.*;

public class Topic_03_Linked_List {
    public static void main(String[] args) {
        // Non Generic - Không validate data type
        LinkedList pets = new LinkedList();
        pets.add("");
        pets.add(17);
        pets.add('a');
        pets.add(true);

        // Generic - Validate data type
        LinkedList<String> Annimals = new LinkedList<String>();
        Annimals.add("Pig");
        Annimals.add("Cat");
        Annimals.add("Bird");
        Annimals.add("Horse");
        System.out.println("Annimal list: " +Annimals);

        // Add All
        LinkedList<String> newAnnimals = new LinkedList<String>();
        newAnnimals.addAll(Annimals);
        System.out.println("New annimals list: " +newAnnimals);

        // Get
        System.out.println(newAnnimals.get(2));
        // Iterator
        Iterator<String> interate = newAnnimals.iterator();
        while(interate.hasNext()){
            System.out.println(interate.next());
        }

        //Set
        newAnnimals.set(3, "Duck");
        System.out.println(newAnnimals);

        // Contains
        System.out.println(newAnnimals.contains("Pig"));
        System.out.println(newAnnimals.contains("Turtle"));

        // Add first/ last
        newAnnimals.addFirst("Lion");
        newAnnimals.addLast("Tiger");
        // Get
        System.out.println(newAnnimals.getFirst());
        System.out.println(newAnnimals.getLast());

        // Remove
        newAnnimals.removeFirst();
        System.out.println(newAnnimals);
        newAnnimals.removeLast();
        System.out.println(newAnnimals);

        //First Element
        System.out.println(newAnnimals.get(0));
        System.out.println(newAnnimals.getFirst());
        System.out.println(newAnnimals.peek());

        // Get first and remove element
        System.out.println(newAnnimals.poll());

        // Add to last element
        newAnnimals.offer("Tiger");
        newAnnimals.addLast("Elephant");

//        ListIterator<String> ann = newAnnimals.listIterator();
//        while (ann.hasNext()){
//            System.out.println(ann.next());
//        }

        Collections.sort(newAnnimals);
        System.out.println(newAnnimals);

        Collections.reverse(newAnnimals);
        System.out.println(newAnnimals);
    }

}
