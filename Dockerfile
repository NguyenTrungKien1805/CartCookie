# Giai đoạn 1: Build file .war bằng Maven & JDK 24
FROM maven:3.9-eclipse-temurin-24 AS build
WORKDIR /app

# Tải trước các dependency để tận dụng Docker layer cache
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy mã nguồn và đóng gói file .war
COPY src ./src
RUN mvn clean package -DskipTests

# Giai đoạn 2: Chạy ứng dụng trên Apache Tomcat 11
FROM tomcat:11.0-jdk25-temurin-noble

# Xóa các ứng dụng mặc định của Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*

# Đổi tên thành ROOT.war để truy cập trực tiếp tại /loadProducts (không cần /CartCookie)
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]