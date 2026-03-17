abstract class NotifierDecorator implements INotifier {
    protected INotifier notifier;

    public NotifierDecorator(INotifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public String send() {
        return notifier.send();
    }
}