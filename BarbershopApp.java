/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author priya
 */

import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public class BarbershopApp {
    
    public static void main(String[] args) {

        // ========================
        // PART 1: Set (Customers)
        // ========================
        Set<String> customers = new HashSet<>();

        // Add customers
        customers.add("John");
        customers.add("Mike");
        customers.add("Sarah");
        customers.add("John"); // duplicate (won't be added)

        // Display customers
        System.out.println("Customers with appointments:");
        for (String customer : customers) {
            System.out.println(customer);
        }

        // Check if customer exists
        String checkName = "Mike";
        if (customers.contains(checkName)) {
            System.out.println(checkName + " has an appointment.");
        } else {
            System.out.println(checkName + " does NOT have an appointment.");
        }

        // Remove a customer
        customers.remove("Sarah");
        System.out.println("After removing Sarah:");
        System.out.println(customers);

        // ========================
        // PART 2: Map (Services)
        // ========================
        Map<String, Double> services = new HashMap<>();

        // Add services
        services.put("Haircut", 25.0);
        services.put("Shave", 15.0);
        services.put("Hair Wash", 10.0);

        // Display services
        System.out.println("\nServices and Prices:");
        for (String service : services.keySet()) {
            System.out.println(service + ": $" + services.get(service));
        }

        // Get price of a service
        String serviceName = "Haircut";
        if (services.containsKey(serviceName)) {
            System.out.println("Price of " + serviceName + ": $" + services.get(serviceName));
        } else {
            System.out.println("Service not found.");
        }
    }
}
