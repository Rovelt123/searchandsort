package app;

import java.util.ArrayList;

public class Data {

    public static ArrayList<Entity> getRandomList() {

        ArrayList<Entity> list = new ArrayList<>();

        list.add(new Entity("Store 1", 10));
        list.add(new Entity("Store 2", 30));
        list.add(new Entity("Store 3", 30));
        list.add(new Entity("Store 4", 2));
        list.add(new Entity("Store 5", 6));
        list.add(new Entity("Store 6", 100));
        list.add(new Entity("Store 7", 5));
        list.add(new Entity("Store 8", 340));
        list.add(new Entity("Store 9", 1000));
        list.add(new Entity("Store 10", 49));

        return list;
    }

    // ________________________________________________________

    public static ArrayList<Entity> getSortedList() {

        ArrayList<Entity> list = new ArrayList<>();

        list.add(new Entity("Store 4", 2));
        list.add(new Entity("Store 7", 5));
        list.add(new Entity("Store 5", 6));
        list.add(new Entity("Store 1", 10));
        list.add(new Entity("Store 2", 30));
        list.add(new Entity("Store 3", 30));
        list.add(new Entity("Store 10", 49));
        list.add(new Entity("Store 6", 100));
        list.add(new Entity("Store 8", 340));
        list.add(new Entity("Store 9", 1000));

        return list;
    }

    // ________________________________________________________

    public static ArrayList<Entity> getReverseSortedList() {

        ArrayList<Entity> list = new ArrayList<>();

        list.add(new Entity("Store 9", 1000));
        list.add(new Entity("Store 8", 340));
        list.add(new Entity("Store 6", 100));
        list.add(new Entity("Store 10", 49));
        list.add(new Entity("Store 3", 30));
        list.add(new Entity("Store 2", 30));
        list.add(new Entity("Store 1", 10));
        list.add(new Entity("Store 5", 6));
        list.add(new Entity("Store 7", 5));
        list.add(new Entity("Store 4", 2));

        return list;
    }

    // ________________________________________________________

    public static ArrayList<Entity> getLargeSortedList(int size) {

        ArrayList<Entity> list = new ArrayList<>();

        for (int i = 1; i <= size; i++) {
            list.add(new Entity("Store " + i, i));
        }

        return list;
    }
}
