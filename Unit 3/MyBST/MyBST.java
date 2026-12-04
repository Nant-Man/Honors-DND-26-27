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
		return root.getHeight();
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

	private BinaryNode<E> getNodeWithValue(E value, BinaryNode<E> fromNode) {
		if (value.compareTo(fromNode.getValue()) > 0) {
			if (fromNode.hasRight()) {
				return null;
			}
			return getNodeWithValue(value, fromNode.getRight());
		}
		if (value.compareTo(fromNode.getValue()) < 0) {
			if (fromNode.hasLeft()) {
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
		return addHelper(value, root);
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
				current.setRight(newNode);
				newNode.setParent(current);
				return true;
			}
			return addHelper(value, current.getRight());
		}
		if (value.compareTo(current.getValue()) < 0) {
			if (!current.hasLeft()) {
				BinaryNode<E> newNode = new BinaryNode<E>(value);
				current.setLeft(newNode);
				newNode.setParent(current);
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
	public boolean remove(E value) {
		BinaryNode<E> toRemove = getNodeWithValue(value, root);
		if (toRemove == null) {
			return false;
		}
		// do stuff woohoo
		return true;
	}
	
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
