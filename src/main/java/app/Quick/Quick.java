
package app.Quick;

import app.Counter;
import app.Data;
import app.Entity;
import app.SortStrategy;

import java.util.ArrayList;

public class Quick implements SortStrategy {

    static Counter counter = new Counter();

    enum PivotStrategy {LAST_ELEMENT, MEDIAN_OF_THREE}

    @Override
    public void sort(ArrayList<Entity> list) {
        runSort("QUICK SORT", list, PivotStrategy.LAST_ELEMENT, true);
    }

    // ________________________________________________________

    public static void main(String[] args) {

        runSort("RANDOM", Data.getRandomList(), PivotStrategy.LAST_ELEMENT, true);

        /*runSort("ALREADY SORTED", Data.getSortedList(), PivotStrategy.LAST_ELEMENT, true);

        runSort("REVERSE SORTED", Data.getReverseSortedList(), PivotStrategy.LAST_ELEMENT, true);

        runSort("SORTED - MEDIAN OF THREE", Data.getSortedList(), PivotStrategy.MEDIAN_OF_THREE, true);

        runSort("1000 ELEMENTS - LAST ELEMENT", Data.getLargeSortedList(1000), PivotStrategy.LAST_ELEMENT, false);

        runSort("1000 ELEMENTS - MEDIAN OF THREE", Data.getLargeSortedList(1000), PivotStrategy.MEDIAN_OF_THREE, false);*/

    }

    // ________________________________________________________

    public static void runSort(String title, ArrayList<Entity> list, PivotStrategy strategy, boolean visualize) {

        counter.reset();

        System.out.println("\n================================");
        System.out.println(title);
        System.out.println("================================");

        if (visualize) {
            System.out.println("Original list:");
            list.forEach(System.out::println);
        }

        quickSort(list, 0, list.size() - 1, 0,
                strategy, visualize);

        if (visualize) {
            System.out.println("\nSorted list:");
            list.forEach(System.out::println);
        }

        System.out.println("\nTotal comparisons: " + counter.getComparisons());
        System.out.println("Total swaps: " + counter.getSwaps());
    }


    // ________________________________________________________

    private static void quickSort(ArrayList<Entity> list, int low, int high, int depth, PivotStrategy strategy, boolean visualize) {

        if (low < high) {

            if (strategy == PivotStrategy.MEDIAN_OF_THREE) {

                int pivotIndex = medianOfThree(list, low, high);

                counter.swap(list, pivotIndex, high);
            }

            int pivotIndex = partition(list, low, high, depth, visualize);

            quickSort(list, low, pivotIndex - 1, depth + 1, strategy, visualize);

            quickSort(list, pivotIndex + 1, high, depth + 1, strategy, visualize);
        }
    }

    // ________________________________________________________

    private static int partition(ArrayList<Entity> list, int low, int high, int depth, boolean visualize) {

        String indent = "  ".repeat(depth);

        Entity pivot = list.get(high);

        if (visualize) {
            System.out.println("\n" + indent + "Pivot: " + pivot.getName() + " (" + pivot.getPrice() + ")");
        }

        int lastSmallerIndex = low - 1;

        for (int currentIndex = low; currentIndex < high; currentIndex++) {

            Entity current = list.get(currentIndex);

            if (visualize) {
                System.out.println(indent + "Comparing: " + current.getName() + " (" + current.getPrice() + ") with pivot " + pivot.getPrice());
            }

            if (counter.compare(current, pivot) <= 0) {

                lastSmallerIndex++;

                if (visualize) {
                    System.out.println(indent + current.getName() + " is smaller than or equal to pivot.");
                }

                counter.swap(list, lastSmallerIndex, currentIndex);
            }
        }

        counter.swap(list, lastSmallerIndex + 1, high);

        int pivotFinalPosition = lastSmallerIndex + 1;

        if (visualize) {
            System.out.println(indent + "Pivot final position: " + pivotFinalPosition);

            System.out.println(indent + "After partition:");
            System.out.println(indent + list);
        }

        return pivotFinalPosition;
    }

    // ________________________________________________________

    private static int medianOfThree(ArrayList<Entity> list, int low, int high) {

        int middle = low + (high - low) / 2;

        Entity firstEntity = list.get(low);
        Entity middleEntity = list.get(middle);
        Entity lastEntity = list.get(high);

        if (counter.compare(firstEntity, middleEntity) <= 0) {

            if (counter.compare(middleEntity, lastEntity) <= 0) {
                return middle;
            }

            if (counter.compare(firstEntity, lastEntity) <= 0) {
                return high;
            }

            return low;

        } else {

            if (counter.compare(firstEntity, lastEntity) <= 0) {
                return low;
            }

            if (counter.compare(middleEntity, lastEntity) <= 0) {
                return high;
            }

            return middle;
        }
    }

}
