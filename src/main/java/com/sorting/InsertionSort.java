package com.sorting;

/**
 * Insertion Sort Algorithm
 * Time Complexity:  O(n²) worst/average | O(n) best
 * Space Complexity: O(1)
 */
public class InsertionSort {

    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j   = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] data = {12, 11, 13, 5, 6};
        System.out.print("Before: ");
        printArray(data);
        sort(data);
        System.out.print("After:  ");
        printArray(data);
    }

    static void printArray(int[] arr) {
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }
}
