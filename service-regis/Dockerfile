FROM openjdk:23

ADD target/serviceregis.jar serviceregis.jar
EXPOSE 8761

ENTRYPOINT [ "java","-jar","serviceregis.jar" ]