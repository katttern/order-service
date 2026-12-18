package ua.edu.ucu.apps.orders.mail;

/** Birthday letter: the subject contains "birthday", the body starts with the greeting. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\nHappy birthday! The flower shop wishes you a wonderful day full of flowers.";
        return new Mail(client.getEmail(), "Happy birthday from the flower shop!", body);
    }
}
