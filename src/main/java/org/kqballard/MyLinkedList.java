package org.kqballard;

public class MyLinkedList {

	Node head = null;
	Node tail = null;
	
	public class Node {
		int data;
		Node next = null;
	}
	
	public void push(int item) {
		
		Node newNode = new Node();
		newNode.data = item;
		newNode.next = head;
		
		// First node is both head and tail
		if (head == null) {
			tail = newNode;
		}
		head = newNode;
	}
	
	public void append(int item) {
		
		Node newNode = new Node();
		newNode.data = item;
		newNode.next = null;
		
		// First node is both head and tail
		if (head == null) {
			head = newNode;
		}
		if (tail != null) {
			tail.next = newNode;
		}
		tail = newNode;
	}
	
	public Node pop() {
		
		Node node = head;
		
		if (head != null) {
			head = head.next;
		}
		
		return node;
	}
	
	public String toString() {
		
		StringBuilder s = new StringBuilder();
		Node node = head;
		while (node != null) {
			s.append(node.data).append(node.next != null ? "->" : "");
			node = node.next;
		}
		return s.toString();
		
	}

	public void loopLastToPosition(int pos) {
		
		// No loop
		if (pos <= 0) {
			return;
		}
		
		// Attach last node to item at position i
		int i = 1;
		Node item = head;
		while (i < pos) {
			item = item.next;
			i++;
		}
		Node last = tail;
		last.next = item;
		
	}

	/*
	 * Detect and remove loop in tree
	 * 
	 * Traverse the list with two pointers/references
	 * Second moves at twice the rate as the first
	 * If second catches up to the first, there is a loop
	 */
	public boolean hasLoop() {
		
		Node slow = head;
		Node fast = head;
		while (slow != null && fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			if (slow.equals(fast)) {
				fast.next = null;
				return true;
			}
		}
		
		return false;
	}

	public void reverse() {
		
		Node current = head;
		Node previous = null;
		Node next = null;
		tail = current;
		while (current != null) {
			next = current.next;
			current.next = previous;
			previous = current;
			current = next;
		}
		head = previous;
	}
}
