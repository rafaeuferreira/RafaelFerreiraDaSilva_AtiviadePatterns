package factory_method;

public class NotificationService {
    private final NotificationFactory factory;

    public NotificationService(NotificationFactory factory) {
        this.factory = factory;
    }

    public void enviarNotificacao(String mensagem) {
        Notification notificacao = factory.createNotification();
        notificacao.send(mensagem);
    }
}
