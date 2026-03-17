class PayPalService {
    public void makePayment(double value) {
        System.out.println("PayPal paid: " + value);
    }

    public String check() {
        return "PayPal OK";
    }
}