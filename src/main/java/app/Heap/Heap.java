package app.Heap;

import app.Counter;
import app.Data;
import app.Entity;
import app.SortStrategy;

import java.util.ArrayList;

public class Heap implements SortStrategy {

    static Counter counter = new Counter();

    @Override
    public void sort(ArrayList<Entity> list) {
        runSort(list, true);
    }

    // ________________________________________________________

    public static void main(String[] args) {

        System.out.println("RANDOM:");
        runSort(Data.getRandomList(), true);

        /*System.out.println("\n\nALREADY SORTED:");
        runSort(Data.getSortedList(), false);

        System.out.println("\n\nREVERSE SORTED:");
        runSort(Data.getReverseSortedList(), false);

        showUnstable();*/
    }

    // ________________________________________________________

    public static void runSort(ArrayList<Entity> list, boolean visualize) {

        counter.reset();

        System.out.println("Original list:");
        list.forEach(System.out::println);

        heapSort(list, visualize);

        System.out.println("\nSorted list:");
        list.forEach(System.out::println);

        System.out.println("\nTotal comparisons: " + counter.getComparisons());
        System.out.println("Total swaps: " + counter.getSwaps());
    }

    // ________________________________________________________

    public static void heapSort(ArrayList<Entity> list, boolean visualize) {

        int n = list.size();

        if (visualize) {
            System.out.println("\n--- PHASE 1: Build max-heap ---");
        }

        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(list, i, n, visualize);
        }

        if (visualize) {
            System.out.println("\nMax-heap is built (the root is the largest):");
            printTree(list, n);
        }

        if (visualize) {
            System.out.println("\n--- PHASE 2: Swap root with last and restore heap ---");
        }

        for (int end = n - 1; end > 0; end--) {

            if (visualize) {
                System.out.println("\nRoot " + describe(list.get(0)) + " is swapped with the last element in the heap "
                    + describe(list.get(end)) + " and is now in its final position (index " + end + ")");
            }

            counter.swap(list, 0, end);

            siftDown(list, 0, end, visualize);

            if (visualize) {
                printTree(list, end);
            }
        }
    }

    // ________________________________________________________

    private static void siftDown(ArrayList<Entity> list, int i, int size, boolean visualize) {

        while (true) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;

            if (left < size) {
                if (counter.compare(list.get(left), list.get(largest)) > 0) {
                    largest = left;
                }
            }

            if (right < size) {
                if (counter.compare(list.get(right), list.get(largest)) > 0) {
                    largest = right;
                }
            }

            if (largest == i) {
                return;
            }

            if (visualize) {
                System.out.println("  " + describe(list.get(i)) + " is smaller than its largest child "
                    + describe(list.get(largest)) + " and moves one level down");
            }

            counter.swap(list, i, largest);
            i = largest;
        }
    }

    // ________________________________________________________

    private static void printTree(ArrayList<Entity> list, int heapSize) {

        System.out.println("Tree (heap):");

        int levelStart = 0;
        int levelSize = 1;
        int level = 0;

        while (levelStart < heapSize) {

            StringBuilder line = new StringBuilder("  Level " + level + ": ");

            for (int i = levelStart; i < levelStart + levelSize && i < heapSize; i++) {
                line.append(describe(list.get(i))).append("  ");
            }

            System.out.println(line);

            levelStart += levelSize;
            levelSize *= 2;
            level++;
        }

        StringBuilder heapPart = new StringBuilder("Array - heap:   ");
        for (int i = 0; i < heapSize; i++) {
            heapPart.append(describe(list.get(i))).append(" ");
        }
        System.out.println(heapPart);

        StringBuilder sortedPart = new StringBuilder("Array - sorted:");
        for (int i = heapSize; i < list.size(); i++) {
            sortedPart.append(" ").append(describe(list.get(i)));
        }
        System.out.println(sortedPart);
    }

    // ________________________________________________________

    private static String describe(Entity e) {
        return e.getName() + " (" + e.getPrice() + ")";
    }

    // ________________________________________________________

    private static void showUnstable() {

        ArrayList<Entity> list = new ArrayList<>();

        list.add(new Entity("Store 2", 30));
        list.add(new Entity("Store 3", 30));
        list.add(new Entity("Store 1", 10));

        System.out.println("\n\nSTABILITY:");
        System.out.println("Before:");
        list.forEach(System.out::println);

        heapSort(list, false);

        System.out.println("After:");
        list.forEach(System.out::println);

        System.out.println("Store 3 is now BEFORE Store 2, even though they have the same price. Heap Sort is not stable.");
    }
}
