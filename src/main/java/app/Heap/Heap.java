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

        int listSize = list.size();

        if (visualize) {
            System.out.println("\n--- PHASE 1: Build max-heap ---");
        }

        for (int parentIndex = listSize / 2 - 1; parentIndex >= 0; parentIndex--) {
            siftDown(list, parentIndex, listSize, visualize);
        }

        if (visualize) {
            System.out.println("\nMax-heap is built (the root is the largest):");
            printTree(list, listSize);
        }

        if (visualize) {
            System.out.println("\n--- PHASE 2: Swap root with last and restore heap ---");
        }

        for (int lastHeapIndex = listSize - 1; lastHeapIndex > 0; lastHeapIndex--) {

            if (visualize) {
                System.out.println("\nRoot " + describe(list.get(0)) + " is swapped with the last element in the heap "
                    + describe(list.get(lastHeapIndex)) + " and is now in its final position (index " + lastHeapIndex + ")");
            }

            counter.swap(list, 0, lastHeapIndex);

            siftDown(list, 0, lastHeapIndex, visualize);

            if (visualize) {
                printTree(list, lastHeapIndex);
            }
        }
    }

    // ________________________________________________________

    private static void siftDown(ArrayList<Entity> list, int currentIndex, int heapSize, boolean visualize) {

        while (true) {

            int leftChild = 2 * currentIndex + 1;
            int rightChild = 2 * currentIndex + 2;
            int largest = currentIndex;

            if (leftChild < heapSize) {
                if (counter.compare(list.get(leftChild), list.get(largest)) > 0) {
                    largest = leftChild;
                }
            }

            if (rightChild < heapSize) {
                if (counter.compare(list.get(rightChild), list.get(largest)) > 0) {
                    largest = rightChild;
                }
            }

            if (largest == currentIndex) {
                return;
            }

            if (visualize) {
                System.out.println("  " + describe(list.get(currentIndex)) + " is smaller than its largest child "
                    + describe(list.get(largest)) + " and moves one level down");
            }

            counter.swap(list, currentIndex, largest);
            currentIndex = largest;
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

            for (int index = levelStart; index < levelStart + levelSize && index < heapSize; index++) {
                line.append(describe(list.get(index))).append("  ");
            }

            System.out.println(line);

            levelStart += levelSize;
            levelSize *= 2;
            level++;
        }

        StringBuilder heapPart = new StringBuilder("Array - heap:   ");
        for (int index = 0; index < heapSize; index++) {
            heapPart.append(describe(list.get(index))).append(" ");
        }
        System.out.println(heapPart);

        StringBuilder sortedPart = new StringBuilder("Array - sorted:");
        for (int index = heapSize; index < list.size(); index++) {
            sortedPart.append(" ").append(describe(list.get(index)));
        }
        System.out.println(sortedPart);
    }

    // ________________________________________________________

    private static String describe(Entity entity) {
        return entity.getName() + " (" + entity.getPrice() + ")";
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
