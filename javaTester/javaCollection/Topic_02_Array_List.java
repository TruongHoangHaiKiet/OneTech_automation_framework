package javaCollection;

import java.util.*;

public class Topic_02_Array_List {
    public static void main(String[] args) {
        // Non Generic - Không validate data type
        ArrayList pets = new ArrayList();
        pets.add("");
        pets.add(17);
        pets.add('a');
        pets.add(true);

        // Generic - Validate data type
        ArrayList<Integer> Annimals = new ArrayList<Integer>();
        Annimals.add(17);

        //Sub Type
        ArrayList<String> students = new ArrayList<String>();

        // Super Type
        List<String> employees = new ArrayList<String>();
        List<String> car = new Vector<String>();

        List<String> ListOfStudentArr = new ArrayList<String>();
        List<String> ListOfStudentVec = new Vector<String>();
        List<String> ListOfStudentLinked = new LinkedList<String>();

        List<String> Student01 = getListStudents(new ArrayList<String>());
        List<String> Student02 = getListStudents(new Vector<String>());
        List<String> Student03 = getListStudents(new LinkedList<String>());

        ArrayList<String> annimals = new ArrayList<String>();
        annimals.add("Dog");
        annimals.add("Cat");
        annimals.add(0,"Pig");

        ArrayList<String> flyAnnimals = new ArrayList<String>();
        flyAnnimals.add("Pigeon");
        flyAnnimals.add("Woodpecker");
        annimals.addAll(flyAnnimals);
//        System.out.println(annimals.get(3));

//        Iterator<String> iterate = annimals.iterator();
//        while (iterate.hasNext()){
//            System.out.println(iterate.next());
//        }
        // Lambda expression (>= Java 8)
        annimals.forEach(ann -> System.out.println("Lambda expression: " + ann));

        // Sort by Lambda expression
        annimals.sort((name1, name2) ->name1.compareTo(name2));
        annimals.sort(Comparator.naturalOrder());
        System.out.println("Sort by Lambda: " +annimals);

        annimals.set(0, "Turtle");
        annimals.remove(1);
        annimals.remove("Pigeon");

//        String[] annimalsArray = new String[annimals.size()];
//        annimals.toArray(annimalsArray);
//        System.out.println("Array: ");
//        for (String ann: annimalsArray){
//            System.out.println(ann);
//        }

//        ArrayList<String> pet = new ArrayList<String>(Arrays.asList(annimalsArray));
//        System.out.println("Array list: " +pet);

        String str = annimals.toString();
//        System.out.println("String: " +str);
//
//        System.out.println(annimals.contains("Cat"));
//        System.out.println(annimals.contains("Pig"));
//        System.out.println(annimals.containsAll(annimals));
//        System.out.println(annimals.isEmpty());
//        System.out.println(annimals.indexOf("Cat"));
    }

    public static List<String> getListStudents(List<String> listStudent){
        listStudent.add(new String ("Nguyen Van Nam"));
        listStudent.add(new String ("Nguyen Van An"));
        return listStudent;
    }
}
