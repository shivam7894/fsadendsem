# Payment HQL Spring Boot Project

Package: `com.klef.fsad.exam`  
Database: `fsadendexam`

## Classes

- `Payment.java` - Entity class
- `ClientDemo.java` - Demonstrates HQL operations and inserts records using persistent objects
- `PaymentService.java` - Service class using EntityManager and HQL
- `PaymentController.java` - REST API controller for Postman testing
- `PaymentHqlProjectApplication.java` - Main Spring Boot class

## MySQL Setup

Create database manually or let Spring Boot create it:

```sql
CREATE DATABASE fsadendexam;
```

Update username/password in:

```text
src/main/resources/application.properties
```

Default:

```properties
spring.datasource.username=root
spring.datasource.password=root
```

## Run Project

```bash
mvn spring-boot:run
```

## Postman APIs

### Insert Payment

Method: `POST`  
URL: `http://localhost:8080/api/payments`

Body JSON:

```json
{
  "id": 104,
  "name": "Vikram",
  "date": "2026-05-05",
  "status": "Success",
  "amount": 4500.0,
  "paymentMode": "UPI"
}
```

### Get All Payments

Method: `GET`  
URL: `http://localhost:8080/api/payments`

### Get Payment By ID

Method: `GET`  
URL: `http://localhost:8080/api/payments/101`

### Delete Payment By ID using HQL Named Parameter

Method: `DELETE`  
URL: `http://localhost:8080/api/payments/101`

## HQL Delete Query

```java
String hql = "delete from Payment p where p.id = :pid";
Query query = entityManager.createQuery(hql);
query.setParameter("pid", id);
query.executeUpdate();
```
