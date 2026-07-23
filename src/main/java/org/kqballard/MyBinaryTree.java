package org.kqballard;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MyBinaryTree {

	private Node root = null;
	
	public enum NodeSide {
		LEFT,
		RIGHT
	}
	public class Node {
		
		int value;
		Node left = null;
		Node right = null;
		
		public Node(int data) {
			this(data, null, null);
		}
		
		public Node(int data, Node left, Node right) {
			this.value = data;
			this.left = left;
			this.right = right;
		}
	}
	
	private Node addRecursive(Node current, int value) {
		
	    if (current == null) {
	        return new Node(value);
	    }
	 
	    if (value < current.value) {
	        current.left = addRecursive(current.left, value);
	    }
	    else if (value > current.value) {
	        current.right = addRecursive(current.right, value);
	    }
	    else {
	        // value already exists
	        return current;
	    }
	 
	    return current;
	}
	
	public void add(int value) {
		
		if (root == null) {
			root = new Node(value);
		}
		else {
			addRecursive(root, value);
		}
	}
	
	public Node root() {
		return root;
	}

	public void add(NodeSide side, int i, int j) {

		Node node = root;
		while (node != null && node.value != i) {
			node = findNotBST(node, i);
		}
		if (NodeSide.LEFT.equals(side)) {
			node.left = new Node(j);
		}
		else {
			node.right = new Node(j);
		}
	}
	
	public Node find(int i) {
		return find(root, i);
	}
		
	public Node find(Node node, int i) {
		
		while (node != null && node.value != i) {
			if (node.value < i) {
				// Search to the right
				node = find(node.right, i);
			}
			else if (node.value > i ) {
				// Search to the left
				node = find(node.left, i);
			}	
		}
		
		return node;
	}
	
	public Node findNotBST(Node node, int i) {
		
		while (node != null && node.value != i) {
			Node right = find(node.right, i);
			Node left = find(node.left, i);
			if (right != null) {
				if (right.value == i) {
					node = right;
				}
				else {
					node = find(right, i);
				}
			}
			else if (left != null) {
				if (left.value == i) {
					node = left;
				}
				else {
					node = find(left, i);
				}
			}
		}
		
		return node;
	}

	public String verticalOrder() {
		
		// Transform the tree to a two dimensional array size of width and height
		Node[][] arr = toArray(root);
		
		// Need to know where each node is vertically
		
		return "";
	}

	private Node[][] toArray(Node node) {
		
		// First dimension is height
		// Second dimension is width
		int height = height(node);
		Map<Integer, List<Integer>> m = levelOrder(node);
		
		//width(node, 0, m);
		//int[][] nodesAsArray = new int[depth][width];
		
		return null;
	}

	/*
	 * Level order traversal of binary tree
	 * 
	 * Requires height
	 * Recursive (for each level)
	 * Record all values at given level in order for all levels
	 * Add values at each level, first left then right
	 * Breadth first search
	 */
	public Map<Integer, List<Integer>> levelOrder(Node node) {
		
		int height = height(node);
		Map<Integer, List<Integer>> levels = new TreeMap<Integer, List<Integer>>();
		for (int i = 1; i <= height; i++) {
			ArrayList<Integer> level = new ArrayList<Integer>();
			level.addAll(getLevel(node, i));
			levels.put(i, level);
		}
		return levels;
	}
	
	/*
	 * Get values per level at and below a given level
	 * 
	 * Recursive
	 * Breadth first search
	 */
	private List<Integer> getLevel(Node node, int level) {
		
		List<Integer> vals = new ArrayList<Integer>();
		if (node == null) {
			return vals;
		}
		if (level == 1) {
			vals.add(node.value);
		}
		else {
			// Keep going down until we're at level 1
			vals.addAll(getLevel(node.left, level - 1));
			vals.addAll(getLevel(node.right, level - 1));
		}
		
		return vals;
	}

	private void width(Node node, int level, Map<Integer,Integer> m) {
		
		if (node == null) {
			return;
		}
        if (m.containsKey(level)) {
            int count = m.get(level);
            m.put(level, count+1);
        }
        else {
            m.put(level, 1);
        }

        width(node.left, level + 1, m);
        width(node.right, level + 1, m);
	}

	int height(Node node) {
		
		if (node == null) {
			return 0;
		}
		// Max of left depth and right depth
//		int lHeight = height(node.left, currentDepth + 1) + 1;
//		int rHeight = height(node.right, currentDepth + 1) + 1;
//		
//		return Math.max(lHeight, rHeight);
		
		int lHeight = height(node.left);
		int rHeight = height(node.right);
		
		return Math.max(lHeight, rHeight) + 1;
	}
}
