package mealhub.service;

import mealhub.model.MealOrder;

import java.util.List;

public interface MealOrderService {

    MealOrder placeOrder(List<String> dishNames, Integer orderId);

    MealOrder dispatch(MealOrder order);

    List<MealOrder> listDispatched();

    MealOrder getById(int orderId);
}
