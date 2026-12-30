public enum ToppingType {
    CHEESEBURST(100),
    CORN(50),
    ONION(30),

    CAPSICUM(50),

    PINEAPPLE(60),

    MUSHROOM(40);

    int price ;
    ToppingType(int price) {
        this.price = price;
    }
    public int getPrice() {
        return price;
    }
}
