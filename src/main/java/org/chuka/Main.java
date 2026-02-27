package org.chuka;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int size = 50000; // change to test different sizes

        int[] arr = DataGenerator.randomArray(size);

        long startTime = System.currentTimeMillis();

        BinaryInsertionSort.sort(arr);

        long endTime = System.currentTimeMillis();

        System.out.println("Size: " + size);
        System.out.println("Time (ms): " + (endTime - startTime));
        System.out.println("Comparisons: " + BinaryInsertionSort.comparisons);
        System.out.println("Shifts: " + BinaryInsertionSort.shifts);
    }
}