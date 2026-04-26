# 🚀 Java Reverse Proxy with UI

A simple yet powerful **Reverse Proxy Server built using Spring Boot**, with a dynamic UI to route API requests to different backend services.

---

## 📌 Features

* 🔁 Dynamic Reverse Proxy (change backend at runtime)
* 🌐 Supports multiple APIs (JSONPlaceholder, DummyJSON, GitHub)
* 🎯 Smart UI with dropdown API selection
* ⚡ Automatic endpoint switching
* 📦 Lightweight & beginner-friendly
* 🔧 Built using Spring Boot + Java

---

## 🧠 How It Works

```
Client (Browser)
        ↓
Spring Boot Proxy (Your App)
        ↓
Target API (External Server)
        ↓
Response returned to Client
```

---

## 🏗️ Project Structure

```
src/
 └── main/
     ├── java/com/example/demo/
     │     ├── ProxyApplication.java
     │     ├── ProxyController.java
     │     ├── ProxyService.java
     │     └── HomeController.java
     │
     └── resources/
           ├── static/
           │     └── index.html
           └── application.properties
```

---

## ⚙️ Tech Stack

* Java 17+
* Spring Boot
* REST APIs
* HTML + JavaScript

---

## 🚀 Getting Started

### 1️⃣ Clone the repository

```bash
git clone https://github.com/appu86/java-reverse-proxy.git
cd java-reverse-proxy
```

---

### 2️⃣ Run the application

```bash
./mvnw spring-boot:run
```

(Windows)

```bash
mvnw.cmd spring-boot:run
```

---

### 3️⃣ Open in browser

```
http://localhost:8080
```

---

## 🧪 Usage

### Step 1: Select API from dropdown

* JSONPlaceholder
* DummyJSON
* GitHub

### Step 2: Click **Set Target**

### Step 3: Click **Call API**

👉 Response will be displayed in UI

---

## 🌐 Example APIs

| API             | Base URL                             | Example Endpoint |
| --------------- | ------------------------------------ | ---------------- |
| JSONPlaceholder | https://jsonplaceholder.typicode.com | /posts           |
| DummyJSON       | https://dummyjson.com                | /products        |
| GitHub API      | https://api.github.com               | /users/octocat   |

---

## 🔥 Key Concept

The proxy dynamically forwards requests using:

```java
String path = request.getRequestURI().replace("/api", "");
String url = targetUrl + path;
```

---

## 📸 Screenshots

<img width="1431" height="866" alt="image" src="https://github.com/user-attachments/assets/ba693129-367e-4c0f-95c3-17c0f0db3fb9" />


---

## 🎯 Future Improvements

* 🔐 Authentication support
* 📊 Logging & monitoring
* ⚖️ Load balancing
* 🧠 Rate limiting
* 🌍 Deployment (AWS / Render)

---

## 🤝 Contributing

Feel free to fork and improve the project!

---

## 📜 License

This project is open-source and available under the MIT License.

---

## 👨‍💻 Author

**Appu B**

* GitHub: https://github.com/appu86
* LinkedIn: (https://www.linkedin.com/in/appu-b-646216269/)

---

⭐ If you like this project, give it a star!
