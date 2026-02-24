package mealhub.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Diner {
    private int id;
    private String name;
    private String address;
    private int slotCapacity;
    private final Map<String, Dish> dishes;
    private List<MealOrder> fulfilledOrders;

    public Diner(int id, String name, String address, int slotCapacity) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.slotCapacity = slotCapacity;
        this.dishes = new HashMap<>();
        this.fulfilledOrders = new ArrayList<>();
    }

    public void addDish(Dish dish) {
        dishes.put(dish.getName(), dish);
    }

    public void removeDish(String dishName) {
        dishes.remove(dishName);
    }

    public Dish getDish(String dishName) {
        return dishes.get(dishName);
    }

    public Map<String, Dish> getDishes() {
        return dishes;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSlotCapacity() {
        return slotCapacity;
    }

    public void setSlotCapacity(int slotCapacity) {
        this.slotCapacity = slotCapacity;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<MealOrder> getFulfilledOrders() {
        return fulfilledOrders;
    }

    public void acceptOrder(MealOrder order) {
        if (fulfilledOrders.size() < slotCapacity) {
            fulfilledOrders.add(order);
        } else {
            throw new IllegalStateException("Slot capacity exceeded for diner: " + name);
        }
    }
}
