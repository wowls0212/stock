# 1단계: 빌드 전용 이미지 (Java 17 환경에서 빌드 수행)
FROM gradle:7.6-jdk17 AS build
WORKDIR /app
COPY . .
# 실행 권한 부여 및 빌드 진행
RUN chmod +x ./gradlew
RUN ./gradlew bootJar --no-daemon

# 2단계: 실행 전용 이미지 (가벼운 Alpine 이미지 사용)
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
# 1단계에서 빌드된 jar 파일만 가져오기
COPY --from=build /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=docker", "-jar", "app.jar"]