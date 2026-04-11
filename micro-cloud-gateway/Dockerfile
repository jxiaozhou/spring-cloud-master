# 运行阶段基础镜像（使用 JDK 21 JRE）
FROM eclipse-temurin:22-jre-alpine

WORKDIR /app

# 假设本地已经通过 mvn package 打包，并将 JAR 文件放在与 Dockerfile 同级的 target/ 目录下
# 这里直接复制本地 JAR 到镜像中
COPY target/*.jar app.jar

# 设置时区和 JVM 参数（可根据需要调整）
ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms256m -Xmx512m"

# 暴露网关端口
EXPOSE 8080

# 启动应用
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]