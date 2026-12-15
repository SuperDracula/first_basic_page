package utils;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DBUtil {
    private static final EntityManagerFactory emf;

    static {
        Map<String, String> props = new HashMap<>();
        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        // Nếu chạy trên Render (có biến môi trường) thì ghi đè thông số trong persistence.xml
        if (dbUrl != null && !dbUrl.isBlank()) {
            props.put("javax.persistence.jdbc.url", dbUrl);
            props.put("javax.persistence.jdbc.user", dbUser);
            props.put("javax.persistence.jdbc.password", dbPassword);
        }

        emf = Persistence.createEntityManagerFactory("emailListPU", props);
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
