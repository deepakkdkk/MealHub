package mealhub.service;

import mealhub.model.Dish;
import mealhub.model.Diner;
import mealhub.model.MealOrder;
import mealhub.model.OrderState;
import mealhub.strategy.DinerSelectionStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MealOrderServiceImpl implements MealOrderService {

    private final List<MealOrder> dispatched = new ArrayList<>();
    private final List<MealOrder> allOrders = new ArrayList<>();
    private final DinerService dinerService;
    private final DinerSelectionStrategy selectionStrategy;

    public MealOrderServiceImpl(DinerService dinerService, DinerSelectionStrategy selectionStrategy) {
        this.dinerService = dinerService;
        this.selectionStrategy = selectionStrategy;
    }

    @Override
    public MealOrder placeOrder(List<String> dishNames, Integer orderId) {
        if (dishNames == null || dishNames.isEmpty()) {
            throw new IllegalArgumentException("Dish list cannot be null or empty");
        }

        Diner diner = selectionStrategy.selectDiner(dinerService.listAllDiners(), dishNames);
        if (diner == null) {
            throw new IllegalStateException("No diner available to fulfill the order");
        }

        Map<String, Dish> catalog = diner.getDishes();
        Map<Dish, Integer> cart = new HashMap<>();

        for (String name : dishNames) {
            Dish dish = catalog.get(name);
            if (dish == null) {
                throw new IllegalArgumentException(
                        "Dish " + name + " not found at " + diner.getName()
                );
            }
            cart.merge(dish, 1, Integer::sum);
        }

        MealOrder order = new MealOrder(orderId, diner.getName(), diner.getId());
        order.setLineItems(cart);
        order.setState(OrderState.ACCEPTED);

        double amount = cart.entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                .sum();
        order.setTotalAmount(amount);

        diner.acceptOrder(order);
        dinerService.updateSlotCapacity(
                diner.getId(),
                diner.getSlotCapacity() - dishNames.size()
        );
        allOrders.add(order);

        return order;
    }

    @Override
    public MealOrder dispatch(MealOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (order.getState() == OrderState.DISPATCHED) {
            throw new IllegalStateException("Order already dispatched");
        }

        order.setState(OrderState.DISPATCHED);

        int slotsUsed = order.getLineItems().values().stream()
                .mapToInt(Integer::intValue)
                .sum();

        int dinerId = order.getDinerId();
        Diner diner = dinerService.getDiner(dinerId);
        dinerService.updateSlotCapacity(
                dinerId,
                diner.getSlotCapacity() + slotsUsed
        );

        dispatched.add(order);
        return order;
    }

    @Override
    public List<MealOrder> listDispatched() {
        if (dispatched == null || dispatched.isEmpty()) {
            return new ArrayList<>();
        }
        return dispatched.stream()
                .filter(o -> o.getState() == OrderState.DISPATCHED)
                .collect(Collectors.toList());
    }

    @Override
    public MealOrder getById(int orderId) {
        if (allOrders == null || allOrders.isEmpty()) {
            return null;
        }
        return allOrders.stream()
                .filter(o -> o.getId() == orderId)
                .findFirst()
                .orElse(null);
    }
}
