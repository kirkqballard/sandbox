package org.kqballard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.kqballard.MyBinaryTree.NodeSide;
import org.kqballard.MyLinkedList.Node;

public class AlgorithmsMain {

	interface Algorithm { void run(); }

	// TODO - Fix the algorithm methods to either not require parameters or to support them as input at runtime
	//  Also add more algorithms to the map below and implement them in this class
//	private static final Map<String, Algorithm> ALGORITHMS = Map.of(
//			"min-elements", AlgorithmsMain::findMinElements,
//			"non-repeating", AlgorithmsMain::findNonRepeatingElements,
//			"merge-sorted", AlgorithmsMain::mergeSortedArrays,
//			//...
//			"all", AlgorithmsMain::runAll
//	);
//
//	private static void runAll() {
//		ALGORITHMS.entrySet().stream()
//				.filter(e -> !"all".equals(e.getKey()))
//				.forEach(e -> e.getValue().run());
//	}

	static void main(String[] args) {

//		if (args.length == 0) {
//			System.out.println("Available: " + ALGORITHMS.keySet());
//			return;
//		}
//
//		for (String arg : args) {
//			Algorithm a = ALGORITHMS.get(arg.toLowerCase());
//			if (a == null) throw new IllegalArgumentException("Unknown algorithm: " + arg);
//			a.run();
//		}

        int[] arr0 = { 114, 114, 669, 996, 114, 336, 6547, 669, 225, 336, 669, 996, 669, 225 };
		int limit = 2;
		findMinElements(arr0, limit);

		findNonRepeatingElements(arr0);

		int[] arr1 = { 114, 336, 669, 996, 2048 };
		int[] arr2 = { 225, 452, 669, 888, 6547, 9105 };
		mergeSortedArrays(arr1, arr2);

		reverseLinkedList(Arrays.asList(1, 2, 2, 4, 5, 6, 6, 7, 8, 9, 10));

		trackMinValueOfStack(100);

		countOccurrences(2, 100);

		addLinkedLists();

		findLargestElements(3);

		//str1: "lrbbmqbhcdarzowkk";
		//str2: "hnwnkuewhsqmgbbuqcljj";
		//str1: "lrbbmqbhcdarzowkkyhiddqscdxrjmowfrx";
		//str2: "hnwnkuewhsqmgbbuqcljjivswmdkqtbxixmvtrrb";
		//str1: "lrbbmqbhcdarzowkkyhiddqscdxrjmowfrxsjybldbefsarcbynecdyggxxpklorellnmpapqfwkhopkmcoq";
		//str2: "hnwnkuewhsqmgbbuqcljjivswmdkqtbxixmvtrrbljptnsnfwzqfjmafadrrwsofsbcnuvqhffbsaqxwpqcaceh";
		calculateEditDistance("Saturday", "Sunday");

		int[] arr5 = { 114, 59, 126, 101, 78, 98, 107, 134, 123, 123, 141, 109, 93, 110 };

		solveStockSpanProblem(arr5);

		findNextLargerElement(arr5);

		findMaxContiguousSubArrays(arr5);

		findLargestNumber(arr5);

		findSmallestWindow("zoomlazapzo", "oza");

		findBooleanParentheses("T|T&F^T");

		findPythagoreanTriplet(new int[] {2, 5, 7, 4, 6, 3});

		findSumOfElements(new Integer[] {2, 5, 7, 4, 10, 3}, 11);

		findConnectedIslands(new int[]{1, 1, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 1, 0, 1, 0, 0, 1});

		doBinaryTreeStuff();

		countEdgesInShortestPath(100);

		findFactorial(20);

        findFibbonacciElement(9);

        isPalindrome("dabefcebads");
		
        isKPalindrome("dabefcebads", 2);

		findDuplicates(new int[] {1, 3, 4, 3, 5, 4, 100, 100});

		// LRU Cache
		LRUCache cache = new LRUCache(3);
		cache.set(1, 2);
		cache.set(2, 3);
		cache.set(1, 5);
		cache.set(4, 5);
		cache.set(6, 7);
		System.out.println("LRU cache: " + cache.get(4));
		System.out.println("LRU cache: " + cache.get(1));
		System.out.println();
		
		// Remove loop from linked list
		MyLinkedList list = new MyLinkedList();
		list.push(1);
		list.append(3);
		list.append(4);
		list.loopLastToPosition(1);
		System.out.println("Tree has loop: " + list.hasLoop());
		System.out.println();
		
		// Merge sort
		int mergeAndSearchArr[] = { 5, 14, 121, -77, 13, 49, 1, 10, 57, 95, 4, -100, 200, 330 };
		MySort.mergeSort(mergeAndSearchArr, 0, mergeAndSearchArr.length - 1);
		printArray("Merge sort: ", mergeAndSearchArr);
		System.out.println();
		
		// Binary search
		int index = MySearch.binarySearch(mergeAndSearchArr, 5, 0, mergeAndSearchArr.length - 1);
		System.out.println("Binary search recursive: " + index);
		index = MySearch.binarySearch(mergeAndSearchArr, 5);
		System.out.println("Binary search loop: " + index);
		System.out.println();

		calculateFrequency(new int[] {-5,-3,0,1,3,3,3,3,4,5}, 3);

		String[] anagrams = new String[] {"cat", "dog", "tac", "god", "act",  "tom marvolo riddle ","abc", "def",  "cab", "fed", "clint eastwood ", "i am lord voldemort", "elvis", "old west action",  "lives"};
		findAndGroupAnagrams(anagrams);

		// Reverse linked list
		MyLinkedList ll = new MyLinkedList()
				.push(9)
				.push(5)
				.push(4)
				.push(3)
				.push(7)
				.push(2)
				.push(1)
				.reverse();

		// Compound roots?
		String[] strs = new String[] {"rockstar", "tar", "rocks", "star", "stars", "star", "highway", "superhighway", "super", "way", "supper", "ways"};
		System.out.println("Compound roots: " + findCompoundRoots(strs));
		System.out.println();

//		str = "          ".trim();
//		long lnum = Long.parseLong(str);
		
		// Search sorted matrix
		int[][] matrix = new int[][]	{{6, 9, 10, 11, 12, 13},
	          							{14, 15, 17, 20, 22, 25},
	          							{27, 28, 30, 31, 32, 35},
	          							{38, 39, 46, 51, 77, 80}};

		// This has an infinite loop - need to fix
//		findInSortedMatrix(matrix, 46);

		// Grecian dial puzzle
		solveGrecianDialPuzzle();
	}

	/*
	 * Solve the Grecian dial puzzle
	 *
	 * TBD
	 */
	private static void solveGrecianDialPuzzle() {

		int[] addends = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 26};
		findAllWithSum(42, addends);

		List<List<Integer>> rings = new ArrayList<>();
		List<Integer> ring1 = Arrays.asList(3, 4, 6, 7, 8, 10, 11, 13, 14, 15, 17, 21);
		List<Integer> ring2 = Arrays.asList(3, 4, 7, 8, 9, 11, 12, 14, 15, 18, 20, 21, 26);
		List<Integer> ring3 = Arrays.asList(2, 3, 4, 5, 6, 8, 9, 10, 12, 13, 14, 17, 19, 21, 22, 26);
		List<Integer> ring4 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 16);
		rings.add(ring1);
		rings.add(ring2);
		rings.add(ring3);
		rings.add(ring4);

		Map<Integer, List<List<Integer>>> rays = solveGrecianDial();
