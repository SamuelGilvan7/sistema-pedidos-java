package main;

import entities.*;

import javax.xml.crypto.Data;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter cliente data:");
        System.out.print("Name:");
        String name = sc.nextLine();

        System.out.print("Email:");
        String email = sc.nextLine();

        System.out.print("Date:");
        String data = sc.nextLine();
        //Aqui nós vamos iniciar a Classe cliente
        Client client = new Client(email,sdf.parse(data),name);
        System.out.print("");

        //Aqui iniciamos a classe Order
        System.out.println("Enter order data:");
        System.out.print("Status:");
        OrderStatus status = OrderStatus.valueOf(sc.nextLine());
        Order order = new Order(new Date(),status,client);

        System.out.print("How many items to this order?");
        int amount = sc.nextInt();
        for(int i=0; i<amount; i++) {
            System.out.println("Enter #"+ (i+1) + " data:");
            System.out.print("Product name:");
            sc.nextLine();
            String namePrdocut = sc.nextLine();
            System.out.print("Product price:");
            Double priceProduct = sc.nextDouble();
            System.out.print("Quantity:");
            Integer quantity = sc.nextInt();

            //Aqui iniciamos a classe Product
            Product product = new Product(namePrdocut,priceProduct);

            OrderItem orderItem = new OrderItem(quantity,priceProduct,product);

            order.additem(orderItem);
        }
        System.out.println();
        System.out.println(order);



        sc.close();

    }
}
