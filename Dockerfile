FROM openjdk:17-jdk-slim

# 2️⃣ Set application JAR file name
#ARG JAR_FILE=target/*.jar

# 3️⃣ Copy the JAR file into the image
#COPY ${JAR_FILE} app.jar
COPY target/Student-0.0.1-SNAPSHOT.jar student_app.jar

# 4️⃣ Expose the application port (match your Spring Boot `server.port`)
EXPOSE 8080

# 5️⃣ Run the JAR file
ENTRYPOINT ["java", "-jar", "/student_app.jar"]
