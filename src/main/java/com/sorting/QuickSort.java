package com.sorting;

/**
 * Quick Sort Algorithm
 * Time Complexity:  O(n log n) average | O(n²) worst
 * Space Complexity: O(log n) call stack
 */
public class QuickSort {

    public static void sort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            sort(arr, low, pi - 1);
            sort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i]   = arr[j];
                arr[j]   = temp;
            }
        }
        int temp   = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high]  = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        int[] data = {10, 7, 8, 9, 1, 5};
        System.out.print("Before: ");
        printArray(data);
        sort(data, 0, data.length - 1);
        System.out.print("After:  ");
        printArray(data);
    }

    static void printArray(int[] arr) {
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }
}
