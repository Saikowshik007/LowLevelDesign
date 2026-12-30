import java.math.BigDecimal;

public record BasePrice(BigDecimal amount) implements PriceComponent {
    @Override
    public BigDecimal getPrice(Pizza pizza) {
        return amount;
    }
}
