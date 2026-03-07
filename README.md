RUN PRODUCT INVENTORY SYSTEM PROJECT

METHOD 1: RUN USING STS (SPRING TOOL SUITE)

Open STS / Eclipse

In Project Explorer locate your project
ProductInventorySystem

Right-click the project

Click
Run As → Spring Boot App

If the project runs successfully, the console will show:

Started ProductInventorySystemApplication
Tomcat started on port(s): 8080

Now open browser or Postman and test:

http://localhost:8080/products

METHOD 2: RUN USING COMMAND LINE (MAVEN)

Open Command Prompt or Terminal.

Go to the project directory where pom.xml exists.

Example:

cd ProductInventorySystem

Run the application:

mvnw spring-boot:run

For Linux or Mac:

./mvnw spring-boot:run

METHOD 3: RUN USING JAR FILE

Step 1: Build the project

mvnw clean package

This will create a jar file inside the target folder.

Example:

target/ProductInventorySystem-0.0.1-SNAPSHOT.jar

Step 2: Run the jar file

java -jar target/ProductInventorySystem-0.0.1-SNAPSHOT.jar

TEST THE APPLICATION

GET all products

GET http://localhost:8080/products

Add product

POST http://localhost:8080/products

Request body (JSON)

{
"name": "Laptop",
"category": "Electronics",
"totalStock": 50,
"availableStock": 50
}

CHECK DATABASE (H2)

Open browser

http://localhost:8080/h2-console

JDBC URL:

jdbc:h2:mem:testdb

Click Connect

Run query:

SELECT * FROM PRODUCT;

COMMON ERRORS AND FIXES

Port already in use
Change port in application.properties

server.port=9090

Java version error
Set Java version in pom.xml

<java.version>17</java.version>

Project build issues
Run

mvnw clean install

TIP

Always run clean build before starting the project

mvnw clean
