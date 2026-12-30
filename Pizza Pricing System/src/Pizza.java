import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Pizza {
    private Map<ToppingType, BigDecimal> toppings;

    private final PizzaSize size;

    private final List<ToppingRule>  rules;

    public Pizza(Map<ToppingType, BigDecimal> toppings, PizzaSize size, List<ToppingRule> rules) {
        this.toppings = toppings;
        this.size = size;
        this.rules = rules;
    }
    public Pizza(Map<ToppingType, BigDecimal> toppings, PizzaSize size) {
        this.toppings = toppings;
        this.size = size;
        this.rules = new ArrayList<>();

    }

    public boolean addTopping(Topping topping) {
        Map<ToppingType, BigDecimal> newToppings = new HashMap<>(toppings);
        var current = newToppings.getOrDefault(topping.getType(), BigDecimal.ZERO);
        newToppings.put(topping.getType(), current.add(topping.getQuantity()));
        for (ToppingRule rule : rules) {
            if(!rule.allows(newToppings)) {
                return false;
            }
        }
        this.toppings = newToppings;
        return true;
    }

    public BigDecimal getPrice() {
        var baseprice = new BasePrice(BigDecimal.valueOf(this.getSize().getBasePrice()));
        var catalogPrice = new CatalogPrice(baseprice);
        var discountedPrice = new ApplyCatalogDiscount(
                Map.of(ToppingType.CHEESEBURST, BigDecimal.valueOf(30)), catalogPrice);
        var finalPrice = new ApplyTax(discountedPrice,10);
        return finalPrice.getPrice(this);
    }

    public PizzaSize getSize() {
        return size;
    }

    public Map<ToppingType, BigDecimal> getToppings() {
        return toppings;
    }
}
