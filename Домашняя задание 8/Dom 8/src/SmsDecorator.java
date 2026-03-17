class SmsDecorator extends NotifierDecorator {
    public SmsDecorator(INotifier notifier) {
        super(notifier);
    }

    @Override
    public String send() {
        return super.send() + "\n-> SMS sent";
    }
}