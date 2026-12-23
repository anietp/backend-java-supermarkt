import supermarket.Customer;
import supermarket.Product;
import supermarket.SuperMarket;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Product bread = new Product("bread", 1.50, 15);
        Product fruit = new Product("fruit", 0.50, 100);
        Product cheese = new Product("cheese", 5.20, 10);
        Product toiletPaper = new Product("toiletPaper", 7.00, 80);


        SuperMarket superMarket = new SuperMarket(bread, fruit, cheese, toiletPaper);
        Customer customer = new Customer("John Doe");
        Scanner sc = new Scanner(System.in);

        System.out.println("Which product do you want to buy?");
        String productName = sc.nextLine();

        System.out.println("How many do you want to buy?");
        int amount = sc.nextInt();

        customer.goToSuperMarket(superMarket);
        customer.buyItem(productName, amount);

    }
}