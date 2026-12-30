import java.math.BigDecimal;

public class Topping {
    private final ToppingType type;

    private final BigDecimal quantity;
    public Topping(ToppingType type, BigDecimal quantity) {
        this.type = type;
        this.quantity = quantity;
    }
    public ToppingType getType() {
        return type;
    }
    public BigDecimal getPrice() {
        return BigDecimal.valueOf(this.getType().getPrice());
    }

    public BigDecimal getQuantity() {
        return quantity;
    }
}
