package mealhub.service;

import mealhub.model.Dish;
import mealhub.model.Diner;

import java.util.List;

public interface DinerService {

    boolean registerDiner(Diner diner, List<Dish> dishes, int slotCapacity);

    boolean updateDish(int dinerId, String dishName, int price, boolean available);

    boolean updateSlotCapacity(int dinerId, int newCapacity);

    List<Diner> listAllDiners();

    Diner getDiner(int dinerId);
}
