package app;

import java.util.ArrayList;

public class Counter {

    private int comparisons = 0;
    private int swaps = 0;

    // ________________________________________________________

    public int compare(Entity first, Entity second) {

        comparisons++;

        return Integer.compare(first.getPrice(), second.getPrice());
    }

    // ________________________________________________________

    public void swap(ArrayList<Entity> list, int first, int second) {

        if (first == second) {
            return;
        }

        Entity temp = list.get(first);

        list.set(first, list.get(second));
        list.set(second, temp);

        swaps++;
    }

    // ________________________________________________________

    public void reset() {
        comparisons = 0;
        swaps = 0;
    }

    // ________________________________________________________

    public int getComparisons() {
        return comparisons;
    }

    // ________________________________________________________

    public int getSwaps() {
        return swaps;
    }
}
