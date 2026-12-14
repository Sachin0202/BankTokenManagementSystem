
package bank;

public class ReportManager {

    BankQueue bank;

    public ReportManager(BankQueue bank) {
        this.bank = bank;
    }

    public void showReport() {
        bank.displayReport();
    }
}
