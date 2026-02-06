package io.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.days.lib.tree.SinglyLinkedList;

class Day11Test {


    @Test
    void testfindLinkedListMiddleNode() {

        SinglyLinkedList list = new SinglyLinkedList();
        list.append(3, 4, 542, 5, 6);
        String originalListString = list.toString();

        assertEquals("542", Day11.findMiddleNode(list).toString());
        assertEquals(originalListString, list.toString()); // asssert internal structure is intact


        SinglyLinkedList nullCase = null;
        SinglyLinkedList emptyCase = new SinglyLinkedList();
        assertNull(Day11.findMiddleNode(nullCase));
        assertNull(Day11.findMiddleNode(emptyCase));

        SinglyLinkedList middleEven = new SinglyLinkedList();
        middleEven.append(3, 4, 5, 6);
        String middleOriginal = middleEven.toString();
        assertEquals("5", Day11.findMiddleNode(middleEven).toString());
        assertEquals(middleOriginal, middleEven.toString()); // asssert internal structure is intact

        SinglyLinkedList onlyOne = new SinglyLinkedList();
        onlyOne.append(6);
        String onlyOneOriginal = onlyOne.toString();

        assertEquals("6", Day11.findMiddleNode(onlyOne).toString());
        assertEquals(onlyOneOriginal, onlyOne.toString()); // asssert internal structure is intact
    }

    @Test
    void testfindLinkedListMiddleNodeSlowFast() {

        SinglyLinkedList list = new SinglyLinkedList();
        list.append(3, 4, 542, 5, 6);
        String originalListString = list.toString();

        assertEquals("542", Day11.findMiddleNode(list).toString());
        assertEquals(originalListString, list.toString()); // asssert internal structure is intact


        SinglyLinkedList nullCase = null;
        SinglyLinkedList emptyCase = new SinglyLinkedList();
        assertNull(Day11.findMiddleNode(nullCase));
        assertNull(Day11.findMiddleNode(emptyCase));

        SinglyLinkedList middleEven = new SinglyLinkedList();
        middleEven.append(3, 4, 5, 6);
        String middleOriginal = middleEven.toString();
        assertEquals("5", Day11.findMiddleNode(middleEven).toString());
        assertEquals(middleOriginal, middleEven.toString()); // asssert internal structure is intact

        SinglyLinkedList onlyOne = new SinglyLinkedList();
        onlyOne.append(6);
        String onlyOneOriginal = onlyOne.toString();

        assertEquals("6", Day11.findMiddleNode(onlyOne).toString());
        assertEquals(onlyOneOriginal, onlyOne.toString()); // asssert internal structure is intact
    }

    @Test
    void testHasCycle() {
        // GIVEN

        SinglyLinkedList list = new SinglyLinkedList();
        list.append(1, 2, 3, 4, 5);

        SinglyLinkedList cyclingList = new SinglyLinkedList();
        cyclingList.append(3, 4, 6, 7, 78);
        cyclingList.createCycle(2);


        assertFalse(Day11.hasCycle(list));
        assertTrue(Day11.hasCycle(cyclingList));

        SinglyLinkedList emptyList = new SinglyLinkedList();
        assertFalse(Day11.hasCycle(emptyList));

        SinglyLinkedList selfLoop = new SinglyLinkedList();
        selfLoop.append(1);
        selfLoop.createCycle(0); // Creates a self-loop
        assertTrue(Day11.hasCycle(selfLoop));

        SinglyLinkedList cycleAtStart = new SinglyLinkedList();
        cycleAtStart.append(1, 2, 3, 4, 5);
        cycleAtStart.createCycle(0); // Cycle back to head
        assertTrue(Day11.hasCycle(cycleAtStart));

        SinglyLinkedList cycleAtEnd = new SinglyLinkedList();
        cycleAtEnd.append(1, 2, 3, 4, 5);
        cycleAtEnd.createCycle(4); // Cycle back to the last node
        assertTrue(Day11.hasCycle(cycleAtEnd));
    }


}