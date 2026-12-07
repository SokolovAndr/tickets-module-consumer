# Этап 1: Сборка
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Сначала только pom.xml — для кэширования зависимостей
COPY pom.xml .
COPY tickets-module-consumer-db/pom.xml ./tickets-module-consumer-db/
COPY tickets-module-consumer-impl/pom.xml ./tickets-module-consumer-impl/
COPY tickets-module-consumer-app/pom.xml ./tickets-module-consumer-app/
COPY tickets-module-consumer-domain/pom.xml ./tickets-module-consumer-domain/

# Скачиваем зависимости (этот слой кэшируется, если pom.xml не менялись)
RUN mvn dependency:go-offline -B

# Копируем весь исходный код
COPY . .

# Собираем все модули
RUN mvn clean package -DskipTests

# Этап 2: Запуск
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Копируем только готовый fat JAR
COPY --from=build /app/tickets-module-consumer-app/target/tickets-module-consumer-app-0.0.1-SNAPSHOT.jar app.jar

# По умолчанию приложение запускается на порту 8080 (см. application.yml)
EXPOSE 8080

CMD ["java", "-jar", "app.jar"]