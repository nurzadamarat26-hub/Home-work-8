class EmailDecorator extends NotifierDecorator {
    public EmailDecorator(INotifier notifier) {
        super(notifier);
    }

    @Override
    public String send() {
        return super.send() + "\n-> Email sent";
    }
}