
package bank;

import java.util.*;

public class BankQueue {

    // Normal customer queue
    Queue<Customer> normalQueue = new LinkedList<>();

    // Priority customer queue
    PriorityQueue<Customer> priorityQueue =
        new PriorityQueue<>(
            Comparator.comparingInt(Customer::getPriority)
            .thenComparingLong(Customer::getArrivalOrder)
        );

    // Served customer history
    LinkedList<Customer> servedList = new LinkedList<>();

    // Search customers using token number
    HashMap<Integer, Customer> customerMap = new HashMap<>();

    // Token manager
    TokenManager tm = new TokenManager();

    // Three bank counters
    ArrayList<BankCounter> counters = new ArrayList<>();

    // Constructor
    public BankQueue() {

        for (int i = 1; i <= 3; i++) {
            counters.add(new BankCounter(i));
        }
    }

    // Generate new customer token
    public void addCustomer(String name, int age,
            String phone, String service, boolean disability) {

        int token = tm.generateToken();
        long arrival = tm.generateArrivalOrder();

        String category;
        int priority;

        if (disability) {
            category = "Person with Disability";
            priority = 1;
        }
        else if (age >= 60) {
            category = "Senior Citizen";
            priority = 2;
        }
        else {
            category = "Normal";
            priority = 3;
        }

        Customer c = new Customer(
            token, name, age, phone, category,
            service, priority, arrival
        );

        // Insert into appropriate queue
        if (priority == 3) {
            normalQueue.add(c);
        } else {
            priorityQueue.add(c);
        }

        // Store customer for searching
        customerMap.put(token, c);

        System.out.println("\nToken Generated Successfully!");
        System.out.println("--------------------------------");
        c.display();
        System.out.println("--------------------------------");
    }

    // Display priority customers
    public void displayPriorityQueue() {

        if (priorityQueue.isEmpty()) {
            System.out.println("No Priority Customers Waiting!");
            return;
        }

        System.out.println("\n--- PRIORITY CUSTOMER QUEUE ---");

        // Copy queue so original queue is not changed
        PriorityQueue<Customer> temp =
            new PriorityQueue<>(priorityQueue);

        while (!temp.isEmpty()) {
            temp.poll().display();
        }
    }

    // Display normal customers
    public void displayNormalQueue() {

        if (normalQueue.isEmpty()) {
            System.out.println("No Normal Customers Waiting!");
            return;
        }

        System.out.println("\n--- NORMAL CUSTOMER QUEUE ---");

        for (Customer c : normalQueue) {
            c.display();
        }
    }

    // Display all waiting customers
    public void displayAllWaiting() {

        System.out.println("\n--- ALL WAITING CUSTOMERS ---");

        if (priorityQueue.isEmpty() && normalQueue.isEmpty()) {
            System.out.println("No Customers Waiting!");
            return;
        }

        displayPriorityQueue();
        displayNormalQueue();
    }

    // Find an available bank counter
    public BankCounter findAvailableCounter() {

        for (BankCounter counter : counters) {

            if (counter.isAvailable()) {
                return counter;
            }
        }

        return null;
    }

    // Serve next customer
    public void serveCustomer() {

        BankCounter counter = findAvailableCounter();

        if (counter == null) {
            System.out.println("All Bank Counters Are Busy!");
            return;
        }

        Customer c = null;

        // Priority customers served first
        if (!priorityQueue.isEmpty()) {
            c = priorityQueue.poll();
        }

        // If priority queue is empty, serve normal customer
        else if (!normalQueue.isEmpty()) {
            c = normalQueue.poll();
        }

        if (c == null) {
            System.out.println("No Customers Waiting!");
            return;
        }

        counter.assignCustomer(c);

        System.out.println("\nCustomer Assigned Successfully!");
        System.out.println("Counter Number: " + counter.counterNumber);
        c.display();
    }

    // Complete customer service
    public void completeService(int counterNumber) {

        if (counterNumber < 1 || counterNumber > counters.size()) {
            System.out.println("Invalid Counter Number!");
            return;
        }

        BankCounter counter = counters.get(counterNumber - 1);

        if (counter.isAvailable()) {
            System.out.println("Counter is Already Available!");
            return;
        }

        Customer c = counter.getCurrentCustomer();

        counter.completeService();

        servedList.add(c);

        System.out.println("\nService Completed Successfully!");
        System.out.println("Customer Details:");
        c.display();

        System.out.println("Counter " + counterNumber + " is now Available.");
    }

    // Search customer by token
    public void searchCustomer(int token) {

        Customer c = customerMap.get(token);

        if (c == null) {
            System.out.println("Customer Not Found!");
        }
        else {
            System.out.println("\n--- CUSTOMER DETAILS ---");
            c.display();
        }
    }

    // Display served customers
    public void displayServedCustomers() {

        if (servedList.isEmpty()) {
            System.out.println("No Customers Served Yet!");
            return;
        }

        System.out.println("\n--- SERVED CUSTOMERS ---");

        for (Customer c : servedList) {
            c.display();
        }
    }

    // Display counter status
    public void displayCounters() {

        System.out.println("\n--- BANK COUNTER STATUS ---");

        for (BankCounter counter : counters) {
            counter.displayCounter();
        }
    }

    // Daily report
    public void displayReport() {

        int total = customerMap.size();
        int waiting = priorityQueue.size() + normalQueue.size();
        int served = servedList.size();

        int inService = total - waiting - served;

        System.out.println("\n========== DAILY REPORT ==========");

        System.out.println("Total Customers : " + total);
        System.out.println("Waiting         : " + waiting);
        System.out.println("In Service      : " + inService);
        System.out.println("Served          : " + served);

        System.out.println("Priority Waiting: " + priorityQueue.size());
        System.out.println("Normal Waiting  : " + normalQueue.size());

        System.out.println("==================================");
    }
}
