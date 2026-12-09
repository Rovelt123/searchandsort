package app.Bubble;

import app.Counter;
import app.Data;
import app.Entity;
import app.SortStrategy;

import java.util.ArrayList;

public class Bubble implements SortStrategy {

    @Override
    public void sort(ArrayList<Entity> list) {
        bubbleSort(list);
    }

    // ________________________________________________________

    public static void main(String[] args) {
        ArrayList<Entity> random = Data.getRandomList();
        ArrayList<Entity> sorted = Data.getSortedList();
        ArrayList<Entity> reverseSorted = Data.getReverseSortedList();


        System.out.println("Random:");
        bubbleSort(random);

        /*System.out.println("Sorted:");
        bubbleSort(sorted);

        System.out.println("Reverse Sorted:");
        bubbleSort(reverseSorted);*/
    }

    // ________________________________________________________

    public static void bubbleSort(ArrayList<Entity> list) {

        Counter counter = new Counter();

        System.out.println("Array without sorted:");
        list.forEach(System.out::println);

        for (int pass = 0; pass < list.size() - 1; pass++) {

            boolean swapped = false;

            System.out.println("\nPass: " + (pass + 1));

            for (int position = 0; position < list.size() - 1 - pass; position++) {

                Entity current = list.get(position);
                Entity next = list.get(position + 1);

                System.out.println("Comparing: " + current.getName()
                    + " (" + current.getPrice() + ") and "
                    + next.getName() + " (" + next.getPrice() + ")");

                if (counter.compare(current, next) > 0) {

                    System.out.println("Swapping!");

                    counter.swap(list, position, position + 1);

                    swapped = true;

                }
            }

            System.out.println("Array after pass " + (pass + 1) + ":");
            list.forEach(System.out::println);

            if (!swapped) {

                System.out.println("No swaps. Array is sorted!");
                break;

            }
        }

        System.out.println("\nTotal comparisons: " + counter.getComparisons());
        System.out.println("Total swaps: " + counter.getSwaps());

    }
}
