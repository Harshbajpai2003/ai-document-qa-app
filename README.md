# AI Document QA Application 🚀

A full-stack AI-powered document question answering application built using **Spring Boot**, **React**, **PostgreSQL**, and **OpenAI integration**. This project allows users to upload documents, generate AI summaries, and ask intelligent questions based on uploaded content.

---

## ✨ Features

* 🔐 JWT Authentication (Login & Registration)
* 📄 Document Upload System
* 🤖 AI-Powered Document Summary
* 💬 AI Chat/Q&A from Uploaded Documents
* 🗂 PostgreSQL Database Integration
* ⚡ React + Vite Frontend
* ☕ Spring Boot Backend
* 🐳 Docker Compose Support
* 🔄 GitHub Actions CI/CD Workflow

---

## 🛠️ Tech Stack

### Frontend

* React
* Vite
* Tailwind CSS
* Axios
* React Router DOM

### Backend

* Spring Boot
* Java 21
* Maven
* Spring Security
* JWT Authentication

### Database

* PostgreSQL

### DevOps & Tools

* Docker
* GitHub Actions
* Git
* VS Code

---

## 📁 Project Structure

```bash
ai-document-qa-app/
│
├── frontend/          # React Frontend
├── backend/           # Spring Boot Backend
├── docker-compose.yml
└── .github/workflows/
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/Harshbajpai2003/ai-document-qa-app.git
```

---

### 2️⃣ Backend Setup

```bash
cd backend
mvn clean install -DskipTests
mvn spring-boot:run -DskipTests
```

Backend runs on:

```bash
http://localhost:8080
```

---

### 3️⃣ Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on:

```bash
http://localhost:5173
```

---

## 🔑 Environment Variables

Inside:

```bash
backend/src/main/resources/application.properties
```

Add:

```properties
openai.api-key=YOUR_OPENAI_API_KEY
```

---

## 🐳 Docker Setup

Run entire project using Docker:

```bash
docker compose up --build
```

---

## 📌 Future Improvements

* Real OpenAI API Integration
* PDF Parsing
* Vector Database Support
* Semantic Search
* Role-Based Access
* Cloud Deployment

---

## 👨‍💻 Author

Harsh Bajpai

GitHub:
https://github.com/Harshbajpai2003
