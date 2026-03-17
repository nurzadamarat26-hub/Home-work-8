class StripeAdapter implements PaymentSystem {
    private StripeService service = new StripeService();

    @Override
    public void pay(double amount) {
        service.sendMoney(amount);
    }

    @Override
    public String status() {
        return service.getStatus();
    }
}