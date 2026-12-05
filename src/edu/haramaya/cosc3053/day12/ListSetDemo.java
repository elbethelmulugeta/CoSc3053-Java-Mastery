
package edu.haramaya.cosc3053.day12;

import java.util.*;

public class ListSetDemo {

    public static void main(String[] args) {

        // TODO 12.1: Create ArrayList and LinkedList
        ArrayList<String> arrayList = new ArrayList<>();

        arrayList.add("Abebe");
        arrayList.add("Kebede");
        arrayList.add("Almaz");

        LinkedList<String> linkedList = new LinkedList<>();

        linkedList.add("Abebe");
        linkedList.add("Kebede");
        linkedList.add("Almaz");

        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);

        // Random access using index
        System.out.println("ArrayList element at index 1: "
                + arrayList.get(1));

        System.out.println("LinkedList element at index 1: "
                + linkedList.get(1));

        // TODO 12.2: Add duplicate elements to HashSet
        Set<String> uniqueNames = new HashSet<>(
                List.of("Abebe", "Kebede", "Abebe", "Almaz"));

        System.out.println("HashSet Unique Elements: " + uniqueNames);

        // TODO 12.3: Demonstrate natural sorting using TreeSet
        Set<String> sortedNames = new TreeSet<>(
                List.of("Abebe", "Kebede", "Abebe", "Almaz"));

        System.out.println("TreeSet Sorted Elements: " + sortedNames);
    }
}
