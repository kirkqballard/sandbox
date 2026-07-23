package org.kqballard;

public class MySearch {

	public static int binarySearch(int[] arr, int key, int left, int right) {
		
		if (right < left) {
			return -1;
		}

		// Find mid
		int mid = (right - left) / 2;
		if (key == arr[left + mid]) {
			return left + mid;
		}
		if (key < arr[left + mid]) {
			return binarySearch(arr, key, left, left + mid);
		}
		else {
			return binarySearch(arr, key, left + mid + 1, right);
		}
	}

	public static int binarySearch(int[] arr, int key) {
		
		int left = 0;
		int right = arr.length - 1;
		int mid;
		
		while (left <= right) {
			mid = (right + left) / 2;
			if (key < arr[mid]) {
				right = mid - 1;
			}
			else if (key > arr[mid]) {
				left = mid + 1;
			}
			else {
				return mid;
			}
		}
		
		return -1;
	}
}
