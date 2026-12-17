// Implements a BST with BinaryNode nodes
import java.util.ArrayList;

public class MyBST<E extends Comparable<E>> {
	
	private BinaryNode<E> root;  // holds the root of this BST

	// Constructor: creates an empty BST.
	public MyBST() {
		root = null;
	}

	public BinaryNode<E> getRoot() {
		return root;
	}
	
	public int getHeight() {
		return root == null ? -1 : root.getHeight();
	}

	// Returns true if this BST contains value; otherwise returns false.
	public boolean contains(E value) {
		return getNodeWithValue(value, root) != null;
		// BinaryNode<E> current = root;
		// if (value.compareTo(current.getValue()) > 0) {
		// 	current = current.getRight();
		// } else if (value.compareTo(current.getValue()) < 0) {
		// 	current = current.getLeft();
		// } else {
		// 	return true;
		// }
		// while (current != null) {
		// 	if (value.compareTo(current.getValue()) > 0) {
		// 		current = current.getRight();
		// 	} else if (value.compareTo(current.getValue()) < 0) {
		// 		current = current.getLeft();
		// 	} else {
		// 		return true;
		// 	}
		// }
		// return false;
	}

	public BinaryNode<E> getNodeWithValue(E value, BinaryNode<E> fromNode) {
		if (fromNode == null) {
			return null;
		}
		if (value.compareTo(fromNode.getValue()) > 0) {
			if (!fromNode.hasRight()) {
				return null;
			}
			return getNodeWithValue(value, fromNode.getRight());
		}
		if (value.compareTo(fromNode.getValue()) < 0) {
			if (!fromNode.hasLeft()) {
				return null;
			}
			return getNodeWithValue(value, fromNode.getLeft());
		}
		return fromNode;
	}

	// private boolean containsHelper(E value, BinaryNode<E> current) {
	// 	if (value.compareTo(current.getValue()) > 0) {
	// 		if (current.hasRight()) {
	// 			return false;
	// 		}
	// 		return containsHelper(value, current.getRight());
	// 	}
	// 	if (value.compareTo(current.getValue()) < 0) {
	// 		if (current.hasLeft()) {
	// 			return false;
	// 		}
	// 		return containsHelper(value, current.getLeft());
	// 	}
	// 	return true;
	// }

	// Adds value to this BST, unless this tree already holds value.
	// Returns true if value has been added; otherwise returns false.
	public boolean add(E value) {
		if (root != null) {
			return addHelper(value, root);
		}
		root = new BinaryNode<E>(value);
		return true;
		// if (contains(value)) {
		// 	return false;
		// }
		// BinaryNode<E> current = root;
		// BinaryNode<E> next;
		// boolean addRight;
		// if (value.compareTo(current.getValue()) > 0) {
		// 	next = current.getRight();
		// 	addRight = true;
		// } else {
		// 	next = current.getLeft();
		// 	addRight = false;
		// }
		// if (next == null) {
		// 	BinaryNode<E> newNode = new BinaryNode<E>(value);
		// 	newNode.setHeight(getHeight());
		// 	newNode.setParent(current);
		// 	if (addRight) {
		// 		current.setRight(newNode);
		// 	} else {
		// 		current.setLeft(newNode);
		// 	}
		// 	return true;
		// }
		// current = next;
		// while (next != null) {
		// 	if (value.compareTo(current.getValue()) > 0) {
		// 		next = current.getRight();
		// 		addRight = true;
		// 	} else {
		// 		next = current.getLeft();
		// 		addRight = false;
		// 	}
		// 	if (next == null) {
		// 		BinaryNode<E> newNode = new BinaryNode<E>(value);
		// 		newNode.setHeight(getHeight());
		// 		newNode.setParent(current);
		// 		if (addRight) {
		// 			current.setRight(newNode);
		// 		} else {
		// 			current.setLeft(newNode);
		// 		}
		// 	}
		// }
		// return true;
	}

