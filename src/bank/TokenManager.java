
package bank;

public class TokenManager {

    int tokenNumber = 100;
    long arrivalOrder = 0;

    public int generateToken() {
        tokenNumber++;
        return tokenNumber;
    }

    public long generateArrivalOrder() {
        arrivalOrder++;
        return arrivalOrder;
    }
}
