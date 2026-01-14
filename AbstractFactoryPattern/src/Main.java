public class Main {
    public static void main(String[] args) {

        PaymentFactory bankTransferFactory = new BankTransferPaymentFactory();

        Payment bankTransferPayment = bankTransferFactory.createPayment();
        bankTransferPayment.processPayment();

    }
}