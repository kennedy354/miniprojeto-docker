FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY temp/src/App.java /app/App.java
RUN javac App.java
ENV PORT=8080
ENV SENSOR=Temp
EXPOSE 8080
CMD ["java", "App"]