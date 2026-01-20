# 📧 Email Reply Generator (Spring Boot + Gemini API)

## 📌 Problem Statement

Writing professional or context-appropriate email replies can be time-consuming, especially when dealing with multiple emails daily. Many users struggle to maintain the right tone (professional, casual, friendly, etc.) while replying quickly and effectively.

This project solves that problem by providing an **AI-powered Email Reply Generator** that automatically creates meaningful email replies based on:

* The original email content
* The desired tone of the reply

---

## 🎯 Project Objective

To build a **RESTful backend service** using **Spring Boot** that:

* Accepts an email message and tone as input
* Uses **Google Gemini API** to generate a relevant reply
* Returns a clean, ready-to-use email response

---

## 🛠️ Tech Stack

* **Java 21**
* **Spring Boot**
* **Spring Web / REST APIs**
* **WebClient (Reactive HTTP Client)**
* **Google Gemini Generative AI API**
* **Maven**
* **Postman (Testing)**
* **Render (Deployment)**
* **Git & GitHub (Version Control)**

---

## 📂 Project Directory Structure

```
email-writer-sb
│
├── src
│   └── main
│       ├── java
│       │   └── com.email.writer.app
│       │       ├── controller
│       │       │   └── EmailGeneratorController.java
│       │       ├── service
│       │       │   └── EmailService.java
│       │       ├── model
│       │       │   └── EmailRequest.java
│       │       └── EmailWriterSbApplication.java
│       │
│       └── resources
│           └── application.properties
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 🔁 API Flow

1. Client sends a **POST request** with email content and tone
2. Spring Boot controller receives the request
3. Service layer builds a prompt for Gemini
4. Gemini API generates an email reply
5. The reply is returned to the client as JSON

---

## 📬 API Endpoint

### Generate Email Reply

**POST** `/api/email/reply`

#### Request Body (JSON)

```json
{
  "emailContent": "How are you?",
  "tone": "casual"
}
```

#### Response (JSON)

```json
{
  "reply": "Hi! I'm doing well, thanks for asking. Hope you're doing great too!"
}
```

---

## 🔐 Environment Variables

For security, the Gemini API key is stored as an environment variable:

```
GEMINI_API_KEY=your_api_key_here
```

And injected in code using:

```java
@Value("${GEMINI_API_KEY}")
private String apiKey;
```

---

## 🚀 How to Run Locally

```bash
./mvnw clean spring-boot:run
```

App runs on:

```
http://localhost:8083
```

---

## ☁️ Deployment

The application is deployed on **Render** using:

* Build Command:

```bash
./mvnw clean package -DskipTests
```

* Start Command:

```bash
java -jar target/*.jar
```

---

## ✅ Key Features

* AI-generated email replies
* Supports multiple tones (professional, casual, friendly, etc.)
* Clean REST API design
* Secure API key handling
* Cloud deployed & scalable

---

## 🔚 Conclusion

This project demonstrates how **AI can be integrated into real-world backend applications** using Spring Boot. It highlights skills in:

* Backend API development
* AI API integration
* Secure configuration management
* Cloud deployment

This application can be extended further by adding:

* Frontend UI
* Authentication
* Email sending functionality
* Multiple language support
*Deployment

---
