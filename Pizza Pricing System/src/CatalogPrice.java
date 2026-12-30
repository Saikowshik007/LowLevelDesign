import java.math.BigDecimal;

public record CatalogPrice(PriceComponent wrapper) implements PriceComponent {
    @Override
    public BigDecimal getPrice(Pizza pizza) {
        var base = wrapper.getPrice(pizza);
        for(var topping : pizza.getToppings().keySet()){
            base = base.add(BigDecimal.valueOf(topping.getPrice()).multiply(pizza.getToppings().get(topping)));
        }
        return base;
    }
}
