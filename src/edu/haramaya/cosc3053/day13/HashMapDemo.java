
package edu.haramaya.cosc3053.day13;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {

        // Create a HashMap
        Map<String, Integer> scores = new HashMap<>();

        // Add student IDs and scores
        scores.put("S101", 95);
        scores.put("S102", 88);

        // TODO 13.1: Demonstrate O(1) key retrieval
        System.out.println("S101 Score: " + scores.get("S101"));

        // TODO 13.2: Explain treeification
        // When a bucket has many collisions,
        // HashMap can convert its linked list into a Red-Black Tree.
        // The treeification threshold is 8.
        // Minimum table capacity for treeification is 64.
    }
}
