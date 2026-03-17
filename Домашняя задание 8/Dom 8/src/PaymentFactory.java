class PaymentFactory {
    public static PaymentSystem getPayment(String type) {
        switch (type) {
            case "internal":
                return new InternalPayment();
            case "paypal":
                return new PayPalAdapter();
            case "stripe":
                return new StripeAdapter();
            case "crypto":
                return new CryptoAdapter();
            default:
                throw new IllegalArgumentException("Unknown payment type");
        }
    }
}