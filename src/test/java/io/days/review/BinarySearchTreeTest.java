package io.days.review;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import benchmark.RandomUtils;
import io.days.lib.tree.BinarySearchTree;
import io.days.lib.tree.TreeNode;

class BinarySearchTreeTest {

    @Test
    void testInsertSkipDuplicates() {
        // GIVEN
        TreeNode root = null;
        int[] array = {193, 6, 2, 6, 27, 77, 80, 564};

        // WHEN
        for (int i : array) {
            root = BinarySearchTree.insertSkipDuplicates(root, i);
        }
        List<Integer> sortedList = new ArrayList<>();
        // THEN
        BinarySearchTree.inOrderTraversal(root, sortedList);
        System.out.println(sortedList);
    }

    @Test
    void testBuildBST() {
        // GIVEN
        int[] array = {193, 6, 2, 6, 27, 77, 80, 564};
        // WHEN
        TreeNode bst = BinarySearchTree.buildBST(array);

        // THEN
        TreeNode expected = null;
        for (int i : array) {
            expected = BinarySearchTree.insertDuplicatesRight(expected, i);
        }
        Assertions.assertNotNull(bst);
        Assertions.assertEquals(expected.toString(), bst.toString());
    }

    @Test
    void testInsertHandleDuplicates() {
        // GIVEN
        TreeNode root = null;
        int[] array = {193, 6, 2, 6, 27, 77, 80, 564};
        Integer[] expectedSorted = {2, 6, 6, 27, 77, 80, 193, 564};

        // WHEN
        for (int i : array) {
            root = BinarySearchTree.insertDuplicatesRight(root, i);
        }
        List<Integer> sortedList = new ArrayList<>();
        // THEN
        BinarySearchTree.inOrderTraversal(root, sortedList);
        Assertions.assertArrayEquals(expectedSorted, sortedList.toArray());
        System.out.println(sortedList);
    }

    @Test
    void testInsertCountDuplicates() {
        // GIVEN
        TreeNode root = null;
        int[] array = {193, 6, 2, 6, 27, 77, 80, 564};
        Integer[] expectedSorted = {2, 6, 6, 27, 77, 80, 193, 564};
        String treeNodeString = "{value=193, left={value=6, count=2, left={value=2}, right={value=27, right={value=77, right={value=80}}}}, right={value=564}}";

        // WHEN
        for (int i : array) {
            root = BinarySearchTree.insertCountDuplicates(root, i);
        }
        List<Integer> sortedList = new ArrayList<>();
        // THEN
        BinarySearchTree.inOrderTraversal(root, sortedList);
        Assertions.assertArrayEquals(expectedSorted, sortedList.toArray());
        Assertions.assertEquals(treeNodeString, root.toString());
        System.out.println(sortedList);

    }

    //    @Test
    void testInsertRandomArray() {
        // GIVEN
        TreeNode root = null;
        int[] array = RandomUtils.generateArray(10000000, 0, Integer.MAX_VALUE);

        // WHEN
        for (int value : array) {
            root = BinarySearchTree.insertCountDuplicates(root, value);
        }
        List<Integer> sortedList = new ArrayList<>();
        // THEN
        BinarySearchTree.inOrderTraversal(root, sortedList);
    }


    @Test
    void testInOrderTraversalIterative() {
        // GIVEN
        TreeNode root = null;
        int[] array = {193, 6, 2, 6, 27, 77, 80, 564};
        // WHEN
        for (int i : array) {
            root = BinarySearchTree.insertDuplicatesRight(root, i);
        }
        List<Integer> sortedList = new ArrayList<>();
        // THEN
        BinarySearchTree.inOrderTraversalIterative(root, sortedList);
        Integer[] expectedSorted = {2, 6, 6, 27, 77, 80, 193, 564};
        Assertions.assertTrue(!sortedList.isEmpty());
        Assertions.assertArrayEquals(expectedSorted, sortedList.toArray());
        System.out.println(sortedList);

    }

    @Test
    void testInOrderTraversalIterativeReview() {
        // GIVEN
        TreeNode root = null;
        int[] array = {193, 6, 2, 6, 27, 77, 80, 564};
        // WHEN
        for (int i : array) {
            root = BinarySearchTree.insertDuplicatesRight(root, i);
        }
        List<Integer> sortedList = new ArrayList<>();
        // THEN
        BinarySearchTree.inOrderTraversalIterativeReview(root, sortedList);

        Integer[] expectedSorted = {2, 6, 6, 27, 77, 80, 193, 564};
        Assertions.assertTrue(!sortedList.isEmpty());
        Assertions.assertArrayEquals(expectedSorted, sortedList.toArray());
        System.out.println(sortedList);

    }

