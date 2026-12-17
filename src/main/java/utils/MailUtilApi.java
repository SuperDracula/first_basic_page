package utils;

import java.net.URI;
import java.net.http.*;

public class MailUtilApi {
    public static void sendMail(String to, String subject, String body) throws Exception {
        String apiKey = System.getenv("BREVO_API_KEY");
        String from = System.getenv("MAIL_USER");

        String json = String.format(
                "{\"sender\":{\"email\":\"%s\"},\"to\":[{\"email\":\"%s\"}],\"subject\":\"%s\",\"textContent\":\"%s\"}",
                from, to, subject, body.replace("\n", "\\n").replace("\"", "\\\"")
        );

        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("https://api.brevo.com/v3/smtp/email"))
                .header("api-key", apiKey)
                .header("content-type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpClient.newHttpClient().send(req, HttpResponse.BodyHandlers.discarding());
    }
}