	private boolean addHelper(E value, BinaryNode<E> current) {
		if (value.compareTo(current.getValue()) > 0) {
			if (!current.hasRight()) {
				BinaryNode<E> newNode = new BinaryNode<E>(value);
				newNode.setParent(current);
				current.setRight(newNode);
				return true;
			}
			return addHelper(value, current.getRight());
		}
		if (value.compareTo(current.getValue()) < 0) {
			if (!current.hasLeft()) {
				BinaryNode<E> newNode = new BinaryNode<E>(value);
				newNode.setParent(current);
				current.setLeft(newNode);
				return true;
			}
			return addHelper(value, current.getLeft());
		}
		return false;
	}

	// Removes value from this BST.  Returns true if value has been
	// found and removed; otherwise returns false.
	// If removing a node with two children: replace it with the
	//  largest node in the right subtree

	// to remove a node, replace its value with special child if exists
	// for special child, reconnect its parents to any children if exist

	public boolean remove(E value) {
		BinaryNode<E> toRemove = getNodeWithValue(value, root);
		if (toRemove == null) {
			System.out.println("value not in tree");
			return false;
		}

		if (toRemove.isLeaf() && toRemove.equals(root)) {
			root = null;
			return true;
		} else if (toRemove.isLeaf()) {
			BinaryNode<E> removeParent = toRemove.getParent();
			boolean isToRemoveParentLeft = toRemove.equals(removeParent.getLeft());
			if (isToRemoveParentLeft) {
				removeParent.setLeft(null);
			} else {
				removeParent.setRight(null);
			}
			return true;
		}
		
		BinaryNode<E> closestValueNode;
		if (toRemove.hasRight()) {
			closestValueNode = toRemove.getRight();
			while (closestValueNode.hasLeft()) {
				closestValueNode = closestValueNode.getLeft();
			}
		} else {
			closestValueNode = toRemove.getLeft();
			while (closestValueNode.hasRight()) {
				closestValueNode = closestValueNode.getRight();
			}
		}
		toRemove.setValue(closestValueNode.getValue());
		BinaryNode<E> closestParent = closestValueNode.getParent();
		boolean isClosestParentLeft = closestValueNode.equals(closestParent.getLeft());
		if (closestValueNode.hasLeft()) {
			BinaryNode<E> closestLeft = closestValueNode.getLeft();
			closestLeft.setParent(closestParent);
			if (isClosestParentLeft) {
				closestParent.setLeft(closestLeft);
			} else {
				closestParent.setRight(closestLeft);
			}
			return true;
		}
		if (closestValueNode.hasRight()) {
			BinaryNode<E> closestRight = closestValueNode.getRight();
			closestRight.setParent(closestParent);
			if (isClosestParentLeft) {
				closestParent.setLeft(closestRight);
			} else {
				closestParent.setRight(closestRight);
			}
			return true;
		}
		if (isClosestParentLeft) {
			closestParent.setLeft(null);
		} else {
			closestParent.setRight(null);
		}
		return true;
	}

