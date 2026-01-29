# 1단계: 빌드 (Gradle로 jar 파일 생성)
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
# 윈도우에서 만든 gradlew 파일 실행 권한 부여
RUN chmod +x ./gradlew
# 빌드 실행 (테스트 제외하고 빠르게)
RUN ./gradlew clean bootJar -x test

# 2단계: 실행 (최종 이미지 생성)
FROM eclipse-temurin:21-jre
WORKDIR /app

# 스프링 부트와 람다를 연결해주는 어댑터 역할을 합니다.
COPY --from=public.ecr.aws/awsguru/aws-lambda-adapter:0.8.4 /lambda-adapter /opt/extensions/lambda-adapter
COPY --from=build /app/build/libs/*.jar app.jar

# 기본 포트 설정 (스프링 부트 기본값 8080)
ENV PORT=8080

# 실행 명령어
CMD ["java", "-jar", "app.jar"]