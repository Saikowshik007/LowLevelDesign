import java.math.BigDecimal;
import java.util.Map;

public interface ToppingRule {
    boolean allows(Map<ToppingType, BigDecimal>proposedToppings);
}