    @Test
    void testPreOrderTraversal() {
        // GIVEN
        TreeNode root = null;
        int[] array = {20, 10, 30, 5, 15, 25, 35};

        // Build the tree
        for (int i : array) {
            root = BinarySearchTree.insertCountDuplicates(root, i);
        }

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.preOrderTraversal(root, result);


        // THEN
        Integer[] expectedStructure = {20, 10, 5, 15, 30, 25, 35};
        Assertions.assertArrayEquals(expectedStructure, result.toArray());
    }

    //    Visit all nodes in the left subtree recursively (using post-order)
//    Visit all nodes in the right subtree recursively (using post-order)
//    Visit the root node
    @Test
    void testPostOrderTraversal() {
        // GIVEN
        int[] array = {193, 6, 2, 27, 77, 80, 564};
        // WHEN
        TreeNode bst = BinarySearchTree.buildBST(array);

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(bst, result);

        // THEN
        Integer[] expectedArray = {2, 80, 77, 27, 6, 564, 193};

        Assertions.assertArrayEquals(expectedArray, result.toArray());

    }

    @Test
    void testPostOrderTraversal_SmallBalanced() {
        // GIVEN
        int[] array = {10, 5, 15, 3, 7, 12, 20};
        TreeNode bst = BinarySearchTree.buildBST(array);
    /*
         10
        /  \
       5    15
      / \   / \
     3   7 12  20
    */

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(bst, result);

        // THEN
        Integer[] expectedArray = {3, 7, 5, 12, 20, 15, 10};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPostOrderTraversal_LeftHeavy() {
        // GIVEN
        int[] array = {50, 40, 30, 20, 10};
        TreeNode bst = BinarySearchTree.buildBST(array);
    /*
        50
       /
      40
     /
    30
   /
  20
 /
10
    */

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(bst, result);

        // THEN
        Integer[] expectedArray = {10, 20, 30, 40, 50};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPostOrderTraversal_RightHeavy() {
        // GIVEN
        int[] array = {10, 20, 30, 40, 50};
        TreeNode bst = BinarySearchTree.buildBST(array);
    /*
    10
     \
      20
       \
        30
         \
          40
           \
            50
    */

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(bst, result);

        // THEN
        Integer[] expectedArray = {50, 40, 30, 20, 10};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPostOrderTraversal_WithDuplicates() {
        // GIVEN
        TreeNode root = null;
        int[] array = {15, 10, 20, 10, 15, 5, 25};

        // Build the tree using your method that handles duplicates
        for (int i : array) {
            root = BinarySearchTree.insertCountDuplicates(root, i);
        }
    /*
         15
        /  \
       10   20
      /       \
     5         25
    */

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(root, result);

        // THEN - duplicates should only appear once in the traversal
        Integer[] expectedArray = {5, 10, 25, 20, 15};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPostOrderTraversal_Complex() {
        // GIVEN
        int[] array = {100, 50, 150, 25, 75, 125, 175, 12, 37, 63, 87, 112, 137, 162, 187};
        TreeNode bst = BinarySearchTree.buildBST(array);
    /*
            100
           /    \
          50     150
         /  \    /  \
        25  75  125  175
       / \  / \  / \  / \
      12 37 63 87 112 137 162 187
    */

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(bst, result);

        // THEN
        Integer[] expectedArray = {12, 37, 25, 63, 87, 75, 50, 112, 137, 125, 162, 187, 175, 150, 100};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPostOrderTraversal_SingleNode() {
        // GIVEN
        TreeNode bst = new TreeNode(42);

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(bst, result);

        // THEN
        Integer[] expectedArray = {42};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPostOrderTraversal_EmptyTree() {
        // GIVEN
        TreeNode bst = null;

        // WHEN
        List<Integer> result = new ArrayList<>();
        BinarySearchTree.postOrderTraversal(bst, result);

        // THEN
        Integer[] expectedArray = {};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPostOrderTraversalIterativeReview() {
        // GIVEN
        int[] array = {16, 45, 89, 2, 45, 62, 1};

        // WHEN
        TreeNode bst = BinarySearchTree.buildBST(array);

        // THEN
        List<Integer> result = new ArrayList<>();
        Integer[] expectedArray = {1, 2, 62, 45, 89, 45, 16};
        BinarySearchTree.postOrderTraversalIterativeReview(bst, result);
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }
}