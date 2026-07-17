package com.sorting;

import java.util.Arrays;
import java.util.Random;

/**
 * Benchmark runner — compares all sorting algorithms
 */
public class SortingBenchmark {

    private static final int SIZE = 10_000;

    public static void main(String[] args) {
        int[] base = generateRandom(SIZE);

        System.out.println("=== Sorting Algorithms Benchmark (" + SIZE + " elements) ===\n");

        runBenchmark("Bubble Sort",    base.clone(), (arr) -> BubbleSort.sort(arr));
        runBenchmark("Insertion Sort", base.clone(), (arr) -> InsertionSort.sort(arr));
        runBenchmark("Merge Sort",     base.clone(), (arr) -> MergeSort.sort(arr, 0, arr.length - 1));
        runBenchmark("Quick Sort",     base.clone(), (arr) -> QuickSort.sort(arr, 0, arr.length - 1));
        runBenchmark("Arrays.sort",    base.clone(), (arr) -> Arrays.sort(arr));

        System.out.println("\n=== Done ===");
    }

    private static void runBenchmark(String name, int[] arr, Sorter sorter) {
        long start = System.nanoTime();
        sorter.sort(arr);
        long elapsed = System.nanoTime() - start;
        System.out.printf("%-20s → %8.3f ms%n", name, elapsed / 1_000_000.0);
    }

    private static int[] generateRandom(int size) {
        Random rng = new Random(42);
        int[]  arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = rng.nextInt(100_000);
        return arr;
    }

    @FunctionalInterface
    interface Sorter {
        void sort(int[] arr);
    }
}
