class CryptoAdapter implements PaymentSystem {
    private CryptoService service = new CryptoService();

    @Override
    public void pay(double amount) {
        service.transfer(amount);
    }

    @Override
    public String status() {
        return service.info();
    }
}