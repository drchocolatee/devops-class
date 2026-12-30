FROM eclipse-temurin:17-jre

LABEL maintainer="Chi DevOps Academy"
LABEL description="Chi DevOps Academy Java application"

WORKDIR /app

COPY --chown=10001:10001 cicd-artifacts/devops-academy-1.0.0.jar devops-academy-1.0.0.jar

USER 10001:10001

EXPOSE 8085

ENTRYPOINT ["java", "-jar", "/app/devops-academy-1.0.0.jar"]