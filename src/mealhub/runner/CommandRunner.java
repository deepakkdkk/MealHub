package mealhub.runner;

import mealhub.model.MealOrder;
import mealhub.model.OrderState;
import mealhub.service.DinerService;
import mealhub.service.MealOrderService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CommandRunner {

    private final DinerService dinerService;
    private final MealOrderService mealOrderService;

    public CommandRunner(DinerService dinerService, MealOrderService mealOrderService) {
        this.dinerService = dinerService;
        this.mealOrderService = mealOrderService;
    }

    public void run(List<String> rawInput) {
        if (rawInput == null || rawInput.isEmpty()) {
            System.out.println("No commands to process.");
            return;
        }

        List<TimedCommand> timed = new ArrayList<>();
        for (String line : rawInput) {
            String[] tokens = line.split(",\\s*");
            int ts = Integer.parseInt(tokens[0]);
            timed.add(new TimedCommand(ts, line));
        }

        timed.sort(Comparator.comparingInt(TimedCommand::getTimestamp));

        for (TimedCommand tc : timed) {
            execute(tc);
        }
    }

    private void execute(TimedCommand tc) {
        String[] tokens = tc.getRawCommand().split(",\\s*");
        String action = tokens[1].trim();

        switch (action) {
            case "place-order":
                doPlaceOrder(tokens);
                break;
            case "update-price":
                doUpdatePrice(tokens);
                break;
            case "dispatch-order":
                doDispatch(tokens);
                break;
            default:
                System.out.println("Unknown command: " + action);
        }
    }

    private void doPlaceOrder(String[] tokens) {
        int orderId = Integer.parseInt(tokens[2].trim().replace("order", ""));
        List<String> dishNames = Arrays.stream(Arrays.copyOfRange(tokens, 3, tokens.length))
                .map(String::trim)
                .collect(Collectors.toList());

        MealOrder order = mealOrderService.placeOrder(dishNames, orderId);
        if (order == null) {
            System.out.println("Failed to place order: " + orderId);
        } else {
            System.out.println("Placing order: " + orderId + " with items: " + dishNames);
        }
    }

    private void doUpdatePrice(String[] tokens) {
        int dinerId = Integer.parseInt(tokens[2].trim().replace("restaurant", ""));
        String dishName = tokens[3].trim();
        int newPrice = Integer.parseInt(tokens[4].trim());

        dinerService.updateDish(dinerId, dishName, newPrice, true);
        System.out.println("Updated price for " + dishName + " in diner " + dinerId);
    }

    private void doDispatch(String[] tokens) {
        int orderId = Integer.parseInt(tokens[2].trim().replace("order", ""));

        MealOrder order = mealOrderService.getById(orderId);
        if (order == null) {
            System.out.println("Order with ID " + orderId + " not found.");
            return;
        }
        if (order.getState() == OrderState.DISPATCHED) {
            System.out.println("Order with ID " + orderId + " is already dispatched.");
            return;
        }

        mealOrderService.dispatch(order);
        System.out.println("Dispatching order: " + orderId);
    }
}
