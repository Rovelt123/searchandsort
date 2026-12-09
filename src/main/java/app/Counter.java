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

    public void swap(ArrayList<Entity> list, int firstIndex, int secondIndex) {

        if (firstIndex == secondIndex) {
            return;
        }

        Entity firstEntity = list.get(firstIndex);

        list.set(firstIndex, list.get(secondIndex));
        list.set(secondIndex, firstEntity);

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
