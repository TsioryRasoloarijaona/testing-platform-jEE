package com.tsix.apirest.service;

import jakarta.mail.*;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class MailService {
    private final String email = System.getenv("MAIL_USER") ;
    public MailService(){}
    Properties properties = new Properties();
    {
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
    }

    Session session = Session.getInstance(properties, new Authenticator() {
        protected PasswordAuthentication getPasswordAuthentication() {
            String password = System.getenv("MAIL_PWD");
            return new PasswordAuthentication(email, password);
        }
    });

    public String sendMail(String subject, String body , String recipient) throws MessagingException {
        Message message = new MimeMessage(session) ;
        message.setFrom(new InternetAddress(email));
        message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(recipient)
        );
        message.setSubject(subject);
        message.setText(body);
        Transport.send(message);
        return "Email sent successfully to"+recipient;
    }

    public static void main(String[] args) throws MessagingException {
        MailService mailService = new MailService() ;
        System.out.println(mailService.sendMail("test it", "this is from jee", "hei.tsiory@gmail.com"));
    }

}
