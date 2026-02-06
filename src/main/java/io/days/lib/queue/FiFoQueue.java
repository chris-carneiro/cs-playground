package io.days.lib.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class FiFoQueue<T> {

    private final Deque<T> stack = new ArrayDeque<>();
    private final Deque<T> queue = new ArrayDeque<>();

    public void enqueue(T element) {
        if (element == null) {
            throw new NullPointerException("Cannot enqueue null value");
        }

        stack.push(element);
        System.out.println("Adding element " + element + " to stack1" + stack);
    }

    public boolean isEmpty() {
        return stack.isEmpty() && queue.isEmpty();
    }

    public T peek() {
        if (queue.isEmpty()) {
            System.out.println("Peeking empty Queue, refilling by reversing backing stack " + stack);
            refillFromStack();
            System.out.println("Queue is now " + queue);
        }
        if (queue.isEmpty()) {
            throw new EmptyQueueException("Nothing to peek here");
        }

        return queue.peek();
    }

    public T dequeue() {
        if (queue.isEmpty()) {
            System.out.println("Dequeing empty Queue, refilling by reversing backing stack " + stack);
            refillFromStack();
            System.out.println("Queue is now " + queue);
        }
        if (queue.isEmpty()) {
            throw new EmptyQueueException("Cannot dequeue from an empty queue");
        }

        return queue.pop();
    }

    private void refillFromStack() {
        while (!stack.isEmpty()) {
            queue.push(stack.pop());
        }
    }

    public int size() {
        return queue.size() + stack.size();
    }

    public T dequeueWrong() {
        System.out.println("stack2 is " + queue);
        System.out.println("Filling stack2 by reversing backing stack " + stack);
        refillFromStack();
        System.out.println("stack1 is " + stack);
        System.out.println("stack2 filled " + queue);


        T pop = queue.pop();
        System.out.println("popped " + pop);
        return pop;
    }
}
