package org.chuka;

import static java.util.Arrays.binarySearch;

public class BinaryInsertionSort {
    public static long comparisons = 0;
    public static long shifts = 0;

    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int left = 0;
            int right = i - 1;

            // Binary search
            while (left <= right) {
                comparisons++;
                int mid = left + (right - left) / 2;
                if (arr[mid] > key) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            // Shift elements to the right
            for (int j = i - 1; j >= left; j--) {
                arr[j + 1] = arr[j];
                shifts++;
            }

            arr[left] = key;
        }
    }
}
