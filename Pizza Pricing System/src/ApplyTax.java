import java.math.BigDecimal;

public record ApplyTax(PriceComponent wrapper, float taxPercentage) implements PriceComponent {

    @Override
    public BigDecimal getPrice(Pizza pizza) {
        var tax = taxPercentage/100;
        var subTotal = wrapper.getPrice(pizza);
        if(pizza.getToppings().containsKey(ToppingType.CHEESEBURST)){
            tax*=1.3;
        }
        return subTotal.multiply(BigDecimal.valueOf(tax).divide(new BigDecimal(100)));
    }
}
