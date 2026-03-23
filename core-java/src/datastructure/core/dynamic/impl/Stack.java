package datastructure.core.dynamic.impl;

import java.util.ArrayList;

/**
 * Push: O(1)
 * Pop: O(1)
 * Peek: O(1)
 * Search: O(n)
 * @param <E>
 */
public class Stack<E> {

    private ArrayList<E> data;

    public Stack() {
        data = new ArrayList<E>();
    }

    public void push(E input) {
        data.add(input);
    }

    public E peek() {
        if(data.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return data.get(data.size() -1);
    }

    public E pop() {
        if(data.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return data.remove(data.size() -1);
    }
}
