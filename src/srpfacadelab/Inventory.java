package srpfacadelab;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    public static final int MAX_CARRYING_CAPACITY = 1000;

    private List<Item> items;
    private int carryingCapacity;

    public Inventory() {
        items = new ArrayList<Item>();
        carryingCapacity = MAX_CARRYING_CAPACITY;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public boolean hasItem(Item item) {
        for (Item i : items) {
            if (i.getId() == item.getId())
                return true;
        }
        return false;
    }

    public int getTotalWeight() {
        int sum = 0;
        for (Item i : items) {
            sum += i.getWeight();
        }
        return sum;
    }

    public int calculateTotalArmour() {
        int total = 0;
        for (Item i : items) {
            total += i.getArmour();
        }
        return total;
    }

    public boolean canCarry(Item item) {
        return getTotalWeight() + item.getWeight() <= carryingCapacity;
    }

    public int getCarryingCapacity() {
        return carryingCapacity;
    }
}
