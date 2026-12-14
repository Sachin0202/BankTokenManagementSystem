
package bank;

public class BankCounter {

    int counterNumber;
    Customer currentCustomer;

    public BankCounter(int counterNumber) {
        this.counterNumber = counterNumber;
        currentCustomer = null;
    }

    public boolean isAvailable() {
        return currentCustomer == null;
    }

    public void assignCustomer(Customer c) {
        currentCustomer = c;
        currentCustomer.setStatus("In Service");
    }

    public void completeService() {
        currentCustomer.setStatus("Served");
        currentCustomer = null;
    }

    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    public void displayCounter() {

        System.out.print("Counter " + counterNumber + ": ");

        if (currentCustomer == null) {
            System.out.println("Available");
        } else {
            System.out.println(
                "Serving Token " +
                currentCustomer.getTokenNumber() +
                " - " + currentCustomer.getName()
            );
        }
    }
}
