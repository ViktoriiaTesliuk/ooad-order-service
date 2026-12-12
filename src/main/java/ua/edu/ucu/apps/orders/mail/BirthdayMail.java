package ua.edu.ucu.apps.orders.mail;

/** TODO: see MailTest and the README for the subject and the text. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\nHappy birthday from Flower Store!";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
