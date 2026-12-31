import java.math.BigDecimal;
import java.util.Map;

public record ApplyCatalogDiscount(Map<ToppingType, BigDecimal> disocunts, PriceComponent wrapper) implements PriceComponent{
    @Override
    public BigDecimal getPrice(Pizza pizza) {
        var subTotal = wrapper.getPrice(pizza);
        for (var topping : pizza.getToppings().entrySet()) {
            var discount = disocunts.get(topping.getKey());
            if (discount != null) {
                var extraQuantity = topping.getValue().subtract(BigDecimal.ONE);
                subTotal = subTotal.subtract(extraQuantity.multiply(discount));
            }
        }

        return subTotal;
    }
}
