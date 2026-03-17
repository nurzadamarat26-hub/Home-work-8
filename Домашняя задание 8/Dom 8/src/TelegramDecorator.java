class TelegramDecorator extends NotifierDecorator {
    public TelegramDecorator(INotifier notifier) {
        super(notifier);
    }

    @Override
    public String send() {
        return super.send() + "\n-> Telegram message sent";
    }
}