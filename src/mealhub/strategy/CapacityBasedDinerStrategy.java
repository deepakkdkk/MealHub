package mealhub.strategy;

import mealhub.model.Diner;

import java.util.List;

public class CapacityBasedDinerStrategy implements DinerSelectionStrategy {

    @Override
    public Diner selectDiner(List<Diner> diners, List<String> dishNames) {
        if (diners == null || diners.isEmpty()) {
            return null;
        }

        Diner chosen = null;
        int bestCapacity = 0;

        for (Diner d : diners) {
            if (d.getSlotCapacity() < dishNames.size()) {
                continue;
            }

            boolean hasAll = true;
            for (String name : dishNames) {
                if (!d.getDishes().containsKey(name)) {
                    hasAll = false;
                    break;
                }
            }

            if (hasAll && d.getSlotCapacity() > bestCapacity) {
                bestCapacity = d.getSlotCapacity();
                chosen = d;
            }
        }

        return chosen;
    }
}
