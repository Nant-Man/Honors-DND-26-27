import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TestMyBST {

	Integer[] ints = { 3, 9, 7, 5, 4, 10, 5, 6, 2, 1, 8 };

	String[] strings = { "Judy", "Alice", "Lucas", "Henry", "Shriya", "Joshua", "Alex",
			"Remi", "James", "Jojo", "Grayden", "Morgan", "Matthew", "Nick",
			"Jayden", "Sam", "Rose", "Autrin", "Ava", "Daniel", "Owen", "Connor", "Runshi",
			"Boyan", "Garret", "Kai", "Ryder", "Max", "Olivia"};

	MyBST bst = new MyBST();

	MyBSTSolution bstsol = new MyBSTSolution();

	void identicalTrees(BinaryNodeSolution tree1, BinaryNode tree2) {
		LinkedList<BinaryNodeSolution> stack1 = new LinkedList<BinaryNodeSolution>();
		LinkedList<BinaryNode> stack2 = new LinkedList<BinaryNode>();
		stack1.push(tree1);
		stack2.push(tree2);
		while (!stack1.isEmpty() && !stack2.isEmpty()) {
			tree1 = stack1.pop();
			tree2 = stack2.pop();
			assertEquals(tree1.getValue(), tree2.getValue());
			assertEquals(tree1.getHeight(), tree2.getHeight());
			if (tree1.getLeft() != null)
				stack1.push(tree1.getLeft());
			if (tree1.getRight() != null)
				stack1.push(tree1.getRight());
			if (tree2.getLeft() != null)
				stack2.push(tree2.getLeft());
			if (tree2.getRight() != null)
				stack2.push(tree2.getRight());
		}

	}

	boolean verifyBST(BinaryNode node) {
		return verifyBST(node, null, null);
	}

	boolean verifyBST(BinaryNode node, Comparable min, Comparable max) {
		if (node == null)
			return true;
		if (min != null && node.getValue().compareTo(min) < 0)
			return false;
		if (max != null && node.getValue().compareTo(max) > 0)
			return false;
		return (verifyBST(node.getLeft(), min, node.getValue())
				&& verifyBST(node.getRight(), node.getValue(), max));
	}

	void fillListsWithData(Comparable[] list) {
		for (Comparable c : list) {
			assertEquals(bstsol.add(c), bst.add(c));
		}
	}

	@Test
	@DisplayName("[5] Test1 if your add and contains method works correctly")
	public void testAdd1() {
		fillListsWithData(ints);
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
	}

	@Test
	@DisplayName("[5] Test2 if your add and contains method works correctly")
	public void testAdd2() {
		fillListsWithData(strings);
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
	}

	@Test
	@DisplayName("[5] Test1 if your remove method works correctly")
	public void testRemove1() {
		fillListsWithData(ints);
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
		assertEquals(bstsol.remove(ints[ints.length - 1]), bst.remove(ints[ints.length - 1]));
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
		assertEquals(bstsol.remove(ints[4]), bst.remove(ints[4]));
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
		assertEquals(bstsol.remove(ints[0]), bst.remove(ints[0]));
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
	}

	@Test
	@DisplayName("[5] Test2 if your remove method works correctly")
	public void testRemove2() {
		fillListsWithData(strings);
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
		assertEquals(bstsol.remove(strings[strings.length - 1]), bst.remove(strings[strings.length - 1]));
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
		assertEquals(bstsol.remove(strings[4]), bst.remove(strings[4]));
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
		assertEquals(bstsol.remove(strings[0]), bst.remove(strings[0]));
		assertTrue(verifyBST(bst.getRoot()));
		identicalTrees(bstsol.getRoot(), bst.getRoot());
	}

	@Test
	@DisplayName("[5] Test1 if your toString method works correctly")
	public void testToString1() {
		fillListsWithData(ints);
		assertEquals(bstsol.toString(), bst.toString());
	}

	@Test
	@DisplayName("[5] Test2 if your toString method works correctly")
	public void testToString2() {
		fillListsWithData(strings);
		assertEquals(bstsol.toString(), bst.toString());
	}

	@Test
	@DisplayName("[5] Test1 if your min method works correctly")
	public void testMin1() {
		fillListsWithData(ints);
		assertEquals(bstsol.min(), bst.min());
	}

	@Test
	@DisplayName("[5] Test2 if your min method works correctly")
	public void testMin2() {
		fillListsWithData(strings);
		assertEquals(bstsol.min(), bst.min());
	}

	@Test
	@DisplayName("[5] Test1 if your max method works correctly")
	public void testMax1() {
		fillListsWithData(ints);
		assertEquals(bstsol.max(), bst.max());
	}

	@Test
	@DisplayName("[5] Test2 if your max method works correctly")
	public void testMax2() {
		fillListsWithData(strings);
		assertEquals(bstsol.max(), bst.max());
	}

}
