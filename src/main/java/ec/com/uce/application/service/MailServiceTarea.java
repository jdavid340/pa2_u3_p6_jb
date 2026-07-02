package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;

public class MailServiceTarea implements Runnable {

   // @Inject
    private MailService ms;

    private Mail mail;

    public MailServiceTarea(Mail mail, MailService ms) {
        this.mail = mail;
        this.ms=ms;
    }

    @Override
    public void run() {
        this.ms.guardar(this.mail);
    }

}
