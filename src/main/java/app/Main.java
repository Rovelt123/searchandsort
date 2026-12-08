package app;

import app.Bubble.Bubble;
import app.Heap.Heap;
import app.Merge.Merge;
import app.Quick.Quick;

public class Main {

    public static void main(String[] args) {

        SortStrategy strategy = new Bubble();

        strategy.sort(Data.getRandomList());

    }
}
