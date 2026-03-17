class EncryptionDecorator extends NotifierDecorator {
    public EncryptionDecorator(INotifier notifier) {
        super(notifier);
    }

    @Override
    public String send() {
        return "[Encrypted]\n" + super.send();
    }
}