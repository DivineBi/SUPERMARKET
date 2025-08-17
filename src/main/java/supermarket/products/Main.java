package supermarket.products;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList <GroceryProduct> cart = new ArrayList <GroceryProduct>();
        GroceryProduct toast = new GroceryProduct("Toast", 2.5, 10);
        cart.add(toast);
        // System.out.print(toast.display());
        // System.out.print(toast.getActualPrice());

        Beverage coke = new Beverage("Coke", 1.5, 0, SugarLevel.ZERO);
        cart.add(coke);

        DairyProduct milk = new DairyProduct("Milk", 4, 0, Fat.FULLCREAM);
        cart.add(milk);

        double total = 0;
        // for(int i = 0; i < cart.size(); i++) {
        //  total += cart.get(i).getActualPrice(); }

        for (GroceryProduct groceryProduct : cart) {
            total += groceryProduct.getActualPrice();
        }
        System.out.print("The total cost = " + total);
    }
}