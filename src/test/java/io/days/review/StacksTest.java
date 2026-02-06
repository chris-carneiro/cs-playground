package io.days.review;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class StacksTest {

    /**
     * Java's Stack Class, Last in First Out
     * <p>
     * Note on Stack Class:
     * While still used, the Stack class is considered somewhat outdated. For new code, it's often recommended to use Deque implementations like ArrayDeque for stack operations:
     * <p>
     * The Stack class in Java extends the Vector class and implements a standard last-in-first-out (LIFO) stack.
     * Key Methods:
     * <p>
     * push(E item): Adds an item to the top of the stack
     * pop(): Removes and returns the top item from the stack
     * peek(): Returns the top item without removing it
     * empty(): Checks if the stack is empty
     * search(Object o): Returns the 1-based position of the object from the top
     */


    /**
     * Understanding LIFO (Stack)
     * Stack (LIFO):
     * <p>
     * Think of a stack of plates: you can only take from the top
     * The last item added is the first one to be removed
     * Used when order of processing should be reversed
     * Applications: undo mechanisms, expression evaluation, backtracking algorithms, function calls
     */
    @Test
    void testJavaStackDocumentation() {
        // GIVEN
        Stack<Integer> stack = new Stack<>();
        // Last in first out
        stack.push(10);
        stack.push(20);
        stack.push(30);


        // DOCUMENTATION
        Assertions.assertEquals(30, stack.pop());
        Assertions.assertEquals(20, stack.peek()); // returns 20 without removing
        assertFalse(stack.empty());


        // Equivalent recommended
        Deque<Integer> deque = new ArrayDeque<>();

        deque.push(10);
        deque.push(20);

        Assertions.assertEquals(20, deque.pop()); // returns and remove 20
        Assertions.assertEquals(10, deque.peek()); // returns 10 without removing
        assertFalse(deque.isEmpty());

    }

    /**
     * Understanding FIFO (Queue)
     * <p>
     * Queue (FIFO):
     * <p>
     * Think of people in line at a store: first to arrive is first to be served
     * The first item added is the first one to be removed
     * Used when things need to be processed in the order they arrived
     * Applications: task scheduling, breadth-first search, print spoolers, real-time systems
     */

    @Test
    void testJavaQueueDocumentation() {
        // GIVEN
        Queue<String> queue = new LinkedList<>();
        queue.add("First");
        queue.add("Second");
        queue.add("Third");


        // DOCUMENTATION
        String front = queue.remove(); // remove "First" item added to the queue
        String peek = queue.peek(); // returns "Second" without removing
        boolean empty = queue.isEmpty();


        Assertions.assertEquals("First", front);
        Assertions.assertEquals("Second", peek);
        assertFalse(empty);
    }
}
