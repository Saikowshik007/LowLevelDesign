import java.math.BigDecimal;
import java.util.Map;

public class HealthConstraintRule implements ToppingRule {

    @Override
    public boolean allows(Map<ToppingType, BigDecimal> proposedToppings) {
        return !(proposedToppings.containsKey(ToppingType.CHEESEBURST) && proposedToppings.containsKey(ToppingType.MUSHROOM));
    }
}
