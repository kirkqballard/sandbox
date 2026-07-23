package org.kqballard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyTrie {

	class Node {
		String key;
		boolean endOfWord;
		Map<Character, Node> children;
		
		Node(String key) {
			this.key = key;
			children = new HashMap<>();
		}
	}
	
	private Node root;
	
	public MyTrie() {
		root = new Node(" ");
	}
	
	public void insert(String word) {
		
		Node current = root;
		
		for (char c : word.toCharArray()) {
		    current = current.children.computeIfAbsent(c, n -> new Node(String.valueOf(c)));
		}
	    current.endOfWord = true;
	}
	
	public boolean find(String word) {
		
		Node current = root;
		
		for (char c : word.toCharArray()) {
		    current = current.children.get(c);
		    if (current == null) {
		    	return false;
		    }
		}
		
		return true;
	}
	
	public List<String> findAllWords(String prefix) {
		
		List<String> words = new ArrayList<>();
		
		// First find node for end of prefix
		Node seed = findNode(prefix);
		
		if (seed != null) {
			findWords(seed, prefix, words);
		}
		
		return words;
	}
	
	private Node findNode(String prefix) {
		
		Node current = root;
		
		for (char c : prefix.toCharArray()) {
		    current = current.children.get(c);
		    if (current == null) {
		    	return null;
		    }
		}
		
		return current;
	}

	private List<String> findWords(Node node, String prefix, List<String> words) {
		
		// If we're at the end of a word, add it to the list
		if (node.endOfWord) {
			words.add(prefix);
		}
		
		node.children.forEach((c, n) -> findWords(n, prefix + c, words));
		
		return words;
	}

	public static void main(String[] args) {
		
		MyTrie trie = new MyTrie();
		trie.insert("something");
		trie.insert("animal");
		trie.insert("cartographer");
		trie.insert("sourdough");
		trie.insert("cartwheel");
		trie.insert("arbitrary");
		trie.insert("someone");
		trie.insert("somebody");
		trie.insert("kind");
		trie.insert("kindness");
		trie.insert("kindergarten");
		trie.insert("sticky");
		trie.insert("anonymous");
		trie.insert("cartography");
		trie.insert("animate");
		
		String word = "cartwheel";
		System.out.println("Find " + word + ": " + trie.find(word));
		System.out.println();
		
		word = "cartwheels";
		System.out.println("Find " + word + ": " + trie.find(word));
		System.out.println();
		
		word = "kind";
		System.out.println("Find " + word + ": " + trie.find(word));
		System.out.println();
		
		word = "kinder";
		System.out.println("Find " + word + ": " + trie.find(word));
		System.out.println();
		
		word = "kindergartener";
		System.out.println("Find " + word + ": " + trie.find(word));
		System.out.println();
		
		word = "sour";
		System.out.println("Find " + word + ": " + trie.find(word));
		System.out.println();
		
		word = "soured";
		System.out.println("Find " + word + ": " + trie.find(word));
		System.out.println();
		
		word = "a";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
		
		word = "an";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
		
		word = "ani";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
		
		word = "c";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
		
		word = "cat";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
		
		word = "s";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
		
		word = "so";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
		
		word = "sou";
		System.out.println("Find words " + word + ": " + trie.findAllWords(word));
		System.out.println();
	}
}
