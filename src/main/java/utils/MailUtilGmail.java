package utils;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class MailUtilGmail {

    public static void sendMail(String to, String from,
                                String subject, String body, boolean bodyIsHTML)
            throws MessagingException {

        // 1 - Cấu hình SMTP Brevo cổng 2525 (không bị Render chặn)
        Properties props = new Properties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.host", "smtp-relay.brevo.com");
        props.put("mail.smtp.port", 2525);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.quitwait", "false");
        Session session = Session.getInstance(props);
        session.setDebug(true);

        // 2 - Tạo nội dung email
        Message message = new MimeMessage(session);
        message.setSubject(subject);
        if (bodyIsHTML) {
            message.setContent(body, "text/html; charset=UTF-8");
        } else {
            message.setText(body);
        }

        // 3 - Thiết lập người gửi và người nhận
        Address fromAddress = new InternetAddress(from);
        Address toAddress = new InternetAddress(to);
        message.setFrom(fromAddress);
        message.setRecipient(Message.RecipientType.TO, toAddress);

        // 4 - Kết nối và gửi mail qua biến môi trường trên Render
        String smtpUser = System.getenv("BREVO_SMTP_USER");
        String smtpKey = System.getenv("BREVO_SMTP_KEY");

        Transport transport = session.getTransport();
        transport.connect("smtp-relay.brevo.com", smtpUser, smtpKey);
        transport.sendMessage(message, message.getAllRecipients());
        transport.close();
    }
}