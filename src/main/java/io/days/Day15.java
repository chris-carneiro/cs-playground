package io.days;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import org.apache.commons.math3.util.Pair;

import io.days.lib.tree.TreeNode;

public class Day15 {
    // Problem 1: Implement inorder, preorder, postorder traversals

    //  LEFT - RIGHT - ROOT
    public static void postOrderTraversalIterative(TreeNode binarySearchTree, List<Integer> result) {
        if (binarySearchTree == null) {
            return;
        }

        Deque<TreeNode> stack1 = new ArrayDeque<>();
        TreeNode current = binarySearchTree;
        stack1.push(current); // initialize root node

        Deque<TreeNode> stack2 = new ArrayDeque<>();

        while (!stack1.isEmpty()) {
            current = stack1.pop(); // processing the root ROOT

            stack2.push(current); // pushing in ORDER - ROOT RIGHT LEFT


            if (current.left != null) {
                stack1.push(current.left);  // processing LEFT order poping out as RIGHT from stack1 on next iteration and LEFT from stack2
            }

            if (current.right != null) {
                stack1.push(current.right); // processing RIGHT order poping out as LEFT from stack1 on next iteration and RIGHT from stack2
            }
        }

        while (!stack2.isEmpty()) {
            result.add(stack2.pop().value); // poping out in reverse ORDER - LEFT RIGHT ROOT (post order)
        }

    }

    // LEFT - ROOT - RIGHT
    public static void inOrderTraversalIterative(TreeNode bst, List<Integer> result) {
        if (bst == null) {
            return;
        }

        TreeNode current = bst;
        Deque<TreeNode> stack = new ArrayDeque<>();
        while (current != null || !stack.isEmpty()) {

            // going furthest left
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            result.add(current.value);

            // No need to check null, we need an exit condition
            current = current.right;
        }


    }

    // ROOT - LEFT - RIGHT
    public static void preOrderTraversalIterative(TreeNode bst, List<Integer> result) {
        if (bst == null) {
            return;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(bst);

        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            result.add(current.value);

            if (current.right != null) { // We want the right subtree processed after the left subtree
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }
    }


    public static Integer evalTreeHeight(TreeNode bst) {
        if (bst == null) {
            return 0;
        }
        // let's implement a pre order traversal
        // the idea is to count before the stack is empty
        Deque<Pair<TreeNode, Integer>> stack = new ArrayDeque<>();
        stack.push(new Pair<>(bst, 1));
        int maxDepth = 1;

        while (!stack.isEmpty()) {
            Pair<TreeNode, Integer> current = stack.pop();
            TreeNode node = current.getKey();
            int depth = current.getValue();

            maxDepth = Math.max(maxDepth, depth);

            if (node.right != null) {
                stack.push(new Pair<>(node.right, depth + 1));
            }

            if (node.left != null) {
                stack.push(new Pair<>(node.left, depth + 1));
            }
        }
        return maxDepth;
    }

    public static boolean isTreeBalanced(TreeNode tree) {

        if (tree != null) {
            return isTreeBalanced(tree.right);
        }
        if (tree.left == null && tree.right == null) {
            return true;
        }

        return false;
    }
}
