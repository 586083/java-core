package datastructure.core.dynamic;

import java.util.Stack;

/**
 * Push: O(1)
 * Pop: O(1)
 * Peek: O(1)
 * Search: O(n)
 */
public class StackDemo {
    public static Stack<String> getStringStack() {
        Stack<String> members = new Stack<String>();
        members.push("Aravinth");
        members.push("yamni");
        members.push("Aara");
        members.push("Sai");
        return members;
    }
}
