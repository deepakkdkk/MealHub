package mealhub.model;

import java.util.HashMap;
import java.util.Map;

public class MealOrder {
    private int id;
    private String dinerName;
    private int dinerId;
    private OrderState state;
    private Map<Dish, Integer> lineItems;
    private double totalAmount;

    public MealOrder(int id, String dinerName, int dinerId) {
        this.id = id;
        this.dinerName = dinerName;
        this.dinerId = dinerId;
        this.state = OrderState.PENDING;
        this.totalAmount = 0.0;
        this.lineItems = new HashMap<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDinerName() {
        return dinerName;
    }

    public void setDinerName(String dinerName) {
        this.dinerName = dinerName;
    }

    public Map<Dish, Integer> getLineItems() {
        return lineItems;
    }

    public void setLineItems(Map<Dish, Integer> lineItems) {
        this.lineItems = lineItems;
    }

    public OrderState getState() {
        return state;
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public int getDinerId() {
        return dinerId;
    }

    public void setDinerId(int dinerId) {
        this.dinerId = dinerId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
