package io.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.days.lib.tree.SinglyLinkedList;

class Day10Test {


    @Test
    void testReverseLinkedList() {
        // GIVEN
        SinglyLinkedList list = new SinglyLinkedList();
        list.append(12, 6, 17);
        // WHEN
        // THEN
        String expected = "17 -> 6 -> 12 -> null";

        assertEquals("null", Day10.reverseLinkedList(new SinglyLinkedList()).toString());
        assertEquals(expected, Day10.reverseLinkedList(list).toString());
    }
}