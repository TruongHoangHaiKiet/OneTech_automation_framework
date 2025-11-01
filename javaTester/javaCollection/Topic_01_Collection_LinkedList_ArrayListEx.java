package javaCollection;

import java.util.*;

public class Topic_01_Collection_LinkedList_ArrayListEx {
    public static void main(String[] args) {
        ArrayList<String> studentListArrayList = new ArrayList<>();
        studentListArrayList.add("Nguyen Van A");
        studentListArrayList.add("Nguyen Van B");
        studentListArrayList.add("Nguyen Van C");
        processList(studentListArrayList, "Test Array List", 1);

        LinkedList<String> studentListLinkedList = new LinkedList<>();
        studentListLinkedList.add("Nguyen Van D");
        studentListLinkedList.add("Nguyen Van E");
        processList(studentListLinkedList, "Test LinkedList", 1);

        ArrayList<String> combineList = new ArrayList<>();
        combineList.addAll(studentListArrayList);
        combineList.addAll(studentListLinkedList);
        printListDetails(combineList);
    }

    public static void printListDetails (Collection<String> col){
        Iterator<String> itr = col.iterator();
        System.out.println("------------------------------------");
        while (itr.hasNext()){
            System.out.println(itr.next());
        }
    }

    public static void processList (List<String> list, String elementToAdd, int indexToRemove){
        list.add(0,elementToAdd);
        list.remove(indexToRemove);
        System.out.println("------------------------------------");
        Iterator<String> itr = list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }


}
