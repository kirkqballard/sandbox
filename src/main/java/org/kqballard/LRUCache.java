package org.kqballard;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/*
 * Least recently used cache
 * 
 * Most recently used/accessed key is at the head, least recently used key is at the tail
 * When accessed if key is in queue, move key to the head retaining rest of the order
 * If queue is full, first remove the tail
 * Cannot add key that is already in queue
 * 
 * Queue holds the key that is searched, ordered according to most recently used at the head and least recently used at the tail
 * Hash holds the value for each key in the queue
 */
public class LRUCache {

	final LinkedList<Integer> queue = new LinkedList<>();
	final Map<Integer, Integer> hash = new HashMap<>();
	final int size;
	
	public LRUCache(int size) {
		this.size = size;
	}
	
	/*
	 * Return value for key x if in the queue and move key x to front of queue, else return -1
	 */
	public int get(int key) {
		
		Integer val = hash.get(key);
		if (val == null) {
			// Not in queue
			return -1;
		}
		
		// Move key to front of queue;
		int index = queue.indexOf(key);
		queue.remove(index);
		queue.addFirst(key);
		
		return val;
	}
	
	/*
	 * If not x not in queue, set value y for key x, put key x first in queue, removing last item in queue if full
	 */
	public void set(int x, int y) {
		
		Integer val = hash.get(x);
		if (val != null) {
			// No action if key x already in queue
			return;
		}
		else {
			// If queue full, pop last item
			if (queue.size() == size) {
				int key = queue.removeLast();
				hash.remove(key);
			}
			
			// Add value y to front of queue
			queue.addFirst(x);
			hash.put(x,  y);
		}
		
	}
}
