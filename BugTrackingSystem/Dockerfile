

FROM tomcat:11.0.14-jdk17-temurin-noble

ARG WAR_FILENAME

ENV CATALINA_OPTS="-Xms1024m -Xmx4096m -XX:MetaspaceSize=512m -XX:MaxMetaspaceSize=512m -Xss512k"

COPY $WAR_FILENAME /usr/local/tomcat/webapps/app.war

EXPOSE 8080
ENTRYPOINT ["catalina.sh", "run"]