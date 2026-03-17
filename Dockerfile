FROM openjdk:25-ea-1-jdk-oracle
ADD target/EmployeeApplication.jar EmployeeApplication.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","EmployeeApplication.jar"]