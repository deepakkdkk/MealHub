package mealhub.service;

import mealhub.model.Dish;
import mealhub.model.Diner;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DinerServiceImpl implements DinerService {

    private final Map<Integer, Diner> dinerRegistry = new HashMap<>();

    @Override
    public boolean registerDiner(Diner diner, List<Dish> dishes, int slotCapacity) {
        if (diner == null || dishes == null || dishes.isEmpty() || slotCapacity <= 0) {
            return false;
        }

        if (dinerRegistry.containsKey(diner.getId())) {
            return false;
        }

        diner.setSlotCapacity(slotCapacity);
        dinerRegistry.put(diner.getId(), diner);

        for (Dish d : dishes) {
            if (d != null && d.getName() != null && !d.getName().isEmpty()) {
                diner.addDish(d);
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean updateDish(int dinerId, String dishName, int price, boolean available) {
        if (dishName == null || dishName.isEmpty() || price <= 0) {
            return false;
        }

        Diner diner = dinerRegistry.get(dinerId);
        if (diner == null) {
            return false;
        }

        Dish dish = diner.getDish(dishName);
        if (dish == null) {
            return false;
        }

        dish.setPrice(price);
        dish.setAvailable(available);
        diner.addDish(dish);
        return true;
    }

    @Override
    public boolean updateSlotCapacity(int dinerId, int newCapacity) {
        if (newCapacity < 0) {
            return false;
        }

        Diner diner = dinerRegistry.get(dinerId);
        if (diner != null) {
            diner.setSlotCapacity(newCapacity);
            return true;
        }
        return false;
    }

    @Override
    public List<Diner> listAllDiners() {
        if (dinerRegistry.isEmpty()) {
            return null;
        }
        return dinerRegistry.values().stream().collect(Collectors.toList());
    }

    @Override
    public Diner getDiner(int dinerId) {
        return dinerRegistry.get(dinerId);
    }
}
