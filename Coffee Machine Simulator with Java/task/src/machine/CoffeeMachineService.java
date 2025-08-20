package machine;



public class CoffeeMachineService {
    private final Inventory inventory;
    public CoffeeMachineService(Inventory inventory) {
        this.inventory = inventory;
    }


    public void buy(CoffeeType type) {
        if (inventory.hasEnough(type)) {
            System.out.println("I have enough resources, making you a coffee!");
            inventory.buy(type);
        }
    }

    public void fillCoffeeMachine(int water, int milk, int coffee, int cups) {
        inventory.fill(water, milk, coffee, cups);
    }

    public void takeMoney() {
        System.out.println("I gave you $" + inventory.takeMoney());
    }

}
