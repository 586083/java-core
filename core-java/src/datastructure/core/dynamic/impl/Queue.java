package datastructure.core.dynamic.impl;

import java.util.LinkedList;

/**
 * Enqueue: O(1)
 * Dequeue: O(1)
 * Peek: O(1)
 * Search: O(n)
 * @param <E>
 */
public class Queue<E> {

    private LinkedList<E> data;

    public Queue() {
        data =  new LinkedList<>();
    }

    public void enqueue(E input) {
        data.addLast(input);
    }

    public E peek() {
        return data.getFirst();
    }

    public E dequeue() {
        return data.removeFirst();
    }
}
