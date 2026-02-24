package mealhub;

import mealhub.model.Dish;
import mealhub.model.Diner;
import mealhub.runner.CommandRunner;
import mealhub.service.DinerService;
import mealhub.service.DinerServiceImpl;
import mealhub.service.MealOrderService;
import mealhub.service.MealOrderServiceImpl;
import mealhub.strategy.CapacityBasedDinerStrategy;
import mealhub.strategy.DinerSelectionStrategy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MealHubApp {

    public static void main(String[] args) {
        DinerService dinerService = new DinerServiceImpl();

        Diner d1 = new Diner(1, "Spice Junction", "Central Plaza", 120);
        Diner d2 = new Diner(2, "Urban Tadka", "Riverside Walk", 180);
        Diner d3 = new Diner(3, "Green Leaf Cafe", "Tech Park", 220);

        List<Dish> spiceJunctionMenu = new ArrayList<>();
        List<Dish> urbanTadkaMenu = new ArrayList<>();
        List<Dish> greenLeafMenu = new ArrayList<>();

        Dish dish1 = new Dish(1, "Margherita Pizza", 220, true);
        Dish dish2 = new Dish(2, "Pasta Alfredo", 190, true);
        Dish dish3 = new Dish(3, "Greek Salad", 160, true);
        Dish dish4 = new Dish(4, "Veggie Burger", 210, true);
        Dish dish5 = new Dish(5, "Tomato Soup", 120, true);

        spiceJunctionMenu.addAll(Arrays.asList(dish1, dish2, dish3));
        urbanTadkaMenu.addAll(Arrays.asList(dish2, dish4, dish5));
        greenLeafMenu.addAll(Arrays.asList(dish1, dish3, dish5));

        dinerService.registerDiner(d1, spiceJunctionMenu, 80);
        dinerService.registerDiner(d2, urbanTadkaMenu, 120);
        dinerService.registerDiner(d3, greenLeafMenu, 150);

        DinerSelectionStrategy strategy = new CapacityBasedDinerStrategy();
        MealOrderService orderService = new MealOrderServiceImpl(dinerService, strategy);
        CommandRunner runner = new CommandRunner(dinerService, orderService);

        List<String> input = Arrays.asList(
                "5, place-order, order2, Margherita Pizza, Pasta Alfredo, Greek Salad",
                "2, update-price, restaurant3, Margherita Pizza, 50",
                "8, dispatch-order, order2",
                "5, place-order, order3, Pasta Alfredo, Greek Salad",
                "3, place-order, order1, Margherita Pizza"
        );

        runner.run(input);
    }
}
