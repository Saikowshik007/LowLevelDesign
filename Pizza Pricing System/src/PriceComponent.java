import java.math.BigDecimal;

public interface PriceComponent {
    BigDecimal getPrice(Pizza pizza);
}
