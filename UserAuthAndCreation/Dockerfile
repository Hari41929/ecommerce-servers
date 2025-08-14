FROM openjdk:23

ADD target/userAuth.jar userAuth.jar

EXPOSE 8080

ENTRYPOINT [ "java" ,"-jar","userAuth.jar" ]