package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class MailServiceTarea implements Runnable {

   @Inject
    private MailService ms;

    private Mail mail;

    @Override
    public void run() {
        this.ms.guardar(this.mail);
    }

    public void setMail(Mail mail) {
        this.mail = mail;
    }


}
