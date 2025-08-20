package machine;

import java.util.Scanner;


public class CoffeeMachine {
    public static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Inventory inventory = new Inventory(400, 540, 120, 9, 550);
        CoffeeMachineService coffeeMachineService = new CoffeeMachineService(inventory);
        while (true) {
            System.out.println("\nWrite action (buy, fill, take, clean, remaining, exit): ");
            String action = sc.nextLine().trim().toLowerCase();
            switch (action) {
                case "buy" -> {
                    if (inventory.getOrders() >= 10) {
                        System.out.println("I need cleaning!");
                        break;
                    }
                    System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
                    String choice = sc.nextLine().trim();
                    if (choice.equals("back")) {
                        break;
                    }
                    CoffeeType type = switch (choice) {
                        case "1" -> CoffeeType.ESPRESSO;
                        case "2" -> CoffeeType.LATTE;
                        case "3" -> CoffeeType.CAPPUCCINO;
                        default -> null;
                    };
                    if (type == null) {
                        System.out.println("Invalid choice. Try again.");
                    } else {
                        coffeeMachineService.buy(type);
                    }
                }
                case "fill" -> {
                    System.out.println("Write how many ml of water the coffee machine has: ");
                    int water = Integer.parseInt(sc.nextLine());

                    System.out.println("Write how many ml of milk the coffee machine has: ");
                    int milk = Integer.parseInt(sc.nextLine());

                    System.out.println("Write how many grams of coffee beans the coffee machine has: ");
                    int coffee = Integer.parseInt(sc.nextLine());

                    System.out.println("Write how many cups of coffee you will need: ");
                    int cups = Integer.parseInt(sc.nextLine());
                    coffeeMachineService.fillCoffeeMachine(water, milk, coffee, cups);
                }
                case "take" -> coffeeMachineService.takeMoney();
                case "clean" -> inventory.clean();
                case "remaining" -> System.out.println(inventory.showInventory());
                case "exit" -> {
                    return;
                }
                default -> System.out.println("Invalid option");
            }


        }
    }
}



