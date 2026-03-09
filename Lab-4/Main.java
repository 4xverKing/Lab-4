import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Print heading for the original unsorted array
        System.out.println("Unsorted Array ------------------------------------------------");

        // Get the list of integers directly from code instead of from a file
        ArrayList<Integer> integerList = Lab4.getList();

        // Output the unsorted list
        Lab4.outputList(integerList);

        // Make a copy of the original unsorted list for bubble sort
        // This prevents bubble sort from changing the original data before insertion sort uses it
        ArrayList<Integer> bubbleList = new ArrayList<>(integerList);

        // Print heading for bubble sort results
        System.out.println("\n\nBubble sort results ------------------------------------------");

        // Start timing bubble sort
        long bubbleStartTime = System.nanoTime();

        // Run bubble sort
        ArrayList<Integer> bubbleSortedList = Lab4.bubbleSort(bubbleList);

        // End timing bubble sort
        long bubbleEndTime = System.nanoTime();

        // Output the sorted list
        Lab4.outputList(bubbleSortedList);

        // Output the runtime for bubble sort
        System.out.println("\nBubble sort took: " + (bubbleEndTime - bubbleStartTime) + " nanoseconds");

        // Make a fresh copy of the original unsorted list for insertion sort
        ArrayList<Integer> insertionList = new ArrayList<>(integerList);

        // Print heading for insertion sort results
        System.out.println("\n\nInsertion sort results ---------------------------------------");

        // Start timing insertion sort
        long insertionStartTime = System.nanoTime();

        // Run insertion sort
        ArrayList<Integer> insertionSortedList = Lab4.insertionSort(insertionList);

        // End timing insertion sort
        long insertionEndTime = System.nanoTime();

        // Output the sorted list
        Lab4.outputList(insertionSortedList);

        // Output the runtime for insertion sort
        System.out.println("\nInsertion sort took: " + (insertionEndTime - insertionStartTime) + " nanoseconds");
    }
}

class Lab4 {

    public static ArrayList<Integer> insertionSort(ArrayList<Integer> integerList) {

        // Start from index 1 because index 0 by itself is already "sorted"
        for (int i = 1; i < integerList.size(); i++) {

            // Store the current value we want to insert into the correct spot
            int key = integerList.get(i);

            // Start comparing with the item directly before it
            int j = i - 1;

            // Shift all larger numbers one position to the right
            while (j >= 0 && integerList.get(j) > key) {
                integerList.set(j + 1, integerList.get(j));
                j--;
            }

            // Insert the key into its correct sorted position
            integerList.set(j + 1, key);
        }

        // Return the sorted list
        return integerList;
    }

    public static ArrayList<Integer> bubbleSort(ArrayList<Integer> integerList) {

        // Outer loop controls the number of passes through the list
        for (int i = 0; i < integerList.size() - 1; i++) {

            // Inner loop compares adjacent values
            for (int j = 0; j < integerList.size() - 1 - i; j++) {

                // If the current value is greater than the next value, swap them
                if (integerList.get(j) > integerList.get(j + 1)) {
                    int temp = integerList.get(j);
                    integerList.set(j, integerList.get(j + 1));
                    integerList.set(j + 1, temp);
                }
            }
        }

        // Return the sorted list
        return integerList;
    }

    public static ArrayList<Integer> getList() {

        // Create and return the list directly from the numbers that were in integers.txt
        return new ArrayList<>(Arrays.asList(
            5, 92, 31, 89, 20, 97, 14, 85, 26, 87,
            93, 88, 88, 74, 29, 99, 79, 93, 97, 46,
            43, 87, 53, 60, 15, 25, 8, 43, 52, 86,
            23, 40, 79, 40, 66, 24, 11, 4, 58, 2,
            51, 97, 34, 8, 10, 18, 58, 22, 24, 17,
            2, 78, 93, 89, 4, 86, 58, 24, 30, 57,
            47, 66, 15, 88, 69, 9, 68, 94, 56, 38,
            86, 42, 33, 42, 11, 81, 59, 94, 98, 97,
            16, 25, 49, 79, 6, 79, 14, 46, 16, 63,
            46, 29, 27, 87, 86, 83, 51, 88, 59, 87,
            43, 69, 94, 54, 88, 69, 50, 65, 63, 65,
            83, 36, 13, 8, 19, 9, 65, 69, 18, 75
        ));
    }

    public static void outputList(ArrayList<Integer> integerList) {

        // Loop through the list and print each number
        for (int i = 0; i < integerList.size(); i++) {
            System.out.print(integerList.get(i) + " ");
        }
    }
}