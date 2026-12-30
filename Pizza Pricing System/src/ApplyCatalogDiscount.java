import java.math.BigDecimal;
import java.util.Map;

public record ApplyCatalogDiscount(Map<ToppingType, BigDecimal> disocunts, PriceComponent wrapper) implements PriceComponent{
    @Override
    public BigDecimal getPrice(Pizza pizza) {
        var subTotal = wrapper.getPrice(pizza);
        for (ToppingType topping : disocunts.keySet()) {
            for(ToppingType toppingType : pizza.getToppings().keySet()) {
                if(toppingType.equals(topping)){
                    subTotal.subtract(
                            pizza.getToppings().get(toppingType)
                                    .subtract(BigDecimal.ONE)
                                    .multiply(disocunts.get(topping)));
                }
            }
        }
        return subTotal;
    }
}