//		System.out.println("Total possible combinations: " + rays.values().stream().map(list -> list.size()).mapToInt(size -> size).sum());
//
//		rays.entrySet().forEach(e -> {
//			System.out.println("Ring 4 value: " + e.getKey() + ", combinations: " + e.getValue().size());
//			System.out.println(e.getValue());
//		});
	}

	private static void findFibbonacciElement(int n) {

		/*
		 * Find the nth element in the Fibbonacci series
		 */
		int j;
		int[] lookup = new int[n +1];
		for (j = 0; j < n + 1; j++) lookup[j] = -1; // Initializing the look up table to have -1
		System.out.println(n + "th Fibbonacci: " + fibonacci(n, lookup));
		System.out.println();
	}

	private static void doBinaryTreeStuff() {
		int val;
		// Binary tree stuff - start
		MyBinaryTree tree = sizeOfBinaryTree(new int[]{6, 4, 8, 3, 9, 7, 5, 2, 10, 1, 23, 13, 17, 14, 21, 19, 24, 12});

		// Find the number of leaves in a binary tree
		int treeLeaves = leavesOfTree(tree.root());
		System.out.println("Leaves of tree: " + treeLeaves);
		System.out.println();

		// Find given value/node in a binary tree
		val = 0;
		MyBinaryTree.Node node = tree.find(val);
		System.out.println("Find node " + val + ": " + (node != null ? node.value : "not found"));
		System.out.println();

		// Is binary tree BST
		MyBinaryTree tree2 = new MyBinaryTree();
		tree2.add(5);
		tree2.add(NodeSide.LEFT, 5, 1);
		tree2.add(NodeSide.RIGHT, 5, 4);
		tree2.add(NodeSide.LEFT, 1, 2);
		tree2.add(NodeSide.RIGHT, 1, 7);
		tree2.add(NodeSide.LEFT, 4, 3);
		tree2.add(NodeSide.RIGHT, 4, 6);
		tree2.add(NodeSide.RIGHT, 6, 9);
		tree2.add(NodeSide.LEFT, 9, 0);
		boolean bst = treeIsBST(tree2.root());
		System.out.println("Is BST: " + bst);
		System.out.println();

		// Binary tree height
		System.out.println("Height: " + tree2.height(tree2.root()));
		System.out.println();

		// Binary tree level order traversal
		System.out.println("Level order: " + tree2.levelOrder(tree2.root()).values());
		System.out.println();

		// Vertical order of binary tree
//		tree2 = new MyBinaryTree();
//		System.out.println("Vertical order of tree: " + tree2.verticalOrder());
//		System.out.println();

		// Max difference between node and its ancestor
		System.out.println("Max difference: " + maxDiffNodes(tree2.root(), tree2.root().value, 0));
		System.out.println();
		// Binary tree stuff - end
	}

	private static void countEdgesInShortestPath(int n) {

		/*
		 * Count the number of edges in shortest path 1 to n given constraints
		 */
		Map<Integer, List<MyPair<Integer, Integer>>> graph = new HashMap<>();
		IntStream.rangeClosed(1, n).boxed().forEach(x -> graph.put(x, new ArrayList<MyPair<Integer, Integer>>()));
		graph.keySet().stream().forEach(x -> {
			List<MyPair<Integer, Integer>> edges = graph.get(x);
			edges.addAll(IntStream.rangeClosed(1, n).boxed().filter(y -> y != x).filter(y -> (y == x + 1|| y == x * 3)).map(y -> new MyPair<Integer, Integer>(y, 0)).collect(Collectors.toList()));
		});
		System.out.println("Edges in shortest path: " + countSteps(graph, 1, 0, n));
		System.out.println();
	}

	private static void findLargestNumber(int[] nums) {

		/*
		 * Find the largest number that can be created from an array of numbers
		 */
		printArray("Array values: ", nums);
		StringBuilder s = new StringBuilder();
		// Sort numbers descending as strings
		List<String> l = IntStream.of(nums).boxed().map(num -> String.valueOf(num)).sorted((string1, string2) -> string2.compareTo(string1)).collect(Collectors.toList());
		l.forEach(num -> s.append(num));
		System.out.println("Largest number: " + s.toString());
		System.out.println("Largest number: " + largestNumber(nums));
		System.out.println();
	}

	private static void findSumOfElements(Integer[] nums, int sum) {

		/*
		 * Find given sum of two elements in array
		 */
		printArray("Array values: ", Arrays.stream(nums).mapToInt(Integer::intValue).toArray());
		boolean foundSum = false;
		int j;
		int i;
		i  = 0;
		while (!foundSum && i < nums.length) {
			for (j = i + 1; j < nums.length; j++) {
				if (nums[i] + nums[j] == sum) {
					System.out.println("Found sum: " + sum + " = " + nums[i] + " + " + nums[j]);
					System.out.println();
					foundSum = true;
					break;
				}
			}
			i++;
		}
		// Alternative with sorting
		List<Integer> numsList = Arrays.asList(nums);
		Collections.sort(numsList);
		int left = 0;
		int right = numsList.size() - 1;
		int val;
		while (right >= left) {
			val = numsList.get(left) + numsList.get(right);
			if (sum < val) {
				right--;
			}
			else if (sum > val) {
				left++;
			}
			else {
				System.out.println("Found sum with sorting: " + sum + " = " + numsList.get(left) + " + " + numsList.get(right));
				System.out.println();
				break;
			}
		}
		// Alternative with hash
		List<Integer> diffs = new ArrayList<>();
		for (i = 0; i < nums.length; i++) {
			diffs.add(sum - nums[i]);
		}
		for (i = 0; i < nums.length; i++) {
			if (diffs.contains(nums[i])) {
				System.out.println("Found sum with hash: " + sum + " = " + nums[i] + " + " + Integer.valueOf(sum - nums[i]));
				System.out.println();
				break;
			}
		}
	}

	private static void findMaxContiguousSubArrays(int[] arr) {

		/*
		 * Find the maximum contiguous sub arrays in given array of numbers
		 */
		int subArrSize = 3;
		List<Integer> maxVals = new ArrayList<>();
		int i = 0;
		while (i + subArrSize <= arr.length) {
			// Get the sub array
			maxVals.add(IntStream.of(Arrays.copyOfRange(arr, i, i++ + subArrSize)).max().getAsInt());
		}
		System.out.println("Max values: " + maxVals);
		System.out.println();
	}

	private static void findNextLargerElement(int[] arr) {

		/*
		 * Find the next larger element in array
		 */
		printArray("Array values: ", arr);
		Integer[] nextLarger = new Integer[arr.length];
		int i;
		int j;
		for (i = 0; i < arr.length; i++) {
			j = i + 1;
			while (j < arr.length && arr[j] <= arr[i]) {
				j++;
			}
			nextLarger[i] = j < arr.length ? arr[j] : -1;
		}
		System.out.println("Next larger: " + Arrays.asList(nextLarger));
		System.out.println();
	}

	private static MyBinaryTree sizeOfBinaryTree(int[] values) {

		/*
		 * Calculate the size of a binary tree
		 */
		printArray("Binary tree values: ", values);
		MyBinaryTree tree = new MyBinaryTree();
		IntStream.of(values).forEach(v -> tree.add(v));
		int treeSize = sizeOfTree(tree.root());
		System.out.println("Size of tree: " + treeSize);
		System.out.println();
		return tree;
	}

	private static void findConnectedIslands(int[] values) {

		/*
		 * Find connected islands in a list of numbers representing a 2D grid of 1s and 0s
		 */
		printArray("Array values: ", values);
		ArrayList<Integer> A = new ArrayList<>();
		A.addAll(IntStream.of(values).boxed().collect(Collectors.toList()));
		int N = 4;
		int M = 5;
		int islands = findConnectedIslands(A, N, M);
		System.out.println("Connected islands: " + islands);
		System.out.println();
	}

	private static void findBooleanParentheses(String str1) {

		/*
		 * Determine if a string contains boolean parenthesization
		 */
		int k;
		int i;
		int j;
		int strLen = str1.length();
		int dp[][][]=new int[2][strLen][strLen];
		char s1[] = str1.toCharArray();
		for (i = 0; i < 2; i++) {
			for (j = 0; j < strLen; j++) {
				for (k = 0; k < strLen; k++) {
					dp[i][j][k]= -1;
				}
			}
		}

		int numTrue = booleanParentheses(str1, 0, strLen - 1, true, dp);
		System.out.println("Parentheses true: " + numTrue);
		System.out.println();
	}

	private static void findPythagoreanTriplet(int[] nums) {

		/*
		 * Determine if an array of numbers contains a pythagorean triplet
		 */

		// Convert each element to its square
		List<Integer> squares = IntStream.of(nums).map(n -> n * n).boxed().collect(Collectors.toList());

		// See if sum of any two equals any of the others
		boolean triplet = false;
		int i  = 0;
		int j;
		while (!triplet && i < squares.size()) {
			for (j = i + 1; j < squares.size(); j++) {
				if (squares.contains(squares.get(i) + squares.get(j))) {
					triplet = true;
					break;
				}
			}
			i++;
		}
		System.out.println("Pythagorean triplet: " + triplet);
		System.out.println();
	}

	private static void solveStockSpanProblem(int[] arr) {

		/*
		 * Solve the stock span problem
		 */
		int i;
		int j;
		printArray("Stock values: ", arr);
		Integer[] spans = new Integer[arr.length];
		for (i = arr.length - 1; i >= 0; i--) {
			int currVal = arr[i];
			j = i - 1;
			int span = 1;
			while (j >= 0 && arr[j--] <= currVal) {
				span++;
			}
			spans[i] = span;
		}
		final StringBuilder s = new StringBuilder();
		Arrays.asList(spans).forEach(sp -> s.append(sp).append(" "));
		System.out.println("Spans: " + s);
		System.out.println();
	}

	private static StringBuilder findLargestElements(int numLargest) {

		/*
		 * Print given number of largest elements in an array (with stream and with priority queue)
		 */
		int[] arr4 = { 114, 59, 669, 996, 1024, 336, 6547, 432, 225, 336, 669, 996, 888, 226 };
		int[] largest = IntStream.of(arr4).sorted().skip(arr4.length - numLargest).toArray();
		final StringBuilder s = new StringBuilder();
		s.setLength(0);
		int i = numLargest - 1;
		while (i >= 0) {
			s.append(largest[i--]).append(" ");
		}
		System.out.println(numLargest + " largest with stream: " + s);
		System.out.println();

		Queue<Integer> q = new PriorityQueue<>(arr4.length, Collections.reverseOrder());

		for (i = 0; i < arr4.length; i++) {
			q.add(arr4[i]);
		}
		s.setLength(0);
		for (i = 0; i < numLargest; i++) {
			s.append(q.poll()).append(" ");
		}
		System.out.println(numLargest + " largest with priority queue: " + s);
		System.out.println();
		return s;
	}

	private static void calculateEditDistance(String str1, String str2) {

		/*
		 * Edit distance of two strings
		 */
		System.out.println("String 1: " + str1);
		System.out.println("String 2: " + str2);
		System.out.println("Edit distance: " + editDistance(str1, str2));
		System.out.println();
	}

	private static void findSmallestWindow(String str1, String str2) {

		/*
		 * Find the smallest window of a string containing all characters of another string
		 */
		int i;
		int subArrSize;
		char[] chars1 = new char[str1.length()];
		char[] chars2 = new char[str2.length()];
		str1.getChars(0, str1.length(), chars1, 0);
		str2.getChars(0, str2.length(), chars2, 0);
		List<String> split2 = Arrays.asList(str2.split(""));
		subArrSize = str2.length();
		i = 0;
		String window = "";
		// Scan str1 in pieces starting from length of str2 and growing until/if all characters found
		while (window.isEmpty() && subArrSize < chars1.length) {
			while (i + subArrSize <= chars1.length) {
				// Check forward sub arrays
				List<String> str3 = Arrays.asList(String.copyValueOf(chars1, i++, subArrSize).split(""));
				if (str3.containsAll(split2)) {
					window = str3.stream().reduce("", (a, b) -> a.concat(b));
					break;
				}
			}
			i = 0;
			subArrSize++;
		}
		System.out.println("Smallest window: " + window);
		System.out.println();
	}

	private static void addLinkedLists() {

		/*
		 * Add numbers represented by linked lists
		 */
		MyLinkedList list1 = new MyLinkedList();
		MyLinkedList list2 = new MyLinkedList();

		// 3459 & 127
		list1.push(9);
		list1.push(5);
		list1.push(4);
		list1.push(3);
		list2.push(7);
		list2.push(2);
		list2.push(1);

		System.out.println("List1: " + list1.toString());
		System.out.println("List2: " + list2.toString());

		MyLinkedList sumList = addTwoLists(list1, list2);
		System.out.println("List1 + List2: " + sumList.toString());
		System.out.println();
	}

	private static void countOccurrences(int digit, int max) {

		// Count number of times a digit appears in series of numbers
		final StringBuilder s = new StringBuilder();
		IntStream.rangeClosed(0, max).forEach(num -> s.append(num));
		System.out.println("Digits as string: " + s.toString());
		System.out.println("Count of " + digit + ": " + s.chars().filter(c -> Character.getNumericValue(c) == digit).count());
		System.out.println();
	}

	private static void trackMinValueOfStack(int maxElements) {
		// Special stack that tracks min value
		SpecialStack stack = new SpecialStack(maxElements);
		int z;
		for (z = 0; z < maxElements; z++) {
			int item = (int) Math.round(Math.random() * 10 * Math.random() * 100);
			System.out.println("Pushed: " + stack.push(item));
		}
		System.out.println("Initial min: " + stack.getMin());
		for (z = 0; z < maxElements; z++) {
			System.out.println("Min: " + stack.getMin() + ", Popped: " + stack.pop());
		}
		System.out.println();
	}

	private static void reverseLinkedList(List<Integer> list) {

		/*
		 * Reverse groups of items in linked list
		 */
		printList("List: ", list);
		LinkedList<Integer> l1 = new LinkedList<Integer>();
		l1.addAll(list);
		LinkedList<Integer> l2 = (LinkedList<Integer>) l1.clone();
		int partSize = 3;
		int partNums = (int) Math.ceil((double)l1.size() / partSize);
		int[][] arrMain = new int[partNums][partSize];
		int partIndex = partSize - 1;
		int partNum = 0;
		int offset = 0;
		Iterator<Integer> iter = l1.iterator();
		while (iter.hasNext()) {
			int elem = iter.next();
			//arrMain[partNum][partIndex--] = elem;
			while (partIndex >= l1.size()) partIndex--;
			l2.set(partIndex--, elem);
			// This part is reversed - move on to next part
			if (partIndex < 0 || partIndex <= (offset - partSize)) {
				partNum++;
				offset = ((partNum + 1) * partSize) - 1;
				partIndex = offset;
			}
		}

		// Put the reversed parts back into linked list
//		for (int x = 0; x < partNums; x++) {
//			for (int y = 0; y < partSize; y++) {
//				l2.add(arrMain[x][y]);
//			}
//		}

		printList("Reversed list: ", l2);
		System.out.println();
	}

	private static void findFactorial(int i) {
		// Factorial
		System.out.println(i + " factorial: " + factorial(i));
		System.out.println();
	}

	private static void mergeSortedArrays(int[] arr1, int[] arr2) {

		/*
		 *  Merge sorted arrays
		 */
		printArray("Array values: ", arr1);
		printArray("Array values: ", arr2);
		Integer[] arr3 = new Integer[arr1.length + arr2.length];
		int i = 0;
		int j = 0;
		int k = 0;

		while (i < arr1.length || j < arr2.length) {
			if (i < arr1.length && j < arr2.length) {
				// // Not at the end of either - keep checking
				// Put smaller value into merge array and move to next element in that array
				if (arr1[i] < arr2[j]) {
					arr3[k] = arr1[i++];
				}
				else {
					arr3[k] = arr2[j++];
				}
			}
			else if (i < arr1.length) {
				// Reached end of second array so add the rest of first array to merge array
				arr3[k] = arr1[i++];
			}
			else {
				// Reached end of first array so add the rest of second array to merge array
				arr3[k] = arr2[j++];
			}
			k++;
		}

		System.out.println("Merged sorted arrays: " + Arrays.asList(arr3).toString());
	}

	private static void findNonRepeatingElements(int[] arr) {
		/*
		 *  Find non-repeating element
		 *
		 *  Hold repeats in list
		 *  Iterate array from start
		 *  Iterate array a second time starting from next element after first iteration index
		 *  If end of second iteration is complete without an element equal to element from
		 *  first iteration, then element from first iteration is non-repeating
		 */
		printArray("Array values: ", arr);
		List<Integer> repeats = new ArrayList<>();
		for (int i = 0; i < arr.length; i++) {
			if (repeats.contains(arr[i])) {
				continue;
			}
			int j;
			for (j = i + 1; j < arr.length; j++) {
				if (!repeats.contains(arr[j]) && arr[i] == arr[j]) {
					repeats.add(arr[i]);
					break;
				}
			}
			if (j == arr.length) {
				// Non-repeating
				System.out.println("Found a non-repeat: " + arr[i]);
				break;
			}
		}
	}

	private static void findMinElements(int[] arr, int limit) {
		/*
		 *  Find n minimum elements
		 *
		 *  Sort unique values in array and take first n
		 *  Stream distinct, sorted and limit does the job
		 */
		printArray("Array values: ", arr);
		int[] mins = IntStream.of(arr).distinct().sorted().limit(limit).toArray();
		System.out.println("First min: " + mins[0] + ", Second min: " + mins[1]);
		System.out.println();
	}

	private static void printArray(String label, int[] arr) {
		System.out.println(label + IntStream.of(arr).boxed().collect(Collectors.toList()));
		System.out.println();
	}

	private static void printArray(String label, String[] anagrams) {
		System.out.println(label + Arrays.asList(anagrams));
		System.out.println();
	}

	private static void printList(String label, List<Integer> list) {
		System.out.println(label + list.toString());
		System.out.println();
	}

	private static void findAllWithSum(int sum, int[] addends) {
		// TODO - implement this
		/*
		 * Find all combinations of numbers in an array that sum to a given value
		 *
		 * Iterate the array and sum each set of two numbers
		 * This is stored in a map of the sum and the two numbers that make it up
		 */
//		for (int i = 0; i < addends.length; i++) {
//			for (int j = i + 1; j < addends.length; j++) {
//
//			}
//		}
//
//		return null;
		// create a sorted list to easily prune branches that exceed the target sum
		List<Integer> l = IntStream.of(addends).boxed().sorted(Integer::compareTo).collect(Collectors.toList());
		backtrack(l, sum, 0, new ArrayList<>(), 0);
	}

	private static void backtrack(List<Integer> numbers, int target, int currentSum, List<Integer> currentList, int startIndex) {
		// Base case: if current sum matches target, print the valid subset
		if (currentSum == target) {
			System.out.println("Combination found: " + currentList);
			return;
		}

		// Loop through the remaining candidates
		for (int i = startIndex; i < numbers.size(); i++) {
			int num = numbers.get(i);

			// Optimization: If adding the next smallest number exceeds target, break the loop
			if (currentSum + num > target) {
				break;
			}

			// Skip duplicate elements to avoid printing duplicate subsets
			if (i > startIndex && numbers.get(i).equals(numbers.get(i - 1))) {
				continue;
			}

			// Include the current element
			currentList.add(num);

			// Recursively search with the updated sum (i + 1 ensures each element is used once)
			backtrack(numbers, target, currentSum + num, currentList, i + 1);

			// Backtrack: Remove the element before the next iteration
			currentList.remove(currentList.size() - 1);
		}
	}
	
	private static String findCompoundRoots(String[] words) {
		
		List<List<String>> roots = new ArrayList<>();
		
		Set<String> s = new HashSet<String>(Arrays.asList(words));
		for (int i = 0; i < words.length; i++) {
			String str = words[i];
			int j = 1;
			while (j < str.length()) {
				String sub1 = str.substring(0, j);
				if (s.contains(sub1)) {
					// Find 
//					findRoots()
				}
				String sub2 = str.substring(j, str.length());
				
				j++;
			}
		}
		
		return null;
	}

	public static int calculateFrequency(int arr[], int key) {
		
		// Finding the (min) index of the first occurrence
		int arrSize = arr.length;
		int start = 0, end = arrSize - 1, mid, result = -1;
		while (start <= end) {
			mid = (start + end) / 2;
			if (arr[mid] == key) {
				result = mid;
				end = mid - 1;
			} else if (arr[mid] > key) {
				end = mid - 1;
			} else if (arr[mid] < key) {
				start = mid + 1;
			}
		}

		// Finding the (max) index of the second occurrence
		int start1 = 0, end1 = arrSize - 1, mid1, result1 = -1;
		while (start1 <= end1) {
			mid1 = (start1 + end1) / 2;
			if (arr[mid1] == key) {
				result1 = mid1;
				start1 = mid1 + 1;
			} else if (arr[mid1] > key) {
				end1 = mid1 - 1;
			} else if (arr[mid1] < key) {
				start1 = mid1 + 1;
			}
		}

		// If one of them is not found, return their difference
		if (result == -1 || result1 == -1)
			return (result1 - result);

		System.out.println("The key \""+ key + "\" occurs " + (result1 - result + 1) + " times in the array");
		System.out.println();
		return (result1 - result + 1);
	}

	  /*
	 * Search for target in sorted matrix
	 * 
	 * Flatten matrix into 1-d array then binary search
	 */
	private static void findInSortedMatrix(int[][] matrix, int target) {
		
		int numRows = matrix.length;
		int numCols = matrix[0].length;
		int min = 0;
		int max = numRows * numCols - 1;
		int mid = 0;
		int row;
		int col;

		String foundIt = "Not found";
		while (min <= max) {
			mid = (min + max) / 2;
			row = mid / numCols;	// ?
			col = mid % numCols;	// ?
			if (target < matrix[row][col]) {
				max = mid - 1;
			}
			else if (target > matrix[row][col]) {
				min = mid + 1;
			}
			else {
				foundIt = "Found at row " + row + ", col " + col;
			}
		}

        System.out.println("Search sorted matrix for " + target + ": " + foundIt);
		System.out.println();
	}

	/*
	 * Find duplicate values in an array
	 * 
	 * Sort values in input
	 * Iterate values and increment second iteration from current value until it finds a different value
	 * If second iteration doesn't make it to the end, we have a duplicate value
	 */
	private static void findDuplicates(int[] arr) {

		List<Integer> dups = new ArrayList<>();
		Arrays.sort(arr);
		for (int i = 0; i < arr.length; i++) {
			if (dups.contains(arr[i])) {
				continue;
			}
			int j = i + 1;
			while (j < arr.length && arr[i] != arr[j]) {
				j++;
			}
			if (j < arr.length) {
				dups.add(arr[i]);
			}
		}

		System.out.println("Duplicates: " + dups);
		System.out.println();
	}

	/*
	 * Find and group anagrams in an array of strings
	 * 
	 * Sort values in input
	 * Any two or more sorted values that match are anagrams
	 * Retain indexes from input to map back to unsorted values
	 */
	private static void findAndGroupAnagrams(String[] anagrams) {

		// Hold sorted version of values with matching input indexes
		printArray("Array values: ", anagrams);
		Map<String, List<Integer>> sorted = new HashMap<>();
		for (int i = 0; i < anagrams.length; i++) {
			char[] c = anagrams[i].toCharArray();
			Arrays.sort(c);
			String s = new String(c);
			List<Integer> l = sorted.get(s);
			if (l == null) {
				l = new ArrayList<Integer>();
				
			}
			l.add(i);
			sorted.put(s, l);
		}
		
		StringBuilder s = new StringBuilder();
		List<String> groupedAnagrams = sorted.values().stream().filter(l -> l.size() > 1).map(l -> {
			s.setLength(0);
			s.append("[ ");
			l.forEach(i -> s.append(anagrams[i]).append(" "));
			s.append("]");
			return s.toString();
		}).collect(Collectors.toList());

		System.out.println("Grouped anagrams: " + groupedAnagrams);
		System.out.println();
	}

	/*
	 * Palindrome
	 * 
	 * Compare each character in forward and reverse direction
	 * If not equal, then not a palindrome
	 * Break at the middle to optimize
	 */
	private static boolean isPalindrome(String str) {
		
		int j = str.length() - 1;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(j--) != str.charAt(i)) {
				System.out.println(str + " is not a palindrome");
				System.out.println();
				return false;
			}
			if (j <= i) {
				break;
			}
		}

		System.out.println(str + " is a palindrome");
		System.out.println();
		return true;
	}
	
	/*
	 * Palindrome by removing at most k characters
	 * 
	 * Recursive
	 * Compare each character in forward and reverse direction
	 * If not equal, then check if palindrome by removing character first in forward then in reverse
	 * If removing more than k characters, then not k-palindrome 
	 * Break at the middle to optimize
	 */
	private static boolean isKPalindrome(String str, int k) {
		
		if (k < 0) {
			return false;
		}
		int j = str.length() - 1;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(j) != str.charAt(i)) {
				// Try removing charAt(i)
				StringBuilder s = new StringBuilder(str);
				s.deleteCharAt(i);
				if (!isKPalindrome(s.toString(), k - 1)) {
					// Try removing charAt(j)
					s = new StringBuilder(str);
					s.deleteCharAt(j);
					return isKPalindrome(s.toString(), k - 1);
				}
			}
			if (--j <= i) {
				break;
			}
		}

		System.out.println(str + " is a " + k + "-palindrome");
		System.out.println();
		return true;
	}

	/*
	 * Recursively find the factorial value of a number
	 *
	 * Valid values are positive integers
	 * Factorial of 0 = 1 (definition)
	 * If number = 1 factorial = 1
	 * Return current number * factorial of number - 1
	 */
	private static long factorial(long i) {
		
		if (i < 0) throw new IllegalArgumentException("Invalid number!");
		return (i == 1 || i == 0) ? 1 : i * factorial(i - 1);
	}

	/*
	 * Find fibonacci value at the given position in the series
	 * 
	 * Recursive
	 * Valid values are positive integers
	 * Build the series by setting values of each position to
	 * be the sum of the previous two positions
	 * Start at given position and work backward
	 * Return value at given position once series is built
	 */
	private static int fibonacci(int i, int[] series) {
		
		if (i < 0) throw new IllegalArgumentException("Invalid number!");
		
		if (series[i] == -1) {
			if (i <= 1) {
				series[i] = i;
			}
			else {
				int prev = fibonacci(i - 1, series);
				int prevprev =  fibonacci(i - 2, series);
				series[i] = prev + prevprev;
			}
		}
		
		return series[i];
	}

	/*
	 * Max difference between nodes in a binary tree
	 * 
	 * Recursive
	 * Pass current node, value of previous node and max
	 * Return max of (recursive) check down left and right sides of current node
	 * Start with root as current node, roots value as previous node's value and integer minimum value as max
	 */
	private static int maxDiffNodes(MyBinaryTree.Node curr, int prevVal, int max) {
		
		if (curr == null) {
			return max;
		}
		// Get the new diff
		int diff = prevVal - curr.value;
		if (diff > max) {
			max = diff;
		}
		
		return Math.max(maxDiffNodes(curr.left, curr.value, max), maxDiffNodes(curr.right, curr.value, max));
	}

	/*
	 * Largest number from numbers in an array
	 * 
	 * Sort numbers as strings descending (puts largest digits first)
	 * Concatenate strings to get largest numeric value
	 */
	private static String largestNumber(int[] arr) {
		
		StringBuilder s = new StringBuilder();
		List<String> l = IntStream.of(arr).boxed().map(num -> String.valueOf(num)).sorted((string1, string2) -> string2.compareTo(string1)).collect(Collectors.toList());
		l.forEach(num -> s.append(num));
		
		return s.toString();
	}

	/*
	 * Number of edges/steps from given node to destination in a directed graph
	 */
	private static Integer countSteps(Map<Integer, List<MyPair<Integer, Integer>>> graph, int current, int count, int destination) {
		
		if (current == destination) {
			return count;
		}
		else {
			List<MyPair<Integer, Integer>> neighbors = graph.get(current);
			int[] steps = new int[neighbors.size()];
			int i = 0;
			for (MyPair<Integer, Integer> neighbor : neighbors) {
				steps[i++] = countSteps(graph, neighbor.first, count + 1, destination);
			}
			return IntStream.of(steps).min().orElse(0);
		}	
	}
	
	/*
	 * Determine if a binary tree is BST
	 * 
	 * Recursive
	 * BST iff every left value is less than current value and every right value is greater than current value
	 * If current node is null, default true
	 * If either left or right values violate definition, false
	 * Otherwise check the next level
	 */
	private static boolean treeIsBST(MyBinaryTree.Node node) {
		
		if (node == null) {
			return true;
		}
		if ((node.left != null && node.left.value > node.value) ||
				(node.right != null && node.right.value < node.value)) {
			return false;
		}
		
		return treeIsBST(node.left) && treeIsBST(node.right);
	}
	
	private static int sizeOfTree(MyBinaryTree.Node node) {
		
		if (node == null) {
			return 0;
		}
		
		return sizeOfTree(node.left) + sizeOfTree(node.right) + 1;
	}
	
	private static int leavesOfTree(MyBinaryTree.Node node) {
		
		if (node == null) {
			return 0;
		}
		
		if (node.left == null && node.right == null) {
			return 1;
		}
		
		return leavesOfTree(node.left) + leavesOfTree(node.right);
	}
	
	private static int findConnectedIslands(ArrayList<Integer> A, int N, int M) {
		
		int islands = 0;
		
		// Create and fill the matrix
		int[][] arrBase = new int[N][M];
		boolean[][] arrConnected = new boolean[N][M];
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				int offset = i * N + j;
				arrBase[i][j] = A.get(offset);
				// Assume every 1 is an island
//				if (arrBase[i][j] == 1)
//					islands++;
				arrConnected[i][j] = false;
			}
		}
		
		// Find islands
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				if (arrBase[i][j] == 1) {
					// Check if surrounding 1's are already connected
					if (i > 0 && j > 0) {
						if (j < M - 1 &&
								(arrConnected[i - 1][j - 1] ||
								arrConnected[i - 1][j] ||
								arrConnected[i - 1][j + 1] ||
								arrConnected[i][j - 1])) {
							arrConnected[i][j] = true;
//							islands--;
						}
					}
					else if (i > 0) {
						if (arrConnected[i - 1][j] ||
								!arrConnected[i - 1][j + 1]) {
							arrConnected[i][j] = true;
//							islands--;
						}
					}
					else if (j > 0 && arrConnected[i][j - 1]) {
						arrConnected[i][j] = true;
//						islands--;
					}
					else {
						islands++;
					}
				}
			}
		}
		
		return islands;
	}
	
	private static int booleanParentheses(String s, int i, int j, boolean isTrue, int[][][] dp) {
		
		if (i > j) {
			return 0;
		}
		
		if (i == j) {
			if (isTrue) {
				return 'T' == s.charAt(i) ? 1 : 0;
			}
			else {
				return 'F' == s.charAt(i) ? 1 : 0;
			}
		}
		
		int ans = 0;
		int x = 0;
		if (isTrue) {
			x = 1;
		}
		
		if (dp[x][i][j] != -1) {
			return dp[x][i][j];
		}
		
		for (int k = i + 1; k < j; k += 2) {
			int lt = booleanParentheses(s, i, k - 1, true, dp);
			int lf = booleanParentheses(s, i, k - 1, false, dp);
			int rt = booleanParentheses(s, k + 1, j, true, dp);
			int rf = booleanParentheses(s, k + 1, j, false, dp);
			if (s.charAt(k) == '&') {
				if (isTrue)
					ans += (lt * rt);
				else {
					ans = (ans % 1003) + ((lt  *rf) + (lf * rt) + (lf * rf)) % 1003;
				}
			}
			else if (s.charAt(k) == '^') {
				if (isTrue)
					ans = (ans % 1003) + ((lt * rf) + (lf * rt)) % 1003;
				else {
					ans = (ans % 1003) + ((lf * rf) + (lt * rt)) % 1003;
				}
			}
			else if (s.charAt(k) == '|') {
				if (isTrue) {
					ans = (ans % 1003) + ((lt * rt) + (lt * rf) + (lf * rt)) % 1003;
				}
				else {
					ans = (ans % 1003) + ((lf * rf) % 1003);
				}
			}
		}
		
		int y = 0;
		if (isTrue)
			y = 1;
		
		dp[y][i][j] = ans % 1003;
		
		return ans % 1003;
	}

	private static int editDistanceRecursive(String s1, String s2, int x, int y) {
		
		if (x == 0) {
			// 
			return y;
		}
		if (y == 0) {
			// 
			return x;
		}
		if (s1.charAt(x - 1) == s2.charAt(y - 1)) {
			// Skip this char
			return editDistanceRecursive(s1, s2, x - 1, y - 1);
		}
		
		int insert = editDistanceRecursive(s1, s2, x, y - 1);
		int remove = editDistanceRecursive(s1, s2, x - 1, y);
		int replace = editDistanceRecursive(s1, s2, x - 1, y - 1);
		
		return 1 + Math.min(replace, Math.min(insert, remove));
	}

	private static int editDistance(String s1, String s2) {

		// Create a 2D array to store results of subproblems
		int[][] dist = new int[s1.length() + 1][s2.length() + 1];
		int x;
		int y;
		// Initialize the first row and column of the array
		for (x = 0; x <= s1.length(); x++) {
			dist[x][0] = x;
		}
		for (y = 0; y <= s2.length(); y++) {
			dist[0][y] = y;
		}
		// Calculate the cost of deletions, insertions and/or substitutions for each character in both strings
		int subCost;
		for (x = 0; x < s1.length(); x++) {
			for (y = 0; y < s2.length(); y++) {
				if (s1.charAt(x) == s2.charAt(y)) {
					subCost = 0;
				}
				else {
					subCost = 1;
				}
				int insert = dist[x + 1][y] + 1;			// dist[x][y - 1] + 1;
				int remove = dist[x][y + 1] + 1;			// dist[x - 1][y] + 1;
				int replace = dist[x][y] + subCost;			// dist[x - 1][y - 1] + subCost;
				
				dist[x + 1][y + 1] = Math.min(replace, Math.min(insert, remove));
			}
		}
		
		return dist[x][y];
	}
	
	private static MyLinkedList addTwoLists(MyLinkedList list1, MyLinkedList list2) {
		
		MyLinkedList sumList = new MyLinkedList();
		StringBuilder s = new StringBuilder();
		Node node;
		// Generate number from first list
		while ((node = list1.pop()) != null) {
			s.append(node.data);
		}
		int num1 = Integer.valueOf(s.toString());
		s.setLength(0);
		
		// Generate number from second list
		while ((node = list2.pop()) != null) {
			s.append(node.data);
		}
		int num2 = Integer.valueOf(s.toString());
		
		// Get the numeric sum and put back into a list
		int sum = num1 + num2;
		s.setLength(0);
		s.append(sum);
		s.chars().forEach(c -> sumList.append(Character.getNumericValue(c)));
		
		return sumList;
	}
	
	/*
	 * Find unique elements from each list that have sum of 42
	 */
	private static Map<Integer, List<List<Integer>>> solveGrecianDial() {
		
		// Level 5 on level 4 on level 3 on level 2 on level 1
		// If top level > 0, subtract all below from top level
		// Done if all 12 columns total 42
		// Otherwise rotate columns by 1 and repeat
		
		// 5 levels, 1 (index 0) on bottom, 5 (index 4) on top
		// 12 columns/rays
		// 4 rings, 1 (index 3) outer-most, 4 (index 0) inner-most
		int[][][] columns = new int[5][12][4];

		// Level 5
		List<List<Integer>> level5 = Arrays.asList(
				Arrays.asList(0, 0, 0, 10), 
				Arrays.asList(0, 0, 0, 0), 
				Arrays.asList(0, 0, 0, 7), 
				Arrays.asList(0, 0, 0, 0),
				Arrays.asList(0, 0, 0, 15),
				Arrays.asList(0, 0, 0, 0),
				Arrays.asList(0, 0, 0, 8),
				Arrays.asList(0, 0, 0, 0),
				Arrays.asList(0, 0, 0, 3),
				Arrays.asList(0, 0, 0, 0),
				Arrays.asList(0, 0, 0, 6),
				Arrays.asList(0, 0, 0, 0));
		
		columns[4][0] = new int[] {0, 0, 0, 10};
		columns[4][1] = new int[] {0, 0, 0, 0};
		columns[4][2] = new int[] {0, 0, 0, 7};
		columns[4][3] = new int[] {0, 0, 0, 0};
		columns[4][4] = new int[] {0, 0, 0, 15};
		columns[4][5] = new int[] {0, 0, 0, 0};
		columns[4][6] = new int[] {0, 0, 0, 8};
		columns[4][7] = new int[] {0, 0, 0, 0};
		columns[4][8] = new int[] {0, 0, 0, 3};
		columns[4][9] = new int[] {0, 0, 0, 0};
		columns[4][10] = new int[] {0, 0, 0, 6};
		columns[4][11] = new int[] {0, 0, 0, 0};
		
		// Level 4
		List<List<Integer>> level4 = Arrays.asList(
				Arrays.asList(0, 0, 14, 11), 
				Arrays.asList(0, 0, 0, 6), 
				Arrays.asList(0, 0, 9, 11), 
				Arrays.asList(0, 0, 0, 0),
				Arrays.asList(0, 0, 12, 6),
				Arrays.asList(0, 0, 0, 17),
				Arrays.asList(0, 0, 4, 7),
				Arrays.asList(0, 0, 0, 3),
				Arrays.asList(0, 0, 7, 0),
				Arrays.asList(0, 0, 15, 6),
				Arrays.asList(0, 0, 0, 0),
				Arrays.asList(0, 0, 0, 11));

		columns[3][0] = new int[] {0, 0, 14, 11};
		columns[3][1] = new int[] {0, 0, 0, 6};
		columns[3][2] = new int[] {0, 0, 9, 11};
		columns[3][3] = new int[] {0, 0, 0, 0};
		columns[3][4] = new int[] {0, 0, 12, 6};
		columns[3][5] = new int[] {0, 0, 0, 17};
		columns[3][6] = new int[] {0, 0, 4, 7};
		columns[3][7] = new int[] {0, 0, 0, 3};
		columns[3][8] = new int[] {0, 0, 7, 0};
		columns[3][9] = new int[] {0, 0, 15, 6};
		columns[3][10] = new int[] {0, 0, 0, 0};
		columns[3][11] = new int[] {0, 0, 0, 11};
		
		// Level 3
		List<List<Integer>> level3 = Arrays.asList(
				Arrays.asList(0, 8, 9, 13), 
				Arrays.asList(0, 0, 18, 21), 
				Arrays.asList(0, 22, 11, 17), 
				Arrays.asList(0, 0, 2, 4),
				Arrays.asList(0, 16, 14, 5),
				Arrays.asList(0, 0, 1, 0),
				Arrays.asList(0, 9, 12, 7),
				Arrays.asList(0, 0, 0, 8),
				Arrays.asList(0, 5, 21, 9),
				Arrays.asList(0, 0, 6, 13),
				Arrays.asList(0, 10, 15, 9),
				Arrays.asList(0, 0, 4, 7));

		columns[2][0] = new int[] {0, 8, 9, 13};
		columns[2][1] = new int[] {0, 0, 18, 21};
		columns[2][2] = new int[] {0, 22, 11, 17};
		columns[2][3] = new int[] {0, 0, 2, 4};
		columns[2][4] = new int[] {0, 16, 14, 5};
		columns[2][5] = new int[] {0, 0, 1, 0};
		columns[2][6] = new int[] {0, 7, 12, 7};
		columns[2][7] = new int[] {0, 0, 0, 8};
		columns[2][8] = new int[] {0, 5, 21, 9};
		columns[2][9] = new int[] {0, 0, 6, 13};
		columns[2][10] = new int[] {0, 10, 15, 9};
		columns[2][11] = new int[] {0, 0, 4, 7};

		// Level 2
		List<List<Integer>> level2 = Arrays.asList(
				Arrays.asList(12, 2, 6, 7), 
				Arrays.asList(0, 13, 0, 14), 
				Arrays.asList(6, 9, 14, 11), 
				Arrays.asList(0, 0, 12, 0),
				Arrays.asList(10, 17, 3, 8),
				Arrays.asList(0, 19, 8, 0),
				Arrays.asList(10, 3, 9, 16),
				Arrays.asList(0, 12, 0, 2),
				Arrays.asList(1, 3, 9, 7),
				Arrays.asList(0, 26, 20, 0),
				Arrays.asList(9, 6, 12, 9),
				Arrays.asList(0, 0, 3, 0));

		columns[1][0] = new int[] {12, 2, 6, 7};
		columns[1][1] = new int[] {0, 13, 0, 14};
		columns[1][2] = new int[] {6, 9, 14, 11};
		columns[1][3] = new int[] {0, 0, 12, 0};
		columns[1][4] = new int[] {10, 17, 3, 8};
		columns[1][5] = new int[] {0, 19, 8, 0};
		columns[1][6] = new int[] {10, 3, 9, 16};
		columns[1][7] = new int[] {0, 12, 0, 2};
		columns[1][8] = new int[] {1, 3, 9, 7};
		columns[1][9] = new int[] {0, 26, 20, 0};
		columns[1][10] = new int[] {9, 6, 12, 9};
		columns[1][11] = new int[] {0, 0, 3, 0};

		// Level 1
		List<List<Integer>> level1 = Arrays.asList(
				Arrays.asList(7, 9, 14, 11), 
				Arrays.asList(8, 9, 15, 14), 
				Arrays.asList(8, 4, 4, 11), 
				Arrays.asList(3, 4, 5, 11),
				Arrays.asList(4, 6, 6, 14),
				Arrays.asList(12, 6, 7, 11),
				Arrays.asList(2, 3, 8, 14),
				Arrays.asList(5, 3, 9, 11),
				Arrays.asList(10, 14, 10, 14),
				Arrays.asList(7, 14, 11, 14),
				Arrays.asList(16, 21, 12, 11),
				Arrays.asList(8, 21, 13, 14));

		columns[0][0] = new int[] {7, 9, 14, 11};
		columns[0][1] = new int[] {8, 9, 15, 14};
		columns[0][2] = new int[] {8, 4, 4, 11};
		columns[0][3] = new int[] {3, 4, 5, 11};
		columns[0][4] = new int[] {4, 6, 6, 14};
		columns[0][5] = new int[] {12, 6, 7, 11};
		columns[0][6] = new int[] {2, 3, 8, 14};
		columns[0][7] = new int[] {5, 3, 9, 11};
		columns[0][8] = new int[] {10, 14, 10, 14};
		columns[0][9] = new int[] {7, 14, 11, 14};
		columns[0][10] = new int[] {16, 21, 12, 11};
		columns[0][11] = new int[] {8, 21, 13, 14};
		
		boolean solved = false;
		List<Integer> levelsToRotate = new ArrayList<>();
		int[][][] rotatedColumns = columns.clone();
		int[] sums = new int[12];
		int[] levelCombinations = new int[] {4, 6, 4, 1};
		int levelCycle = 0;
		int levelCombination = levelCombinations[levelCycle];
		int column = 0;
		int cycle = 1;
		while (!solved) {

			sums[0] = sumOfColumn(rotatedColumns, 0);
			sums[1] = sumOfColumn(rotatedColumns, 1);
			sums[2] = sumOfColumn(rotatedColumns, 2);
			sums[3] = sumOfColumn(rotatedColumns, 3);
			sums[4] = sumOfColumn(rotatedColumns, 4);
			sums[5] = sumOfColumn(rotatedColumns, 5);
			sums[6] = sumOfColumn(rotatedColumns, 6);
			sums[7] = sumOfColumn(rotatedColumns, 7);
			sums[8] = sumOfColumn(rotatedColumns, 8);
			sums[9] = sumOfColumn(rotatedColumns, 9);
			sums[10] = sumOfColumn(rotatedColumns, 10);
			sums[11] = sumOfColumn(rotatedColumns, 11);
			
			System.out.print("Sums: ");
			for (int i = 0; i < 12; i++) {
				System.out.print(sums[i] + " ");
			}
			System.out.println();
			
			if (IntStream.of(sums).filter(z -> z == 42).count() == 12) {
				solved = true;
			}
			else {
				// Rotate...
				// First each level one at a time
				// Then each level with one other level
				// Then each level with two other levels
				// Then each level with three other levels
				rotatedColumns = rotate(rotatedColumns.clone(), getLevelsToRotate(cycle), column);
				column++;
			}
			
			// This happens before we've checked the sums from the previous cycle in order
			// to be ready to rotate if the results of the previous cycle don't succeed
			if (column == 12) {
				column = 0;
				rotatedColumns = columns.clone(); // Reset for next level
				if (levelCombination == 1) { // Just did last combo for this level so prepare for next level combos
					// Rotate with next combination of levels
					levelCombination = levelCombinations[levelCycle++];
				}
				else {
					levelCombination--;
				}
				cycle++;
			}
		}
		
		return null;
	}

	private static List<Integer> getLevelsToRotate(int cycle) {
		switch (cycle) {
		case 1:
			return Arrays.asList(4);
		case 2:
			return Arrays.asList(3);
		case 3:
			return Arrays.asList(2);
		case 4:
			return Arrays.asList(1);
//		case 5:
//			return Arrays.asList(0);
		case 6:
			return Arrays.asList(4, 3);
		case 7:
			return Arrays.asList(4, 2);
		case 8:
			return Arrays.asList(4, 1);
//		case 9:
//			return Arrays.asList(4, 0);
		case 10:
			return Arrays.asList(3, 2);
		case 11:
			return Arrays.asList(3, 1);
//		case 12:
//			return Arrays.asList(3, 0);
		case 13:
			return Arrays.asList(2, 1);
//		case 14:
//			return Arrays.asList(2, 0);
//		case 15:
//			return Arrays.asList(1, 0);
		case 16:
			return Arrays.asList(4, 3, 2);
		case 17:
			return Arrays.asList(4, 3, 1);
//		case 18:
//			return Arrays.asList(4, 3, 0);
		case 19:
			return Arrays.asList(4, 2, 1);
//		case 20:
//			return Arrays.asList(4, 2, 0);
//		case 21:
//			return Arrays.asList(4, 1, 0);
		case 22:
			return Arrays.asList(3, 2, 1);
		case 23:
//			return Arrays.asList(3, 2, 0);
//		case 24:
//			return Arrays.asList(3, 1, 0);
		case 25:
			return Arrays.asList(4, 3, 2, 1);
		case 26:
//			return Arrays.asList(4, 3, 2, 0);
//		case 27:
//			return Arrays.asList(4, 3, 1, 0);
//		case 28:
//			return Arrays.asList(4, 2, 1, 0);
		}
		return new ArrayList<>();
	}

	private static int[][][] rotate(int[][][] columns, List<Integer> levelsToRotate, int column) {
		
		int[][] nextColumnForColumn = new int[12][11];
		nextColumnForColumn[0] = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
		nextColumnForColumn[1] = new int[] {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 0};
		nextColumnForColumn[2] = new int[] {3, 4, 5, 6, 7, 8, 9, 10, 11, 0, 1};
		nextColumnForColumn[3] = new int[] {4, 5, 6, 7, 8, 9, 10, 11, 0, 1, 2};
		nextColumnForColumn[4] = new int[] {5, 6, 7, 8, 9, 10, 11, 0, 1, 2, 3};
		nextColumnForColumn[5] = new int[] {6, 7, 8, 9, 10, 11, 0, 1, 2, 3, 4};
		nextColumnForColumn[6] = new int[] {7, 8, 9, 10, 11, 0, 1, 2, 3, 4, 5};
		nextColumnForColumn[7] = new int[] {8, 9, 10, 11, 0, 1, 2, 3, 4, 5, 6};
		nextColumnForColumn[8] = new int[] {9, 10, 11, 0, 1, 2, 3, 4, 5, 6, 7};
		nextColumnForColumn[9] = new int[] {10, 11, 0, 1, 2, 3, 4, 5, 6, 7, 8};
		nextColumnForColumn[10] = new int[] {11, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
		nextColumnForColumn[11] = new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

		int[][] prevColumnForColumn = new int[12][12];
		prevColumnForColumn[0] = new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		prevColumnForColumn[1] = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
		prevColumnForColumn[2] = new int[] {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 0};
		prevColumnForColumn[3] = new int[] {3, 4, 5, 6, 7, 8, 9, 10, 11, 0, 1};
		prevColumnForColumn[4] = new int[] {4, 5, 6, 7, 8, 9, 10, 11, 0, 1, 2};
		prevColumnForColumn[5] = new int[] {5, 6, 7, 8, 9, 10, 11, 0, 1, 2, 3};
		prevColumnForColumn[6] = new int[] {6, 7, 8, 9, 10, 11, 0, 1, 2, 3, 4};
		prevColumnForColumn[7] = new int[] {7, 8, 9, 10, 11, 0, 1, 2, 3, 4, 5};
		prevColumnForColumn[8] = new int[] {8, 9, 10, 11, 0, 1, 2, 3, 4, 5, 6};
		prevColumnForColumn[9] = new int[] {9, 10, 11, 0, 1, 2, 3, 4, 5, 6, 7};
		prevColumnForColumn[10] = new int[] {10, 11, 0, 1, 2, 3, 4, 5, 6, 7, 8};
		prevColumnForColumn[11] = new int[] {11, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

		switch (levelsToRotate.size()) {
		case 1:
			return rotate1(columns.clone(), levelsToRotate.get(0), column, nextColumnForColumn, prevColumnForColumn);
		case 2:
			return rotate2(columns.clone(), levelsToRotate.get(0), levelsToRotate.get(1), column, nextColumnForColumn, prevColumnForColumn);
		case 3:
			return rotate3(columns.clone(), levelsToRotate.get(0), levelsToRotate.get(1), levelsToRotate.get(2), column, nextColumnForColumn, prevColumnForColumn);
		case 4:
			return rotate4(columns.clone(), levelsToRotate.get(0), levelsToRotate.get(1), levelsToRotate.get(2), levelsToRotate.get(3), column, nextColumnForColumn, prevColumnForColumn);
		}
		
		return null;
	}

	private static int[][][] rotate1(int[][][] columns, int level, int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {
		
		int[][][] rotated = new int[5][12][4];
		rotated = columns.clone();
		rotated[level] = columns[level].clone();

		int[] temp = columns[level][11 - column].clone();
		rotated[level][nextColumnForColumn[column][0]] = columns[level][prevColumnForColumn[column][0]].clone();
		rotated[level][nextColumnForColumn[column][1]] = columns[level][prevColumnForColumn[column][1]].clone();
		rotated[level][nextColumnForColumn[column][2]] = columns[level][prevColumnForColumn[column][2]].clone();
		rotated[level][nextColumnForColumn[column][3]] = columns[level][prevColumnForColumn[column][3]].clone();
		rotated[level][nextColumnForColumn[column][4]] = columns[level][prevColumnForColumn[column][4]].clone();
		rotated[level][nextColumnForColumn[column][5]] = columns[level][prevColumnForColumn[column][5]].clone();
		rotated[level][nextColumnForColumn[column][6]] = columns[level][prevColumnForColumn[column][6]].clone();
		rotated[level][nextColumnForColumn[column][7]] = columns[level][prevColumnForColumn[column][7]].clone();
		rotated[level][nextColumnForColumn[column][8]] = columns[level][prevColumnForColumn[column][8]].clone();
		rotated[level][nextColumnForColumn[column][9]] = columns[level][prevColumnForColumn[column][9]].clone();
		rotated[level][nextColumnForColumn[column][10]] = columns[level][prevColumnForColumn[column][10]].clone();
		rotated[level][column] = temp;
		
		return rotated;
	}

	private static int[][][] rotate2(int[][][] columns, Integer level1, Integer level2, int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {
		
		int[][][] rotated = new int[5][12][4];
		rotated = columns.clone();
		rotated[level1] = columns[level1].clone();
		rotated[level2] = columns[level2].clone();
		int[] temp1 = columns[level1][11 - column].clone();
		int[] temp2 = columns[level2][11 - column].clone();
		
		rotated[level1][nextColumnForColumn[column][0]] = columns[level1][prevColumnForColumn[column][0]].clone();
		rotated[level1][nextColumnForColumn[column][1]] = columns[level1][prevColumnForColumn[column][1]].clone();
		rotated[level1][nextColumnForColumn[column][2]] = columns[level1][prevColumnForColumn[column][2]].clone();
		rotated[level1][nextColumnForColumn[column][3]] = columns[level1][prevColumnForColumn[column][3]].clone();
		rotated[level1][nextColumnForColumn[column][4]] = columns[level1][prevColumnForColumn[column][4]].clone();
		rotated[level1][nextColumnForColumn[column][5]] = columns[level1][prevColumnForColumn[column][5]].clone();
		rotated[level1][nextColumnForColumn[column][6]] = columns[level1][prevColumnForColumn[column][6]].clone();
		rotated[level1][nextColumnForColumn[column][7]] = columns[level1][prevColumnForColumn[column][7]].clone();
		rotated[level1][nextColumnForColumn[column][8]] = columns[level1][prevColumnForColumn[column][8]].clone();
		rotated[level1][nextColumnForColumn[column][9]] = columns[level1][prevColumnForColumn[column][9]].clone();
		rotated[level1][nextColumnForColumn[column][10]] = columns[level1][prevColumnForColumn[column][10]].clone();
		rotated[level1][column] = temp1;
		
		rotated[level2][nextColumnForColumn[column][0]] = columns[level2][prevColumnForColumn[column][0]].clone();
		rotated[level2][nextColumnForColumn[column][1]] = columns[level2][prevColumnForColumn[column][1]].clone();
		rotated[level2][nextColumnForColumn[column][2]] = columns[level2][prevColumnForColumn[column][2]].clone();
		rotated[level2][nextColumnForColumn[column][3]] = columns[level2][prevColumnForColumn[column][3]].clone();
		rotated[level2][nextColumnForColumn[column][4]] = columns[level2][prevColumnForColumn[column][4]].clone();
		rotated[level2][nextColumnForColumn[column][5]] = columns[level2][prevColumnForColumn[column][5]].clone();
		rotated[level2][nextColumnForColumn[column][6]] = columns[level2][prevColumnForColumn[column][6]].clone();
		rotated[level2][nextColumnForColumn[column][7]] = columns[level2][prevColumnForColumn[column][7]].clone();
		rotated[level2][nextColumnForColumn[column][8]] = columns[level2][prevColumnForColumn[column][8]].clone();
		rotated[level2][nextColumnForColumn[column][9]] = columns[level2][prevColumnForColumn[column][9]].clone();
		rotated[level2][nextColumnForColumn[column][10]] = columns[level2][prevColumnForColumn[column][10]].clone();
		rotated[level2][column] = temp2;
		
		return rotated;
	}

	private static int[][][] rotate3(int[][][] columns, Integer level1, Integer level2, Integer level3,
			int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {

		int[][][] rotated = new int[5][12][4];
		int[] temp = columns[level1][11 - column].clone();
		rotated[level1][nextColumnForColumn[column][0]] = columns[level1][prevColumnForColumn[column][0]].clone();
		rotated[level1][nextColumnForColumn[column][1]] = columns[level1][prevColumnForColumn[column][1]].clone();
		rotated[level1][nextColumnForColumn[column][2]] = columns[level1][prevColumnForColumn[column][2]].clone();
		rotated[level1][nextColumnForColumn[column][3]] = columns[level1][prevColumnForColumn[column][3]].clone();
		rotated[level1][nextColumnForColumn[column][4]] = columns[level1][prevColumnForColumn[column][4]].clone();
		rotated[level1][nextColumnForColumn[column][5]] = columns[level1][prevColumnForColumn[column][5]].clone();
		rotated[level1][nextColumnForColumn[column][6]] = columns[level1][prevColumnForColumn[column][6]].clone();
		rotated[level1][nextColumnForColumn[column][7]] = columns[level1][prevColumnForColumn[column][7]].clone();
		rotated[level1][nextColumnForColumn[column][8]] = columns[level1][prevColumnForColumn[column][8]].clone();
		rotated[level1][nextColumnForColumn[column][9]] = columns[level1][prevColumnForColumn[column][9]].clone();
		rotated[level1][nextColumnForColumn[column][10]] = columns[level1][prevColumnForColumn[column][10]].clone();
		rotated[level1][column] = temp;
		
		return rotated;
	}

	private static int[][][] rotate4(int[][][] columns, Integer level1, Integer level2, Integer level3,
			Integer level4, int column, int[][] nextColumnForColumn, int[][] prevColumnForColumn) {

		int[][][] rotated = new int[5][12][4];
		int[] temp = columns[level1][11 - column].clone();
		rotated[level1][nextColumnForColumn[column][0]] = columns[level1][prevColumnForColumn[column][0]].clone();
		rotated[level1][nextColumnForColumn[column][1]] = columns[level1][prevColumnForColumn[column][1]].clone();
		rotated[level1][nextColumnForColumn[column][2]] = columns[level1][prevColumnForColumn[column][2]].clone();
		rotated[level1][nextColumnForColumn[column][3]] = columns[level1][prevColumnForColumn[column][3]].clone();
		rotated[level1][nextColumnForColumn[column][4]] = columns[level1][prevColumnForColumn[column][4]].clone();
		rotated[level1][nextColumnForColumn[column][5]] = columns[level1][prevColumnForColumn[column][5]].clone();
		rotated[level1][nextColumnForColumn[column][6]] = columns[level1][prevColumnForColumn[column][6]].clone();
		rotated[level1][nextColumnForColumn[column][7]] = columns[level1][prevColumnForColumn[column][7]].clone();
		rotated[level1][nextColumnForColumn[column][8]] = columns[level1][prevColumnForColumn[column][8]].clone();
		rotated[level1][nextColumnForColumn[column][9]] = columns[level1][prevColumnForColumn[column][9]].clone();
		rotated[level1][nextColumnForColumn[column][10]] = columns[level1][prevColumnForColumn[column][10]].clone();
		rotated[level1][column] = temp;
		
		return rotated;
	}

	private static int sumOfColumn(int[][][] columns, int i) {
		
//		int ring1Level5 = columns[4][i][0];
//		int ring2Level5 = columns[4][i][1];
//		int ring3Level5 = columns[4][i][2];
		int ring4Level5 = columns[4][i][3];
		
//		int ring1Level4 = columns[3][i][0];
//		int ring2Level4 = columns[3][i][1];
		int ring3Level4 = columns[3][i][2];
		int ring4Level4 = columns[3][i][3];
		
//		int ring1Level3 = columns[2][i][0];
		int ring2Level3 = columns[2][i][1];
		int ring3Level3 = columns[2][i][2];
		int ring4Level3 = columns[2][i][3];
		
		int ring1Level2 = columns[1][i][0];
		int ring2Level2 = columns[1][i][1];
		int ring3Level2 = columns[1][i][2];
		int ring4Level2 = columns[1][i][3];
		
		int ring1Level1 = columns[0][i][0];
		int ring2Level1 = columns[0][i][1];
		int ring3Level1 = columns[0][i][2];
		int ring4Level1 = columns[0][i][3];
		
		int ring1Sum;
		int ring2Sum;
		int ring3Sum;
		int ring4Sum;
		
		if (ring1Level2 > 0) {
			ring1Sum = ring1Level2 - ring1Level1;
		}
		else {
			ring1Sum = ring1Level1;
		}
		
		if (ring2Level3 > 0) {
			ring2Sum = ring2Level3 - ring2Level2 - ring2Level1;
		}
		else {
			if (ring2Level2 > 0) {
				ring2Sum = ring2Level2 - ring2Level1;
			}
			else {
				ring2Sum = ring2Level1;
			}
		}
		
		if (ring3Level4 > 0) {
			ring3Sum = ring3Level4 - ring3Level3 - ring3Level2 - ring3Level1;
		}
		else {
			if (ring3Level3 > 0) {
				ring3Sum = ring3Level3 - ring3Level2 - ring3Level1;
			}
			else {
				if (ring3Level2 > 0) {
					ring3Sum = ring3Level2 - ring3Level1;
				}
				else {
					ring3Sum = ring3Level1;
				}
			}
		}
		
		if (ring4Level5 > 0) {
			ring4Sum = ring4Level5 - ring4Level4 - ring4Level3 - ring4Level2 - ring4Level1;
		}
		else {
			if (ring4Level4 > 0) {
				ring4Sum = ring4Level4 - ring4Level3 - ring4Level2 - ring4Level1;
			}
			else {
				if (ring4Level3 > 0) {
					ring4Sum = ring4Level3 - ring4Level2 - ring4Level1;
				}
				else {
					if (ring4Level2 > 0) {
						ring4Sum = ring4Level2 - ring4Level1;
					}
					else {
						ring4Sum = ring4Level1;
					}
				}
			}
		}
		
		return ring1Sum + ring2Sum + ring3Sum + ring4Sum;
	}

	
//	List<List<Integer>> rings = new ArrayList<>();
//	List<Integer> ring1 = Arrays.asList(3, 4, 6, 7, 8, 10, 11, 13, 14, 15, 17, 21);
//	List<Integer> ring2 = Arrays.asList(1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 18, 20, 21, 26);
//	List<Integer> ring3 = Arrays.asList(2, 3, 4, 5, 6, 8, 9, 10, 12, 13, 14, 17, 19, 21, 22, 26);
//	List<Integer> ring4 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 16);
//	
//	List<Integer> ring3ValidWith1InRing4 = Arrays.asList(3, 5, 8, 9, 10, 16, 22);
//	List<Integer> ring3ValidWith2InRing4 = Arrays.asList(3, 5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith3InRing4 = Arrays.asList(4, 5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith4InRing4 = Arrays.asList(5, 6, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith5InRing4 = Arrays.asList(3, 5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith6InRing4 = Arrays.asList(5, 8, 9, 10, 16, 22);
//	List<Integer> ring3ValidWith7InRing4 = Arrays.asList(5, 8, 9, 10, 12, 13, 14, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith8InRing4 = Arrays.asList(4, 5, 9, 10, 12, 13, 16, 19, 21, 22, 26);
//	List<Integer> ring3ValidWith9InRing4 = Arrays.asList(5, 6, 8, 9, 10, 16, 22);
//	List<Integer> ring3ValidWith10InRing4 = Arrays.asList(3, 5, 8, 9, 10, 12, 13, 14, 16, 17, 19, 22, 26);
//	List<Integer> ring3ValidWith12InRing4 = Arrays.asList(2, 5, 6, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	List<Integer> ring3ValidWith16InRing4 = Arrays.asList(5, 8, 9, 10, 12, 13, 16, 19, 22, 26);
//	
//	List<Integer> ring2ValidWith2InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith3InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith4InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith5InRing3 = Arrays.asList(4, 7, 9, 12, 14, 15, 21);
//	List<Integer> ring2ValidWith6InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith8InRing3 = Arrays.asList(4, 7, 9, 12, 14, 15);
//	List<Integer> ring2ValidWith9InRing3 = Arrays.asList(1, 3, 4, 6, 12, 14, 18, 26);
//	List<Integer> ring2ValidWith10InRing3 = Arrays.asList(4, 7, 9, 12, 14, 15);
//	List<Integer> ring2ValidWith12InRing3 = Arrays.asList(1, 4, 5, 6, 7, 8, 9, 10, 11, 12 ,13, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith13InRing3 = Arrays.asList(1, 4, 5, 6, 7, 8, 9, 10, 11, 12 ,13, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith14InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith17InRing3 = Arrays.asList(1, 3, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith19InRing3 = Arrays.asList(1, 4, 6, 7, 8, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith21InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 26);
//	List<Integer> ring2ValidWith22InRing3 = Arrays.asList(4, 7, 9, 11, 12, 14, 15);
//	List<Integer> ring2ValidWith26InRing3 = Arrays.asList(1, 4, 6, 7, 9, 12, 14, 15, 18, 20, 26);
//
//	List<Integer> ring1ValidWith3InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 14, 15, 17);
//	List<Integer> ring1ValidWith4InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith7InRing2 = Arrays.asList(4, 5, 7, 8, 9, 11, 13, 14, 17, 21);
//	List<Integer> ring1ValidWith8InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith9InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 13, 15, 17);
//	List<Integer> ring1ValidWith10InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith11InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith12InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith13InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith14InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith15InRing2 = Arrays.asList(3, 6, 7, 8, 9, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith18InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17, 21, 26);
//	List<Integer> ring1ValidWith20InRing2 = Arrays.asList(3, 6, 7, 8, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith21InRing2 = Arrays.asList(3, 6, 7, 8, 9, 10, 11, 15, 17);
//	List<Integer> ring1ValidWith26InRing2 = Arrays.asList(3, 4, 6, 7, 8, 9, 10, 11, 15, 17);
//
//	rings.add(ring1);
//	rings.add(ring2);
//	rings.add(ring3);
//	rings.add(ring4);
//	
//	List<List<Integer>> rays = new ArrayList<>();
//	// Find all combinations of a single element from each ring with sum of 42.
//	
//	for (Integer i : rings.get(0)) {
//		for (Integer j : rings.get(1)) {
//			for (Integer k : rings.get(2)) {
//				for (Integer l : rings.get(3)) {
//					if (i + j + k + l == 42) {
//						List<Integer> list = Arrays.asList(l, k, j, i);
//						if (!rays.contains(list)) {
//						rays.add(list);
//						}
//					}
//				}
//			}
//		}
//	}
//	rays = rays.stream().filter(l -> {
//		if (
//				// Ring 3 (index 1) not possible with ring 4 (index = 0)
//				(l.get(0) == 1 && !ring3ValidWith1InRing4.contains(l.get(1))) ||
//				(l.get(0) == 2 && !ring3ValidWith2InRing4.contains(l.get(1))) ||
//				(l.get(0) == 3 && !ring3ValidWith3InRing4.contains(l.get(1))) ||
//				(l.get(0) == 4 && !ring3ValidWith4InRing4.contains(l.get(1))) ||
//				(l.get(0) == 5 && !ring3ValidWith5InRing4.contains(l.get(1))) ||
//				(l.get(0) == 6 && !ring3ValidWith6InRing4.contains(l.get(1))) ||
//				(l.get(0) == 7 && !ring3ValidWith7InRing4.contains(l.get(1))) ||
//				(l.get(0) == 8 && !ring3ValidWith8InRing4.contains(l.get(1))) ||
//				(l.get(0) == 9 && !ring3ValidWith9InRing4.contains(l.get(1))) ||
//				(l.get(0) == 10 && !ring3ValidWith10InRing4.contains(l.get(1))) ||
//				(l.get(0) == 12 && !ring3ValidWith12InRing4.contains(l.get(1))) ||
//				(l.get(0) == 16 && !ring3ValidWith16InRing4.contains(l.get(1))) ||
//				// Ring 2 (index 2) not possible with ring 3 (index 1)
//				(l.get(1) == 2 && !ring2ValidWith2InRing3.contains(l.get(2))) ||
//				(l.get(1) == 3 && !ring2ValidWith3InRing3.contains(l.get(2))) ||
//				(l.get(1) == 4 && !ring2ValidWith4InRing3.contains(l.get(2))) ||
//				(l.get(1) == 5 && !ring2ValidWith5InRing3.contains(l.get(2))) ||
//				(l.get(1) == 6 && !ring2ValidWith6InRing3.contains(l.get(2))) ||
//				(l.get(1) == 8 && !ring2ValidWith8InRing3.contains(l.get(2))) ||
//				(l.get(1) == 9 && !ring2ValidWith9InRing3.contains(l.get(2))) ||
//				(l.get(1) == 10 && !ring2ValidWith10InRing3.contains(l.get(2))) ||
//				(l.get(1) == 12 && !ring2ValidWith12InRing3.contains(l.get(2))) ||
//				(l.get(1) == 13 && !ring2ValidWith13InRing3.contains(l.get(2))) ||
//				(l.get(1) == 14 && !ring2ValidWith14InRing3.contains(l.get(2))) ||
//				(l.get(1) == 17 && !ring2ValidWith17InRing3.contains(l.get(2))) ||
//				(l.get(1) == 19 && !ring2ValidWith19InRing3.contains(l.get(2))) ||
//				(l.get(1) == 21 && !ring2ValidWith21InRing3.contains(l.get(2))) ||
//				(l.get(1) == 22 && !ring2ValidWith22InRing3.contains(l.get(2))) ||
//				(l.get(1) == 26 && !ring2ValidWith26InRing3.contains(l.get(2))) ||
//				// Ring 1 (index 3) not possible with ring 2 (index 2)
//				(l.get(2) == 3 && !ring1ValidWith3InRing2.contains(l.get(3))) ||
//				(l.get(2) == 4 && !ring1ValidWith4InRing2.contains(l.get(3))) ||
//				(l.get(2) == 7 && !ring1ValidWith7InRing2.contains(l.get(3)))||
//				(l.get(2) == 8 && !ring1ValidWith8InRing2.contains(l.get(3))) ||
//				(l.get(2) == 9 && !ring1ValidWith9InRing2.contains(l.get(3))) || 
//				(l.get(2) == 10 && !ring1ValidWith10InRing2.contains(l.get(3))) ||
//				(l.get(2) == 11 && !ring1ValidWith11InRing2.contains(l.get(3))) ||
//				(l.get(2) == 12 && !ring1ValidWith12InRing2.contains(l.get(3))) ||
//				(l.get(2) == 13 && !ring1ValidWith13InRing2.contains(l.get(3))) ||
//				(l.get(2) == 14 && !ring1ValidWith14InRing2.contains(l.get(3))) ||
//				(l.get(2) == 15 && !ring1ValidWith15InRing2.contains(l.get(3))) ||
//				(l.get(2) == 18 && !ring1ValidWith18InRing2.contains(l.get(3))) ||
//				(l.get(2) == 20 && !ring1ValidWith20InRing2.contains(l.get(3))) ||
//				(l.get(2) == 21 && !ring1ValidWith21InRing2.contains(l.get(3))) ||
//				(l.get(2) == 26 && !ring1ValidWith26InRing2.contains(l.get(3)))
//
//			)
//			return false;
//		
//		return true;
//	}).collect(Collectors.toList());
//	
//	Map<Integer, List<List<Integer>>> rayMap = new TreeMap<>();
//	for (List<Integer> ringCombo : rays) {
//		List<List<Integer>> raysForRing4Value = rayMap.get(ringCombo.get(0));
//		if (raysForRing4Value == null) {
//			raysForRing4Value = new ArrayList<>();
//		}
//		raysForRing4Value.add(ringCombo);
//		rayMap.put(ringCombo.get(0), raysForRing4Value);
//	}
//	
//	return rayMap;

/*
	java functional interface when to use
			Use a Java functional interface whenever you want to pass behavior as data (using a lambda expression or method reference) instead of writing boilerplate classes or anonymous inner classes.

	A functional interface is any interface with exactly one abstract method (and optional default or static methods), serving as the target type for lambdas.

	Common Scenarios to Use Them
	Working with Java Streams and Collections. Methods like .filter(), .map(), and .forEach() expect built-in functional interfaces (Predicate, Function, Consumer) so you can define data transformations inline.
	Replacing Anonymous Inner Classes. When implementing single-method interfaces like Runnable, Callable, or Comparator, a functional interface lets you pass () -> doWork() instead of a multi-line anonymous class.
	Implementing the Strategy Pattern. If a method handles setup/teardown logic (like database transactions, retries, or logging) and needs the caller to supply the core action, accept a functional interface as a parameter rather than creating multiple subclasses.
	Lazy Evaluation and Deferred Execution. Use a Supplier<T> when an expensive value should only be computed if a certain condition is met (e.g., Optional.orElseGet(() -> expensiveCall())).
	Asynchronous Callbacks and Event Listeners. Pass Consumer or Runnable callbacks to define what happens when an async task or UI event finishes.
			Built-in vs. Custom @FunctionalInterface
	Use java.util.function by default. Java provides standard interfaces for most shapes—such as Predicate<T>, Function<T, R>, Consumer<T>, and Supplier<T>—as detailed in this GeeksforGeeks guide to Java functional interfaces. Several developers on Stack Overflow note that reusing these standard interfaces makes methods immediately familiar to callers.
	Create a custom @FunctionalInterface for domain clarity or checked exceptions. As one developer points out on Software Engineering Stack Exchange, a custom interface (like OrderValidator instead of Predicate<Order>) enforces clearer domain intent. Custom interfaces are also necessary when your lambda needs to throw a checked exception (which standard java.util.function interfaces do not declare) or take three or more arguments.

		// LinkedHashMap keeps insertion order so "all" runs predictably
		private static final Map<String, Consumer<Scanner>> ALGORITHMS = new LinkedHashMap<>();

		static {
			ALGORITHMS.put("min-elements", scanner -> {
				int[] arr = readIntArray(scanner, "Enter numbers (space-separated): ");
				int limit = readInt(scanner, "Enter limit: ");
				findMinElements(arr, limit);
			});

			ALGORITHMS.put("non-repeating", scanner -> {
				int[] arr = readIntArray(scanner, "Enter numbers (space-separated): ");
				findNonRepeatingElements(arr);
			});

			ALGORITHMS.put("merge-sorted", scanner -> {
				int[] arr1 = readIntArray(scanner, "Enter first sorted array (space-separated): ");
				int[] arr2 = readIntArray(scanner, "Enter second sorted array (space-separated): ");
				mergeSortedArrays(arr1, arr2);
			});

			ALGORITHMS.put("all", AlgorithmsMain::runAll);
		}

		public static void main(String[] args) {
			// try-with-resources automatically closes System.in when done
			try (Scanner scanner = new Scanner(System.in)) {
				System.out.println("Available algorithms: " + ALGORITHMS.keySet());
				System.out.print("Choose an algorithm: ");
				String choice = scanner.nextLine().trim();

				Consumer<Scanner> action = ALGORITHMS.get(choice);
				if (action != null) {
					action.accept(scanner); // Triggers the lambda and passes the Scanner
				} else {
					System.out.println("Unknown algorithm: " + choice);
				}
			}
		}

		// --- Scanner Helper Methods ---

		private static int[] readIntArray(Scanner scanner, String prompt) {
			System.out.print(prompt);
			String line = scanner.nextLine().trim();
			if (line.isEmpty()) {
				return new int[0];
			}
			return Arrays.stream(line.split("\\s+"))
					.mapToInt(Integer::parseInt)
					.toArray();
		}

		private static int readInt(Scanner scanner, String prompt) {
			System.out.print(prompt);
			// Read full line and parse instead of nextInt() to avoid newline bugs
			return Integer.parseInt(scanner.nextLine().trim());
		}

		// --- Your Existing Algorithm Methods ---

		private static void runAll(Scanner scanner) {
			ALGORITHMS.forEach((name, algorithm) -> {
				if (!name.equals("all")) {
					System.out.println("\n--- Running: " + name + " ---");
					algorithm.accept(scanner);
				}
			});
		}

		private static void findMinElements(int[] arr, int limit) {
			System.out.println("Running findMinElements on " + Arrays.toString(arr) + " with limit " + limit);
		}

		private static void findNonRepeatingElements(int[] arr) {
			System.out.println("Running findNonRepeatingElements on " + Arrays.toString(arr));
		}

		private static void mergeSortedArrays(int[] arr1, int[] arr2) {
			System.out.println("Running mergeSortedArrays on " + Arrays.toString(arr1) + " and " + Arrays.toString(arr2));
		}


	Two Important Scanner Tips Used Above

	• Always use scanner.nextLine() and parse it manually: Mixing scanner.nextInt() with scanner.nextLine() is a classic Java pitfall—nextInt() leaves the trailing Enter (\n) in the input buffer, causing the very next nextLine() to immediately return an empty string. Reading full lines with nextLine() and calling Integer.parseInt(...) avoids that bug completely.
	• Share one Scanner(System.in) instance: Never create and close separate Scanner(System.in) objects inside individual methods—closing a Scanner also closes the underlying System.in stream, which breaks any subsequent reads in the program.

*/
}
