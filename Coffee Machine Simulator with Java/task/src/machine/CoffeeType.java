package machine;

public enum CoffeeType {
    ESPRESSO(250, 0, 16, 4),
    LATTE(350, 75, 20, 7),
    CAPPUCCINO(200, 100, 12, 6);

    private final int waterAmount;
    private final int milkAmount;
    private final int coffeeAmount;
    private final int price;

    CoffeeType(int waterAmount, int milkAmount, int coffeeAmount, int price) {
        this.waterAmount = waterAmount;
        this.milkAmount = milkAmount;
        this.coffeeAmount = coffeeAmount;
        this.price = price;
    }

    public int getWaterAmount() {
        return waterAmount;
    }

    public int getMilkAmount() {
        return milkAmount;
    }

    public int getCoffeeAmount() {
        return coffeeAmount;
    }

    public int getPrice() {
        return price;
    }
}

