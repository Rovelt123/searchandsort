
package app.Merge;

import app.Counter;
import app.Data;
import app.Entity;
import app.SortStrategy;

import java.util.ArrayList;

public class Merge implements SortStrategy {

    static Counter counter = new Counter();

    @Override
    public void sort(ArrayList<Entity> list) {
        runSort(list);
    }

    // ________________________________________________________

    public static void main(String[] args) {

        System.out.println("RANDOM:");
        runSort(Data.getRandomList());

        /*System.out.println("\nALREADY SORTED:");
        runSort(Data.getSortedList());

        System.out.println("\nREVERSE SORTED:");
        runSort(Data.getReverseSortedList());*/
    }

    // ________________________________________________________

    public static void runSort(ArrayList<Entity> list) {

        counter.reset();

        System.out.println("Original list:");
        list.forEach(System.out::println);

        mergeSort(list, 0, list.size() - 1, 0);

        System.out.println("\nSorted list:");
        list.forEach(System.out::println);

        System.out.println("\nTotal comparisons: " + counter.getComparisons());
    }

    // ________________________________________________________

    static void mergeSort(
            ArrayList<Entity> list,
            int first,
            int last,
            int depth) {

        String indent = "  ".repeat(depth);

        if (first < last) {

            int middle = first + (last - first) / 2;

            System.out.println(indent + "Divide: " + getNames(list, first, last));

            mergeSort(list, first, middle, depth + 1);

            mergeSort(list, middle + 1, last, depth + 1);

            System.out.println(indent + "Merge: " + getNames(list, first, middle) + " + " + getNames(list, middle + 1, last));

            merge(list, first, middle, last);

            System.out.println(indent + "Result: "
                    + getNames(list, first, last));

        }
    }

    // ________________________________________________________

    public static void merge(
            ArrayList<Entity> list,
            int first,
            int middle,
            int last) {

        int leftSize = middle - first + 1;
        int rightSize = last - middle;

        Entity[] leftHalf = new Entity[leftSize];
        Entity[] rightHalf = new Entity[rightSize];

        for (int index = 0; index < leftSize; index++) {
            leftHalf[index] = list.get(first + index);
        }

        for (int index = 0; index < rightSize; index++) {
            rightHalf[index] = list.get(middle + 1 + index);
        }

        int leftIndex = 0;
        int rightIndex = 0;
        int mergedIndex = first;

        while (leftIndex < leftSize && rightIndex < rightSize) {

            if (counter.compare(leftHalf[leftIndex], rightHalf[rightIndex]) <= 0) {

                list.set(mergedIndex, leftHalf[leftIndex]);
                leftIndex++;

            } else {

                list.set(mergedIndex, rightHalf[rightIndex]);
                rightIndex++;
            }

            mergedIndex++;
        }

        while (leftIndex < leftSize) {
            list.set(mergedIndex, leftHalf[leftIndex]);
            leftIndex++;
            mergedIndex++;
        }

        while (rightIndex < rightSize) {
            list.set(mergedIndex, rightHalf[rightIndex]);
            rightIndex++;
            mergedIndex++;
        }
    }

    // ________________________________________________________

    public static String getNames(
            ArrayList<Entity> list,
            int first,
            int last) {

        StringBuilder result = new StringBuilder("[");

        for (int index = first; index <= last; index++) {

            result.append(list.get(index).getName());

            if (index < last) {
                result.append(", ");
            }
        }

        result.append("]");

        return result.toString();
    }
}
