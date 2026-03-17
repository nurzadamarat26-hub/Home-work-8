public class Main {
    public static void main(String[] args) {


        System.out.println("=== NOTIFICATION SYSTEM ===");

        INotifier notifier = new BasicNotifier();


        notifier = new EmailDecorator(notifier);
        notifier = new SmsDecorator(notifier);
        notifier = new TelegramDecorator(notifier);
        notifier = new EncryptionDecorator(notifier);

        System.out.println(notifier.send());



        System.out.println("\n=== PAYMENT SYSTEM ===");

        PaymentSystem payment;

        payment = PaymentFactory.getPayment("internal");
        payment.pay(100);
        System.out.println(payment.status());

        payment = PaymentFactory.getPayment("paypal");
        payment.pay(200);
        System.out.println(payment.status());

        payment = PaymentFactory.getPayment("stripe");
        payment.pay(300);
        System.out.println(payment.status());

        payment = PaymentFactory.getPayment("crypto");
        payment.pay(400);
        System.out.println(payment.status());
    }
}