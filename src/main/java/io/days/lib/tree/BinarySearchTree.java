package io.days.lib.tree;


import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class BinarySearchTree {

    public static TreeNode insertSkipDuplicates(TreeNode root, int value) {
        if (root == null) {
            return new TreeNode(value);
        }

        if (value < root.value) {
            root.left = insertSkipDuplicates(root.left, value);
        } else if (value > root.value) {
            root.right = insertSkipDuplicates(root.right, value);
        }

        return root;
    }

    public static TreeNode buildBST(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("array is null or empty");
        }
        TreeNode root = new TreeNode(array[0]);
        for (int i = 1; i < array.length; i++) {
            TreeNode current = root;
            while (true) {
                if (array[i] < current.value) {
                    if (current.left == null) {
                        current.left = new TreeNode(array[i]);
                        break;
                    } else {
                        current = current.left;
                    }
                } else {
                    if (current.right == null) {
                        current.right = new TreeNode(array[i]);
                        break;
                    } else {
                        current = current.right;
                    }
                }
            }
        }
        return root;
    }

    public static TreeNode insertDuplicatesRight(TreeNode root, int value) {
        if (root == null) {
//            System.out.println("Insert New Vertex(" + value + ")");
            return new TreeNode(value);
        }

//        System.out.println("Evaluating value " + value + " against parent vertex value " + root.value);
        if (value < root.value) {
//            System.out.println("Branching Left");
            root.left = insertDuplicatesRight(root.left, value);
//            System.out.println("LEFT Leaf(" + root.left + ")");
        } else {
//            System.out.println("Branching Right");
            root.right = insertDuplicatesRight(root.right, value);
//            System.out.println("RIGHT Leaf(" + root.right + ")");

        }
//        System.out.println("Back up to vertex " + root);
        return root;
    }

    public static TreeNode insertCountDuplicates(TreeNode root, int value) {
        if (root == null) {
//            System.out.println("Insert New Vertex(" + value + ")");
            return new TreeNode(value);
        }

//        System.out.println("Evaluating value " + value + " against parent vertex value " + root.value);
        if (value < root.value) {
//            System.out.println("Branching Left");
            root.left = insertCountDuplicates(root.left, value);
//            System.out.println("LEFT Leaf(" + root.left + ")");
        } else if (value > root.value) {
//            System.out.println("Branching Right");
            root.right = insertCountDuplicates(root.right, value);
//            System.out.println("RIGHT Leaf(" + root.right + ")");
        } else {
//            System.out.println("Increment Count for vertex " + root.value);
            root.count++;
        }
//        System.out.println("Back up to vertex " + root);
        return root;
    }

    public static void inOrderTraversal(TreeNode root, List<Integer> sortedList) {
        if (root == null) {
            return;
        }

        inOrderTraversal(root.left, sortedList);
        for (int i = 0; i < root.count; i++) {
            sortedList.add(root.value);
        }
        inOrderTraversal(root.right, sortedList);
    }

    public static void inOrderTraversalIterative(TreeNode root, List<Integer> sortedList) {
        if (root == null) {
            return;
        }
        // Right I didn't think about it, this DS is pretty new to me but its properties are so efficient for sorting.

        Deque<TreeNode> stack = new ArrayDeque<>();
        // We use the property of the stack to pop a sorted sequence
        // Combine to the Binary Search Tree property left.val < root.val < right.val

        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {

            while (current != null) {
                stack.push(current); // The first vertex pushed will be the root node, so that we can handle value that are greater than the root value(193), greater value will be in the right subtree.
                // Pushing the vertex not the leaf, hmm to keep the Tree structure intact ?
                // No, If we pushed the left leaf here, we would have null values for each right leaf when we are traversing the right subtree, unless there is a value lower than the current node ?
                current = current.left; // Once we are traversing the right subTree, this will always be null, and `current` will hold only right values at each iteration on.
            }
            current = stack.pop(); // Ohh because here we want the value of the current vertex not the next leaf- First pop is the root node
            sortedList.add(current.value); // To be able to add the value here

            current = current.right; // Once each left leaf has been visited, we start over from the bottom(?) vertex (stack pop() return the last in) so we keep the order
            // the bottom vertex from the right subtree will hold the biggest value of the right subtree, so I'm not sure, I'm probably missing something, I guess it should be starting from the parent vertex of the right subtree? (6)
        }
    }


    public static void inOrderTraversalIterativeReview(TreeNode root, List<Integer> sortedList) {
        if (root == null) {
            return;
        }
        Deque<TreeNode> visitedNode = new ArrayDeque<>();

        TreeNode current = root;

        while (current != null || !visitedNode.isEmpty()) {

            // Visit left subTree
            while (current != null) {
                visitedNode.push(current); // saving visited node - remember here we don't want the left or right, just the current node.
                current = current.left; // moving to the next left node
            }

            // Once we visited all the left node of the current parent
            // We process the values of the visited nodes
            current = visitedNode.pop();
            sortedList.add(current.value);

            current = current.right; // moving to the right subTree of the node

        }
    }

    public static void preOrderTraversal(TreeNode root, List<Integer> result) {
        if (root == null) {
            return;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            result.add(current.value);

            if (current.right != null) {
                stack.push(current.right);
            }

            if (current.left != null) {
                stack.push(current.left);
            }
        }
    }

    // The idea is to reverse a modified pre order traversal stack : Root -> Left -> Right
    // To a post order traversal. Using a second stack makes it easier to reverse it.
    // Use stack1 to insert in pre order in the stack2 then loop over the stack2 to pop the item in reverse

    //    Stack1 processes nodes in a modified pre-order (root, right, left)
//    Stack2 reverses this to get post-order (left, right, root)
    public static Deque<TreeNode> orderForPostOrderTraversal(TreeNode root, List<Integer> result) {
        if (root == null) {
            return null;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        Deque<TreeNode> stack2 = new ArrayDeque<>();
        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            stack2.push(current);


            if (current.left != null) {
                stack.push(current.left);
            }

            if (current.right != null) {
                stack.push(current.right);
            }


        }
        return stack2;
    }

    //    Visit left subtree first
    //    Then visit right subtree
    //    Only then process the current node

    //    Stack1 processes nodes in a modified pre-order (root, right, left)gi
//    Stack2 reverses this to get post-order (left, right, root)
    public static void postOrderTraversal(TreeNode bst, List<Integer> result) {
        if (bst == null) {
            return;
        }

        Deque<TreeNode> stack1 = new ArrayDeque<>();
        stack1.push(bst);

        Deque<TreeNode> stack2 = new ArrayDeque<>();
        while (!stack1.isEmpty()) {
            TreeNode current = stack1.pop();
            stack2.push(current);

            if (current.left != null) {
                stack1.push(current.left); // pushing left first here
            }

            if (current.right != null) {
                stack1.push(current.right);
                // then pushing right here, creates the 'Left -> Right' order on stack2. Right pops out first from stack1 then Left and both are pushed onto stack2 in the opposite order:
                // First Right, Then Left which make them pop out in reverse from stack2: Left -> Right
            }

        }
//        Deque<TreeNode> stack2 = orderForPostOrderTraversal(bst, result);
        while (!stack2.isEmpty()) {
            result.add(stack2.pop().value);
        }
    }


    public static void postOrderTraversalIterativeReview(TreeNode binarySearchTree, List<Integer> result) {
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
}

