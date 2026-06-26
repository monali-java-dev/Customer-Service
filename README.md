# Customer Service Using OpenFeign (Spring Boot Microservice)

## 📌 Project Overview

This project demonstrates **Inter-Service Communication** in a **Spring Boot Microservices** architecture using **Spring Cloud OpenFeign**.

The **Customer Service** acts as a Feign Client and communicates with the **Order Service** to retrieve order information. It combines customer details and order details into a single JSON response.

---

## 🚀 Features

* Spring Boot REST API
* OpenFeign Client Integration
* Microservice Communication
* Customer Details API
* Order Service Integration
* JSON Response
* RESTful Web Services

---

## 🛠 Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Cloud OpenFeign
* Maven
* Eclipse IDE
* Git
* GitHub

---

## 📂 Project Structure

```text
src
 └── main
      ├── java
      │     └── com.aadiandjava
      │            ├── rest
      │            │      └── CustomerRestController.java
      │            ├── OrderClient.java
      │            ├── Customer.java
      │            └── CustomerServiceApplication.java
      │
      └── resources
             └── application.properties
```

---

## 🔄 OpenFeign Communication Flow

```text
Client
   │
   ▼
Customer Service
   │
   │ OpenFeign Client
   ▼
Order Service
   │
   ▼
Order Details
   │
   ▼
Combined Customer + Order Response
```

---

## 📌 REST APIs

| Method | Endpoint          | Description                                 |
| ------ | ----------------- | ------------------------------------------- |
| GET    | `/customer/{id}`  | Get Customer Details with Order Information |
| GET    | `/customer2/{id}` | Get Customer Details Only                   |

---

## 📄 Sample Response

```json
{
  "Id": 101,
  "name": "Mona",
  "Address": "Pune",
  "mobileNo": 9511584,
  "Email": "monalipalve33@gmail.com",
  "Order": {
    "orderId": 1,
    "name": "Laptop",
    "price": 4500.67,
    "qty": 5
  }
}
```

---

## 📚 Concepts Covered

* Spring Boot
* REST API
* OpenFeign Client
* Microservices
* Service-to-Service Communication
* JSON Response
* PathVariable
* ResponseEntity

---

## 📦 Dependencies

* Spring Boot Starter Web
* Spring Cloud OpenFeign

---

## ▶️ How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Update Maven dependencies.
4. Start the **Order Service** on port **9090**.
5. Run the **Customer Service**.
6. Open Postman or Browser.
7. Call the following API:

```http
GET http://localhost:<customer-service-port>/customer/101
```

8. The Customer Service fetches order details from the Order Service using **OpenFeign** and returns a combined response.

---

## 👩‍💻 Author

**Monali Babasaheb Palve**
