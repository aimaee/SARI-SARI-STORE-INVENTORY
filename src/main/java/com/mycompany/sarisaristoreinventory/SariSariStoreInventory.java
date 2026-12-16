/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sarisaristoreinventory;
import java.util.ArrayList;
import java.util.Scanner;

class Product {

    String name;
    double price;
    int stock;

    Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}
/**
 *
 * @author benan
 */
public class SariSariStoreInventory {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product("Coke", 15.00, 10));
        list.add(new Product("Skyflakes", 8.00, 3));

        
    }
}
