
package edu.haramaya.cosc3053.day08;

public class PaymentGatewayDemo {

    // 1. Create the Payable interface
    public interface Payable {

        boolean processPayment(double amount);

        String getReceipt();

        // Default method
        default void logTrace(double amount) {
            System.out.println(
                "[AUDIT] Processing payment: $" + amount
            );
        }
    }

    // 2. Create the abstract class
    public static abstract class AbstractGateway implements Payable {

        private final String merchantId;

        public AbstractGateway(String merchantId) {
            this.merchantId = merchantId;
        }

        public String getMerchantId() {
            return merchantId;
        }

        public abstract double calculateFee(double amount);
    }

    // 3. Implement CreditCardGateway
    public static class CreditCardGateway extends AbstractGateway {

        private String receipt;

        public CreditCardGateway(String merchantId) {
            super(merchantId);
        }

        // Calculate 2.5% payment fee
        @Override
        public double calculateFee(double amount) {
            return amount * 0.025;
        }

        // Process the payment
        @Override
        public boolean processPayment(double amount) {

            if (amount <= 0) {
                receipt = "Payment failed: Invalid amount";
                return false;
            }

            logTrace(amount);

            double fee = calculateFee(amount);
            double total = amount + fee;

            receipt = "Merchant: " + getMerchantId()
                    + "\nPayment: $" + amount
                    + "\nFee: $" + fee
                    + "\nTotal: $" + total;

            return true;
        }

        // Return the receipt
        @Override
        public String getReceipt() {
            return receipt;
        }
    }

    // 4. Main method
    public static void main(String[] args) {

        System.out.println(
            "Day 08 Interfaces & Abstract Classes Challenge"
        );
    }s
}
