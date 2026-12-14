package com.example.maven_bill;



public class App {

    public double calculateBill(int units) {

        if (units < 0) {
            throw new IllegalArgumentException("Units cannot be negative");
        }

        double bill = 0;

        if (units <= 100) {
            bill = units * 2;
        } 
        else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        } 
        else {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }

        return bill + 50;
    }

    public String generateBill(String customerId, String customerName, int units) {

        double totalBill = calculateBill(units);

        return "Electricity Bill\n"
                + "Customer ID: " + customerId + "\n"
                + "Customer Name: " + customerName + "\n"
                + "Units Consumed: " + units + "\n"
                + "Total Bill: Rs. " + totalBill;
    }

    public static void main(String[] args) {

        App app = new App();

        String customerId = "C101";
        String customerName = "Rahul";
        int units = 150;

        System.out.println(
                app.generateBill(customerId, customerName, units)
        );
    }
}
