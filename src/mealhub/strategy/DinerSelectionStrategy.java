package mealhub.strategy;

import mealhub.model.Diner;

import java.util.List;

public interface DinerSelectionStrategy {
    Diner selectDiner(List<Diner> diners, List<String> dishNames);
}
