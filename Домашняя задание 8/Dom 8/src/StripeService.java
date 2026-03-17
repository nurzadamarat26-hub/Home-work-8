class StripeService {
    public void sendMoney(double money) {
        System.out.println("Stripe paid: " + money);
    }

    public String getStatus() {
        return "Stripe OK";
    }
}