	// public boolean remove(E value) {
	// 	// case remove root!
	// 	BinaryNode<E> toRemove = getNodeWithValue(value, root);
	// 	if (toRemove == null) {
	// 		System.out.println("can't remove it");
	// 		return false;
	// 	}
	// 	BinaryNode<E> parent = toRemove.getParent();
	// 	boolean isLeftOfParent = false;
	// 	if (parent != null) {
	// 		isLeftOfParent = parent.hasLeft() ? parent.getLeft().equals(toRemove) : false;
	// 		System.out.println(value + " is left of parent?: " + isLeftOfParent);
	// 	}
	// 	BinaryNode<E> closestValueNode;
	// 	boolean isClosestFromLeft;
	// 	if (toRemove.hasRight()) {
	// 		closestValueNode = toRemove.getRight();
	// 		while (closestValueNode.hasLeft()) {
	// 			closestValueNode = closestValueNode.getLeft();
	// 		}
	// 		isClosestFromLeft = false;
	// 	} else if (toRemove.hasLeft()) {
	// 		closestValueNode = toRemove.getLeft();
	// 		while (closestValueNode.hasRight()) {
	// 			closestValueNode = closestValueNode.getRight();
	// 		}
	// 		isClosestFromLeft = true;
	// 	} else {
	// 		// have no children
	// 		if (parent == null) {
	// 			root = null;
	// 			return true;
	// 		}
	// 		if (isLeftOfParent) {
	// 			parent.setLeft(null);
	// 		} else {
	// 			parent.setRight(null);
	// 		}
	// 		toRemove.setParent(null);
	// 		return true;
	// 	}
	// 	System.out.println("Closest node value: " + closestValueNode.getValue());
	// 	toRemove.setValue(closestValueNode.getValue());
	// 	if (isClosestFromLeft && closestValueNode.hasLeft()) {
	// 		closestValueNode.getParent().setRight(closestValueNode.getLeft());
	// 		closestValueNode.getLeft().setParent(closestValueNode.getParent());
	// 		return true;
	// 	}
	// 	// case where closest from right and has right
	// 	if (!isClosestFromLeft && closestValueNode.hasRight()) {
	// 		closestValueNode.getParent().setLeft(closestValueNode.getRight());
	// 		closestValueNode.getRight().setParent(closestValueNode.getParent());
	// 		return true;
	// 	}
	// 	System.out.println("Closest has no children");
	// 	// closest has no children
	// 	if (isClosestFromLeft) {
	// 		System.out.println("closest from left");
	// 		closestValueNode.getParent().setLeft(null);
	// 		return true;
	// 	}
	// 	System.out.println("closest from right");
	// 	closestValueNode.getParent().setRight(null);
	// 	return true;
		// do stuff woohoo
		// BinaryNode<E> parent = toRemove.getParent();
		// toRemove.setParent(null);
		// boolean isLeftOfParent = toRemove.equals(parent.getLeft());
		// // have to know if parent-toRemove related left or rightward
		// // one child case: simple replace
		// if (!toRemove.hasLeft() && !toRemove.hasRight()) {
		// 	if (isLeftOfParent) {
		// 		parent.setLeft(null);
		// 	} else {
		// 		parent.setRight(null);
		// 	}
		// 	return true;
		// }
		// if (toRemove.hasLeft() && !toRemove.hasRight()) {
		// 	BinaryNode<E> left = toRemove.getLeft();
		// 	toRemove.setLeft(null);
		// 	if (isLeftOfParent) {
		// 		parent.setLeft(left);
		// 	} else {
		// 		parent.setRight(left);
		// 	}
		// 	left.setParent(parent);
		// 	return true;
		// }
		// if (toRemove.hasRight() && !toRemove.hasLeft()) {

		// 	return true;
		// }
		// return true;
	// }
	
	// Returns the minimum in the tree
	public E min() {
		BinaryNode<E> nextLeft = root;
		while (nextLeft.hasLeft()) {
			nextLeft = nextLeft.getLeft();
		}
		return nextLeft.getValue();
	}
	
	// Returns the maximum in the tree.
	public E max() {
		BinaryNode<E> nextRight = root;
		while (nextRight.hasRight()) {
			nextRight = nextRight.getRight();
		}
		return nextRight.getValue();
	}

	// Returns a bracket-surrounded, comma separated list of the contents of the nodes, in order
	// e.g. [Apple, Cranberry, Durian, Mango]
	public String toString() {
		if (root == null) {
			return "[]";
		}
		ArrayList<E> aList = toStringHelper(root);
		StringBuilder str = new StringBuilder("[");
		for (int i = 0; i < aList.size(); i++) {
			str.append(aList.get(i).toString());
			String end = (i == aList.size() - 1) ? "]" : ", ";
			str.append(end);
		}
		return str.toString();
	}

	private ArrayList<E> toStringHelper(BinaryNode<E> current) {
		ArrayList<E> lhs = current.hasLeft() ? toStringHelper(current.getLeft()) : new ArrayList<E>();
		ArrayList<E> rhs = current.hasRight() ? toStringHelper(current.getRight()) : new ArrayList<E>();
		ArrayList<E> all = new ArrayList<>(lhs);
		all.add(current.getValue());
		all.addAll(rhs);
		return all;
	}

}
