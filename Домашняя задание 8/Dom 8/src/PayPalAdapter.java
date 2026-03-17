class PayPalAdapter implements PaymentSystem {
    private PayPalService service = new PayPalService();

    @Override
    public void pay(double amount) {
        service.makePayment(amount);
    }

    @Override
    public String status() {
        return service.check();
    }
}