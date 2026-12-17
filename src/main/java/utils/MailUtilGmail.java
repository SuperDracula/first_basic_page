package utils;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class MailUtilGmail {

    public static void sendMail(String to, String from,
                                String subject, String body, boolean bodyIsHTML)
            throws MessagingException {
        String mailUser = System.getenv("MAIL_USER");
        String mailPass = System.getenv("MAIL_PASSWORD");

        // 1 - get a mail session
        Properties props = new Properties();
        props.put("mail.transport.protocol", "smtps");
        props.put("mail.smtps.host", "smtp.gmail.com");
        props.put("mail.smtps.port", 465);
        props.put("mail.smtps.auth", "true");
        props.put("mail.smtps.quitwait", "false");
        props.put("mail.smtp.ssl.enable", "true");
        props.put("mail.debug.auth", "true");

        Session session = Session.getDefaultInstance(props);
        session.setDebug(true);
        // 2 - create a message
        MimeMessage message = new MimeMessage(session);
        message.setSubject(subject, "UTF-8");

        if (bodyIsHTML) {
            message.setContent(body, "text/html; charset=UTF-8");
        } else {
            message.setText(body, "UTF-8");
        }
        // 3 - address the message
        Address fromAddress = new InternetAddress(from);
        Address toAddress = new InternetAddress(to);
        message.setFrom(fromAddress);
        message.setRecipient(Message.RecipientType.TO, toAddress);

        // 4 - send the message
        Transport transport = session.getTransport();
        transport.connect(mailUser, mailPass);
        transport.sendMessage(message, message.getAllRecipients());
        transport.close();
    }
}
