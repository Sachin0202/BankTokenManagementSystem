
package bank;

public class Customer {

    int tokenNumber;
    String name;
    int age;
    String phone;
    String category;
    String serviceType;
    int priority;
    long arrivalOrder;
    String status;

    public Customer(int tokenNumber, String name, int age,
            String phone, String category, String serviceType,
            int priority, long arrivalOrder) {

        this.tokenNumber = tokenNumber;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.category = category;
        this.serviceType = serviceType;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
        this.status = "Waiting";
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public long getArrivalOrder() {
        return arrivalOrder;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void display() {
        System.out.println(
            "Token: " + tokenNumber +
            " | Name: " + name +
            " | Age: " + age +
            " | Category: " + category +
            " | Service: " + serviceType +
            " | Status: " + status
        );
    }
}
