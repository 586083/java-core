package datastructure.core.dynamic.impl;

/**
 * Time complexity for linked list operations:
 *
 * Access: O(n)
 * Search: O(n)
 * Insertion (at beginning/end): O(1)
 * Insertion (at specific index): O(n)
 * Deletion (at beginning/end): O(1)
 * Deletion (at specific index): O(n)
 * @param <E>
 */
public class SingleLinkedList<E> {
    private Node<E> head;

    private static class Node<E> {
        E item;
        Node<E> next;

        public Node(E input) {
            this.item = input;
            this.next = null;
        }
    }

    public boolean add(E input) {
        Node<E> l = head;
        Node<E> newNode = new Node<E>(input);
        if(l == null) {
            head = newNode;
        } else {
            while(l.next != null) {
               l=l.next;
            }
            l.next = newNode;
        }
        return true;
    }
}
