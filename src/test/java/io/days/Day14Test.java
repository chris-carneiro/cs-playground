package io.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import io.days.lib.queue.EmptyQueueException;
import io.days.lib.queue.FiFoQueue;

class Day14Test {
//    Problem Statement:
//    Implement a first-in-first-out (FIFO) queue using only stacks.
//    The implemented queue should support the standard queue operations: enqueue, dequeue, peek, and isEmpty.

    @Test
    void testFiFoQueueEnqueue() {
        // GIVEN
        FiFoQueue<Integer> fiFoQueue = new FiFoQueue<>();
        fiFoQueue.enqueue(1);
        fiFoQueue.enqueue(2);

        // WHEN
        // THEN
        assertFalse(fiFoQueue.isEmpty());
    }

    @Test
    void testFiFoQueuePeek() {
        // GIVEN
        FiFoQueue<Integer> fiFoQueue = new FiFoQueue<>();
        fiFoQueue.enqueue(12);
        fiFoQueue.enqueue(25);
        fiFoQueue.enqueue(34);
        fiFoQueue.enqueue(45);
        fiFoQueue.enqueue(66);
        fiFoQueue.enqueue(78);
        fiFoQueue.enqueue(10);

        // WHEN
        // THEN
        assertEquals(12, fiFoQueue.peek());
    }

    @Test
    void testFifoQueue() {
        // GIVEN
        FiFoQueue<Integer> fiFoQueue = new FiFoQueue<>();
        fiFoQueue.enqueue(12);
        fiFoQueue.enqueue(44);
        fiFoQueue.enqueue(34);
        fiFoQueue.enqueue(67);
        // WHEN
        // THEN
        assertEquals(12, fiFoQueue.dequeue());
        assertEquals(44, fiFoQueue.peek());
        assertEquals(44, fiFoQueue.dequeue());
        assertEquals(34, fiFoQueue.peek());
        assertEquals(34, fiFoQueue.peek());
        assertEquals(2, fiFoQueue.size());
        assertEquals(34, fiFoQueue.dequeue());
        assertEquals(67, fiFoQueue.dequeue());

        fiFoQueue.enqueue(112);
        fiFoQueue.enqueue(344);
        assertEquals(112, fiFoQueue.peek());


    }

    @Test
    void testEdgeCases() {
        // GIVEN
        FiFoQueue<Integer> fiFoQueue = new FiFoQueue<>();

        // WHEN
        // THEN
        assertThrowsExactly(EmptyQueueException.class, fiFoQueue::dequeue, "Cannot dequeue empty queue");
        assertThrowsExactly(EmptyQueueException.class, fiFoQueue::peek, "Nothing to peek here");
    }

    @Test
    void testFiFoLogEntryOK() {
        // GIVEN
        FiFoQueue<Integer> fiFoQueue = new FiFoQueue<>();
        fiFoQueue.enqueue(7);
        fiFoQueue.enqueue(34);
        fiFoQueue.dequeue(); // remove the front (7)
        fiFoQueue.enqueue(45);

        // WHEN
        // THEN
        assertEquals(34, fiFoQueue.dequeue());
    }

    @Test
    void testFiFoLogEntryKO() {
        // GIVEN
        FiFoQueue<Integer> fiFoQueue = new FiFoQueue<>();
        fiFoQueue.enqueue(7);
        fiFoQueue.enqueue(34);
        fiFoQueue.dequeueWrong(); // removes the front (7)
        fiFoQueue.enqueue(45);

        // WHEN
        // THEN
        assertThrows(AssertionFailedError.class, () -> assertEquals(34, fiFoQueue.dequeueWrong()));
    }
}