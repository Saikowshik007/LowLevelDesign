public enum PizzaSize {
    SMALL(10),
    MEDIUM(20),
    LARGE(30);

    int basePrice;
    PizzaSize(int basePrice) {
        this.basePrice = basePrice;
    }

    public int getBasePrice() {
        return basePrice;
    }
}
