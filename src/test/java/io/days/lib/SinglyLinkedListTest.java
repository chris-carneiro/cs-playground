package io.days.lib;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.days.lib.tree.SinglyLinkedList;

class SinglyLinkedListTest {

    @Test
    void testSinglyLinkedListPrepend() {
        // GIVEN
        SinglyLinkedList list = new SinglyLinkedList();
        list.append(4,4,6,6);
        // WHEN
        list.prepend(3);


        // THEN
        Assertions.assertEquals(list.getHead().value, 3);
    }

    @Test
    void testSinglyLinkedListAppend() {
        // GIVEN
        SinglyLinkedList linkedList = new SinglyLinkedList();
        // WHEN
        linkedList.append(1);

        // THEN
        Assertions.assertEquals(new SinglyLinkedList.Node(1), linkedList.getHead());
    }

    @Test
    void testSinglyLinkedListContains() {
        // GIVEN
        SinglyLinkedList linkedList = new SinglyLinkedList();

        // WHEN
        linkedList.append(1, 5);

        // THEN
        Assertions.assertTrue(linkedList.contains(5));
    }

    @Test
    void testSinglyLinkedListToString() {
        // GIVEN
        SinglyLinkedList linkedList = new SinglyLinkedList();

        // WHEN
        linkedList.append(1, 5, 2, 763, 22, 7);

        // THEN
        Assertions.assertEquals("1 -> 5 -> 2 -> 763 -> 22 -> 7 -> null", linkedList.toString());
    }


}