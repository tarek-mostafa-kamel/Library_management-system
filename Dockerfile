
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY *.java ./
RUN mkdir -p out && javac -d out *.java
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/out/ /app/

ENTRYPOINT ["java", "Main"]
