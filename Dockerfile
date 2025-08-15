# 阶段 1：编译构建（使用 Maven + Java 21 镜像）
FROM maven:3.9.8-openjdk-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests  # 生成 Jar 包

# 阶段 2：运行环境（轻量 Java 21 镜像）
FROM bellsoft/liberica-openjdk21:jdk-21-slim
WORKDIR /app
# 复制 Jar 包（替换为 target/ 中的实际名称！）
COPY --from=build /app/target/E_onboarding-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8888
ENTRYPOINT ["java", "-jar", "app.jar"]