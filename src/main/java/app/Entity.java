package app;

public class Entity {
    private final String name;
    private final int price;

    // ________________________________________________________

    public Entity(String name, int price) {
        this.name = name;
        this.price = price;
    }

    // ________________________________________________________

    public String getName() {
        return name;
    }

    // ________________________________________________________

    public int getPrice() {
        return price;
    }

    // ________________________________________________________

    @Override
    public String toString() {
        return "name=" + name + ", price=" + price;
    }
}
