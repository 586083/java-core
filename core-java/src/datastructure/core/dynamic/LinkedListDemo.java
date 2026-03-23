package datastructure.core.dynamic;

import java.util.LinkedList;

public class LinkedListDemo {

    /**
     * Time complexity for linked list operations:
     *
     * Access: O(n)
     * Search: O(n)
     * Insertion (at beginning/end): O(1)
     * Insertion (at specific index): O(n)
     * Deletion (at beginning/end): O(1)
     * Deletion (at specific index): O(n)
     * @return
     */
    public static LinkedList getLinkedList() {
        LinkedList linkedList = new LinkedList<String>();
        linkedList.add("Aravinth");
        linkedList.add("yamni");
        linkedList.add("Aara");
        linkedList.addLast("Sai");

        return linkedList;
    }
}
