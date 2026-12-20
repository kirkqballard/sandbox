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
		GrecianDial.solvePuzzle();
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
