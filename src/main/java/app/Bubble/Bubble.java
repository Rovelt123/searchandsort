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

    public static void bubbleSort(ArrayList<Entity> bubbles) {

        Counter counter = new Counter();

        System.out.println("Array without sorted:");
        bubbles.forEach(System.out::println);

        for (int i = 0; i < bubbles.size() - 1; i++) {

            boolean swapped = false;

            System.out.println("\nPass: " + (i + 1));

            for (int j = 0; j < bubbles.size() - 1 - i; j++) {

                Entity current = bubbles.get(j);
                Entity next = bubbles.get(j + 1);

                System.out.println("Comparing: " + current.getName()
                    + " (" + current.getPrice() + ") and "
                    + next.getName() + " (" + next.getPrice() + ")");

                if (counter.compare(current, next) > 0) {

                    System.out.println("Swapping!");

                    counter.swap(bubbles, j, j + 1);

                    swapped = true;

                }
            }

            System.out.println("Array after pass " + (i + 1) + ":");
            bubbles.forEach(System.out::println);

            if (!swapped) {

                System.out.println("No swaps. Array is sorted!");
                break;

            }
        }

        System.out.println("\nTotal comparisons: " + counter.getComparisons());
        System.out.println("Total swaps: " + counter.getSwaps());

    }
}
