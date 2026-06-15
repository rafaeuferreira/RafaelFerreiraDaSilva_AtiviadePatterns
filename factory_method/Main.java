package factory_method;

public class Main {
    public static void main(String[] args) {
        String mensagem = "Bem-vindo ao sistema!";

        NotificationService servicoEmail = new NotificationService(new EmailNotificationFactory());
        servicoEmail.enviarNotificacao(mensagem);

        NotificationService servicoSMS = new NotificationService(new SMSNotificationFactory());
        servicoSMS.enviarNotificacao(mensagem);

        NotificationService servicoPush = new NotificationService(new PushNotificationFactory());
        servicoPush.enviarNotificacao(mensagem);
    }
}
