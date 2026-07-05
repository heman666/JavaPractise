package Model;

import java.util.ArrayList;

public class Receipt {
    private int ID;
    private Employee cashier;
    private ArrayList<Product> products;
    private double total;
    private String payment;
    private double paid;
    private double change;

    public Receipt() {
    }

    public Receipt(int ID, Employee cashier, ArrayList<Product> products, double total, String payment, double paid, double change) {
        this.ID = ID;
        this.cashier = cashier;
        this.products = products;
        this.total = total;
        this.payment = payment;
        this.paid = paid;
        this.change = change;
    }
}
