class InternalPayment implements PaymentSystem {
    @Override
    public void pay(double amount) {
        System.out.println("Internal payment: " + amount);
    }

    @Override
    public String status() {
        return "Internal payment done";
    }
}