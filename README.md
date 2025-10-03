# springboot-aws-lambda
AWS Lambda is a serverless computing service provided by Amazon to reduce the configuration of servers, OS .

AWS Lambda lets you run code without provisioning or managing servers—it scales automatically and only charges for the time your code is running

## Spring Cloud Function : 
https://www.youtube.com/watch?v=euLs1SbYKzE&t=807s


## Dependency (Required)

```javascript
		<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-function-adapter-aws</artifactId>
		</dependency>
		<dependency>
			<groupId>com.amazonaws</groupId>
			<artifactId>aws-lambda-java-events</artifactId>
			<version>3.16.1</version>
		</dependency>
		<dependency>
			<groupId>com.amazonaws</groupId>
			<artifactId>aws-lambda-java-core</artifactId>
			<version>1.4.0</version>
		</dependency>
```



## Plugins (It will helps to downstream your jar size)

```javascript
		<plugins>
			<plugin>
				<groupId>org.apache.maven.plugins</groupId>
				<artifactId>maven-deploy-plugin</artifactId>
				<configuration>
					<skip>true</skip>
				</configuration>
			</plugin>
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
				<dependencies>
					<dependency>
						<groupId>org.springframework.boot.experimental</groupId>
						<artifactId>spring-boot-thin-layout</artifactId>
						<version>1.0.31.RELEASE</version>
					</dependency>
				</dependencies>
			</plugin>
			<plugin>
				<groupId>org.apache.maven.plugins</groupId>
				<artifactId>maven-shade-plugin</artifactId>
				<version>3.6.1</version>
				<configuration>
					<createDependencyReducedPom>false</createDependencyReducedPom>
					<shadedArtifactAttached>true</shadedArtifactAttached>
					<shadedClassifierName>aws</shadedClassifierName>
				</configuration>
			</plugin>
		</plugins>
```

## AWS Lambda Handler Configuration

For Spring Cloud Function 4.x (Spring Boot 3.x), use the built-in `FunctionInvoker` as your Lambda handler:

**Handler:** `org.springframework.cloud.function.adapter.aws.FunctionInvoker::handleRequest`

This handler automatically routes requests to your function beans (e.g., `orders`, `findOrderByName`) based on:
- The `SPRING_CLOUD_FUNCTION_DEFINITION` environment variable in AWS Lambda
- Or AWS Lambda function configuration

### Example AWS Lambda Configuration:
- **Runtime:** Java 17
- **Handler:** `org.springframework.cloud.function.adapter.aws.FunctionInvoker::handleRequest`
- **Environment Variables:**
  - `SPRING_CLOUD_FUNCTION_DEFINITION=orders` (to invoke the `orders()` function)
  - `SPRING_CLOUD_FUNCTION_DEFINITION=findOrderByName` (to invoke the `findOrderByName()` function)

### Available Functions:
- `orders` - Returns all orders
- `findOrderByName` - Finds orders by name (input: String, output: List<Order>)

**Note:** The custom `OrderHandler` class is no longer needed in Spring Cloud Function 4.x as the framework provides `FunctionInvoker` out of the box.

