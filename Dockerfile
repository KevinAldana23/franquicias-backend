# Multi-stage build optimizado para producción - Franquicias Backend
# Arquitecto Backend Senior - Java 17 + Spring Boot 3.2.5 + WebFlux

# Etapa 1: Construcción con Maven
FROM maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copiar pom.xml primero para cache de dependencias
COPY pom.xml .

# Descargar dependencias (cache optimizado)
RUN mvn dependency:go-offline -B || true

# Copiar código fuente
COPY src ./src

# Construir aplicación para producción
RUN mvn clean package -DskipTests

# Etapa 2: Runtime optimizado
FROM eclipse-temurin:17-jre-alpine

# Usuario no root para seguridad
RUN addgroup -g 1001 spring && adduser -u 1001 -G spring -s /bin/sh -D spring

USER spring:spring

WORKDIR /app

# Copiar JAR desde etapa de construcción
COPY --from=builder /app/target/*.jar app.jar

# Exponer puerto para la aplicación
EXPOSE 8080

# Health check para Kubernetes/Docker
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/api/franquicias/test || exit 1

# Variables de entorno por defecto
ENV JAVA_OPTS="-Xmx512m -Xms256m -XX:+UseG1GC -XX:+UseContainerSupport"
ENV SPRING_PROFILES_ACTIVE=prod

# Ejecutar aplicación con optimizaciones de JVM
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
