import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the item price: $");
        double itemprice;
        double shippingCost;

        itemprice = input.nextDouble();

        if (itemprice >= 100) {
            shippingCost = 0.0;
        } else {
            shippingCost = itemprice * 0.02;
        }

        double totalprice = itemprice + shippingCost;

        System.out.println("The shipping cost is $" + shippingCost);
        System.out.printf("The total price is: $", totalprice);
    }

}