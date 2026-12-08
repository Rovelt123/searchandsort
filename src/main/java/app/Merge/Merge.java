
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

        int n1 = middle - first + 1;
        int n2 = last - middle;

        Entity[] left = new Entity[n1];
        Entity[] right = new Entity[n2];

        for (int i = 0; i < n1; i++) {
            left[i] = list.get(first + i);
        }

        for (int j = 0; j < n2; j++) {
            right[j] = list.get(middle + 1 + j);
        }

        int i = 0;
        int j = 0;
        int k = first;

        while (i < n1 && j < n2) {

            if (counter.compare(left[i], right[j]) <= 0) {

                list.set(k, left[i]);
                i++;

            } else {

                list.set(k, right[j]);
                j++;
            }

            k++;
        }

        while (i < n1) {
            list.set(k, left[i]);
            i++;
            k++;
        }

        while (j < n2) {
            list.set(k, right[j]);
            j++;
            k++;
        }
    }

    // ________________________________________________________

    public static String getNames(
            ArrayList<Entity> list,
            int first,
            int last) {

        StringBuilder result = new StringBuilder("[");

        for (int i = first; i <= last; i++) {

            result.append(list.get(i).getName());

            if (i < last) {
                result.append(", ");
            }
        }

        result.append("]");

        return result.toString();
    }
}
