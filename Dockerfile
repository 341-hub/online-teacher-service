# 使用 Eclipse Temurin JRE 21 Alpine 版
FROM eclipse-temurin:21-jre-alpine

# 设置工作目录
WORKDIR /app

# 复制 JAR 文件（注意文件名与 Maven 打包生成的一致）
COPY target/${project.build.finalName}.jar app.jar

# 暴露应用端口（与 docker-maven-plugin 中映射的端口一致）
EXPOSE 10700

# 启动命令，通过环境变量传入 JVM 参数和 Spring 参数
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar $SPRING_ARGS"]