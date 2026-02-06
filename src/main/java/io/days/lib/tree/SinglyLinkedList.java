package io.days.lib.tree;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class SinglyLinkedList {

    public Node middle() {
        if (head == null) {
            return null;
        }

        Node current = head;
        int count = 0;
        while (current != null) {
            count++;
            current = current.next;
        }

        current = head;
        for (int i = 0; i < count / 2; i++) {
            current = current.next;
        }

        return current;
    }

    public Node middleSlowFast() {
        if (head == null) {
            return null;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null) {
            if (fast.next == null) {
                return slow;
            }

            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // isCycling() check if slow.next equals fast.next.next?


    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    public Node getHead() {
        return head;
    }

    public void prepend(Integer value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head; // this structure is so smart actually, we just need to tell the node
        // that the next node is the former head, and everything stays in place since the head has a reference to the next node too
        // and so on and so forth...
        head = newNode; // setting the new head as the prepended newNode
    }

    public void append(Integer value) {
        Node newNode = new Node(value); // create a node for the new value
        if (head == null) {
            head = newNode; // Checking whether we're adding the first value to the "list"
            return;
        }

        Node current = getLast();

        current.next = newNode; // adding the new value Node to the end of the tree
    }

    public Node getLast() {
        if (head == null) {
            return null;
        }

        Node current = head;
        while (current.next != null) { // going down the nodes
            current = current.next; // Looking for the last node the one that has no 'next' node (i.e next == null)
        }
        return current;
    }

    public void append(Integer... values) {
        Objects.requireNonNull(values);
        for (Integer value : values) {
            append(value);
        }
    }

    public boolean contains(Integer value) {
        if (head == null) {
            return false;
        }

        Node current = head;
        while (current != null) {
            if (Objects.equals(value, current.value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }


    public SinglyLinkedList reverse() {
        Node prev = null;  // Initialize prev to null (will become the "next" of the first node)
        Node current = head;  // Start at the beginning of the list
        Node next = null;  // Placeholder for saving the next node

        while (current != null) {  // Process until we reach the end of the list
            next = current.next; // Backing up next node before we change current.next

            current.next = prev; // Reverse the pointer - this is the key reversal step

            prev = current; // Move prev forward to current for the next iteration
            current = next; // Move current forward to the saved next node
        }
        head = prev; // Update the head to point to the new first node (previously last)
        return this;
    }


    public void createCycle(int position) {
        if (head == null) {
            return;
        }

        Node targetNode = head;
        for (int i = 0; i < position && targetNode != null; i++) {
            targetNode = targetNode.next;
        }
        if (targetNode == null) {
            return;
        }

        Node last = getLast();
        if (last != null) {
            last.next = targetNode;
        }
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        if (current == null) {
            return sb.append("null").toString();
        }

        // Use a HashSet to detect cycles
        Set<Node> visited = new HashSet<>();

        while (current != null && !visited.contains(current)) {
            visited.add(current);
            sb.append(current.value);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }

        // Check if we stopped due to a cycle
        if (current != null) {
            sb.append(" -> [CYCLE DETECTED]");
        } else {
            sb.append(" -> null");
        }

        return sb.toString();
    }

    public boolean hasCycle() {
        if (head == null) {
            return false;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (Objects.equals(fast, slow)) {
                return true;
            }
        }
        return false;
    }


    public static class Node {
        public final Integer value;
        Node next;

        public Node(Integer value) {
            this.value = value;
            next = null;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Node node = (Node) o;
            return Objects.equals(value, node.value);
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }
    }
}
