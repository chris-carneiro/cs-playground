package io.days;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.days.lib.tree.BinarySearchTree;
import io.days.lib.tree.TreeNode;

class Day15Test {

    @Test
    void testPostOrderTraversalIterative() {
        // GIVEN
        int[] array = {16, 45, 89, 2, 45, 62, 1};
        TreeNode bst = BinarySearchTree.buildBST(array);

        // WHEN

        // THEN
        List<Integer> result = new ArrayList<>();
        Integer[] expectedArray = {1, 2, 62, 45, 89, 45, 16};
        Day15.postOrderTraversalIterative(bst, result);
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testInOrderTraversalIterative() {
        // GIVEN
        int[] array = {16, 45, 89, 2, 45, 62, 1};
        TreeNode bst = BinarySearchTree.buildBST(array);

        // WHEN
        List<Integer> result = new ArrayList<>();
        Day15.inOrderTraversalIterative(bst, result);

        // THEN
        Integer[] expectedArray = {1, 2, 16, 45, 45, 62, 89};
        Assertions.assertArrayEquals(expectedArray, result.toArray());
    }

    @Test
    void testPreOrderTraversalIterative() {
        // GIVEN
        int[] array = {16, 45, 89, 2, 45, 62, 1};
        TreeNode bst = BinarySearchTree.buildBST(array);
        List<Integer> result = new ArrayList<>();

        // WHEN
        Day15.preOrderTraversalIterative(bst, result); // LEFT - RIGHT - ROOT

        // THEN
        Integer[] expectedArray = {16, 1, 2, 45, 89, 45, 62};

    }

    @Test
    void testEvalTreeHeight() {
        // GIVEN
        int[] root = {2};
        int[] height2Right = {2, 4};
        int[] height2Left = {24, 4};
        int[] heightDeeperRight = {16, 45, 89, 2, 45, 62, 1};
        int[] heightDeeperLeft = {16, 45, 44, 43, 42, 41, 40, 39, 38, 37, 36, 89, 2, 45, 62, 1};


        // WHEN
        // THEN
        Assertions.assertEquals(1, Day15.evalTreeHeight(BinarySearchTree.buildBST(root)));
        Assertions.assertEquals(2, Day15.evalTreeHeight(BinarySearchTree.buildBST(height2Right)));
        Assertions.assertEquals(2, Day15.evalTreeHeight(BinarySearchTree.buildBST(height2Left)));
        Assertions.assertEquals(5, Day15.evalTreeHeight(BinarySearchTree.buildBST(heightDeeperRight)));
        Assertions.assertEquals(11, Day15.evalTreeHeight(BinarySearchTree.buildBST(heightDeeperLeft)));
    }

    @Test
    void testTreeIsBalanced() {
        // GIVEN
        int[] root = {2};
        TreeNode oneNode = BinarySearchTree.buildBST(root);
        int[] twoNodes = {2, 4};
        TreeNode twoNodesTree = BinarySearchTree.buildBST(twoNodes);

        int[] perfectlyBalanced = {8, 4, 12, 2, 6, 10, 14};


        int[] balanced1 = {5, 3, 7, 2, 4, 6, 9, 1, 8, 10};


        int[] balanced2 = {7, 3, 9, 1, 5, 8, 10, 6};


        // WHEN
        // THEN
        Assertions.assertTrue(Day15.isTreeBalanced(null));
        Assertions.assertTrue(Day15.isTreeBalanced(oneNode));
        Assertions.assertTrue(Day15.isTreeBalanced(twoNodesTree));
        Assertions.assertTrue(Day15.isTreeBalanced(BinarySearchTree.buildBST(perfectlyBalanced)));
        Assertions.assertTrue(Day15.isTreeBalanced(BinarySearchTree.buildBST(balanced2)));
        Assertions.assertTrue(Day15.isTreeBalanced(BinarySearchTree.buildBST(balanced1)));
    }

    @Test
    void testTreeIsNotBalanced() {
        // GIVEN
//        int[] heightDeeperRight = {16, 45, 89, 2, 45, 62, 1};
//        int[] heightDeeperLeft = {16, 45, 44, 43, 42, 41, 40, 39, 38, 37, 36, 89, 2, 45, 62, 1};
        int[] rightHeavy = {3, 1, 5, 4, 7, 6, 8};
        int[] leftHeavy = {5, 3, 8, 2, 4, 1};
        int[] zigzagUnbalanced = {5, 2, 7, 1, 4, 6, 9, 3, 8, 10};

//        TreeNode deeperRight = BinarySearchTree.buildBST(heightDeeperRight);
//        TreeNode deeperLeft = BinarySearchTree.buildBST(heightDeeperLeft);


        // WHEN
        // THEN
//        Assertions.assertFalse(Day15.isTreeBalanced(deeperRight));
//        Assertions.assertFalse(Day15.isTreeBalanced(deeperLeft));
        TreeNode unbalancedRight = BinarySearchTree.buildBST(rightHeavy);
        Assertions.assertFalse(Day15.isTreeBalanced(unbalancedRight));
        Assertions.assertTrue(Day15.isTreeBalanced(BinarySearchTree.buildBST(leftHeavy)));
        Assertions.assertTrue(Day15.isTreeBalanced(BinarySearchTree.buildBST(zigzagUnbalanced)));
    }
}
