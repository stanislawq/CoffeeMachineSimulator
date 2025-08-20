package machine;

public class Inventory {
    private int waterAmount;
    private int milkAmount;
    private int coffeeAmount;
    private int cupsAmount;
    private int money;
    private int orders;

    public Inventory(int waterAmount, int milkAmount, int coffeeAmount, int cupsAmount, int money) {
        this.waterAmount = waterAmount;
        this.milkAmount = milkAmount;
        this.coffeeAmount = coffeeAmount;
        this.cupsAmount = cupsAmount;
        this.money = money;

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

    public int getCupsAmount() {
        return cupsAmount;
    }

    public int getMoney() {
        return money;
    }

    public int getOrders() {
        return orders;
    }

    public void fill(int fillWaterAmount, int fillMilkAmount, int fillCoffeeAmount, int fillCupsAmount) {
        waterAmount += fillWaterAmount;
        milkAmount += fillMilkAmount;
        coffeeAmount += fillCoffeeAmount;
        cupsAmount += fillCupsAmount;
    }

    public void buy(CoffeeType type) {
        waterAmount -= type.getWaterAmount();
        milkAmount -= type.getMilkAmount();
        coffeeAmount -= type.getCoffeeAmount();
        cupsAmount -= 1;
        money += type.getPrice();
    }

    public boolean hasEnough(CoffeeType type) {
        if (waterAmount < type.getWaterAmount()) {
            System.out.println("Sorry, not enough water!");
            return false;
        } else if (milkAmount < type.getMilkAmount()) {
            System.out.println("Sorry, not enough milk!");
            return false;
        } else if (coffeeAmount < type.getCoffeeAmount()) {
            System.out.println("Sorry, not enough coffee!");
            return false;
        } else if (cupsAmount < 1) {
            System.out.println("Sorry, not enough cups!");
            return false;
        } else {
            orders++;
            return true;
        }
    }


    public int takeMoney() {
        int cash = money;
        money = 0;
        return cash;
    }

    public void clean() {
        orders = 0;
        System.out.println("I have been cleaned!");
    }


    public String showInventory() {
        return "\nThe coffee machine has:\n" +
                waterAmount + " ml of water\n" +
                milkAmount + " ml of milk\n" +
                coffeeAmount + " g of coffee beans\n" +
                cupsAmount + " disposable cups\n" +
                "$" + money + " of money\n";
    }
}

