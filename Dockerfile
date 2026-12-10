# === STAGE 1: Build ứng dụng với Maven ===
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# === STAGE 2: Chạy ứng dụng với Tomcat 9 ===
FROM tomcat:9.0-jdk21-temurin
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy driver PostgreSQL vào thư mục lib của Tomcat (bắt buộc khi dùng context.xml / JNDI)
COPY --from=build /root/.m2/repository/org/postgresql/postgresql/*/*.jar /usr/local/tomcat/lib/

# Copy file WAR và đổi tên thành ROOT.war
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]