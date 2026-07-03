public class Main {

    public static void main(String[] args) {

        PaymentAccount account = new PaymentAccount(1000    );

        try {
            System.out.println("Attempting to withdraw UGX 1500...");
            account.withdraw(1500);
            System.out.println("Withdrawal successful.");
        } catch (InsufficientFundsException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println();

        try {
            System.out.println("Attempting to withdraw UGX 500...");
            account.withdraw(500);
            System.out.println("Withdrawal successful.");
        } catch (InsufficientFundsException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}