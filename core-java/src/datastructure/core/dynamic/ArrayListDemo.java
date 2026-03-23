package datastructure.core.dynamic;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListDemo {

    /**
     * ArrayList:
     * Characteristics of an ArrayList
     *
     * Similar to an array, but can change size
     * Good for storing and accessing items quickly
     * Not good for adding or removing items in the middle
     *
     * Time complexity for ArrayList operations:
     *
     * Access: O(1)
     * Search: O(n)
     * Insertion (at end): O(1) amortized
     * Insertion (at specific index): O(n)
     * Deletion (at end): O(1)
     * Deletion (at specific index): O(n)
     */

    public static ArrayList getStringList() {
        /**
         * Step 1: Creating an ArrayList
         * No internal array is created at this moment.
         * Memory allocation happens when the first element is added.
         * ArrayList<Integer> list = new ArrayList<>();
         */
        ArrayList arrayList = new ArrayList<String>();
        /**
         * Step 2: Adding the First Element
         * An internal array is created with default capacity 10.
         * The first element is stored at index 0.
         * list.add(1);
         *
         * [ 1, _, _, _, _, _, _, _, _, _ ]
         */
        arrayList.add("one");
        /**
         * Step 3: Adding Elements Up to Capacity
         * Elements are added one by one.
         * No resizing happens because there is enough space.
         * list.add(2);
         *
         * ...
         *
         * list.add(10);
         *
         * [ 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 ]
         */
        arrayList.add("two");
        arrayList.add("three");
        arrayList.add("four");
        arrayList.add("five");
        arrayList.add("six");
        arrayList.add("seven");
        arrayList.add("eight");
        arrayList.add("nine");
        arrayList.add("ten");
        /**
         * Step 4: Adding the 11th Element (Resizing Happens)
         * list.add(11);
         *
         * Now the internal array becomes full. ArrayList performs the following operations:
         *
         * Creates a new array with larger size
         * New capacity = old capacity + (old capacity / 2)
         * 10 + 5 = 15
         *
         * Copies old elements to the new array
         * Adds the new element
         * [ 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, _, _, _, _ ]
         *
         * Resizing formula: new capacity = old capacity + (old capacity / 2)
         */
        arrayList.add("eleven");
        arrayList.add("twelve");
        return arrayList;
    }

    public static void printArrayList(ArrayList arrayList) {
        Iterator<String> iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            iterator.next();
        }
    }

    public static void binarySearchElement(ArrayList arrayList, String input) {
        Collections.binarySearch(arrayList, input);
    }
}
