# ChatConnect — Real-Time Messaging Platform

ChatConnect is a real-time messaging application built using Java, Spring Boot, WebSocket (STOMP), and MySQL. It aims to provide secure communication, persistent messaging, real-time user interactions, and AI-powered conversational capabilities.

## 🚀 Features

### Implemented

- User registration and login
- JWT-based authentication
- BCrypt password hashing
- Role-based access control
- RESTful APIs
- Message persistence using MySQL
- WebSocket and STOMP configuration
- JWT authentication for WebSocket connections

### In Development

- Real-time private messaging
- User-specific message delivery
- WebSocket destination authorization
- Conversation history
- User search
- Online and offline status
- Last seen tracking
- Typing indicators
- Message delivery and read receipts
- Unread message counts

### Planned Features

- Group messaging
- File and media sharing
- Responsive chat interface
- Automated testing
- Docker-based deployment
- Cloud deployment

### 🤖 AI-Powered Features — Phase 2

- AI-generated smart replies
- Conversation summarization
- Message rewriting
- Language translation
- Retrieval-Augmented Generation (RAG)
- Semantic conversation search
- Context-aware AI chat assistant

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Backend | Spring Boot |
| Security | Spring Security, JWT, BCrypt |
| Real-Time Communication | WebSocket, STOMP |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Build Tool | Maven |
| API Testing | Postman |
| Version Control | Git, GitHub |
| Frontend (Planned) | React, TypeScript, Tailwind CSS |
| AI Integration (Planned) | Spring AI, LLM APIs |
| Vector Database (Planned) | Qdrant |
| Deployment (Planned) | Docker |

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[Client Application] --> B[REST APIs]
    A --> C[WebSocket / STOMP]
    B --> D[JWT Filter]
    C --> E[STOMP Auth Interceptor]
    D --> F[REST Controllers]
    E --> G[WebSocket Controller]
    F --> H[Service Layer]
    G --> H
    H --> I[Repository Layer]
    I --> J[(MySQL)]
    G --> K[Message Broker]
    K --> L[Connected Receiver]
```

## 🔐 Security Architecture

ChatConnect uses separate authentication mechanisms for HTTP requests and WebSocket communication.

### HTTP Security

- JWT-based stateless authentication
- Password hashing using BCrypt
- Spring Security authorization
- Role-based endpoint protection

### WebSocket Security

- JWT validation during STOMP connection
- Authenticated Principal associated with the session
- SEND destination authorization
- SUBSCRIBE destination authorization
- Private user-specific message routing

WebSocket authorization and security testing are currently being developed.

## 💬 Real-Time Messaging Flow

1. The user logs in and receives a JWT.
2. The client establishes a WebSocket connection.
3. The STOMP interceptor authenticates the connection.
4. The client sends a message to the application destination.
5. The message service validates and persists the message.
6. The messaging template routes the message to the intended receiver.
7. The receiver receives the message through a private subscription.

## 🔌 WebSocket Endpoints

| Destination | Purpose |
|---|---|
| `/ws` | WebSocket connection endpoint |
| `/app/chat` | Send a private message |
| `/user/queue/messages` | Receive private messages |

### Sample Message Request

```json
{
  "receiverid": 52,
  "content": "Hello!"
}
```

The sender's identity is obtained from the authenticated session rather than supplied by the client.

## 📂 Project Structure

```text
ChatConnect-backend/
├── src/
│   └── main/
│       ├── java/com/chatconnect/
│       │   ├── Config/
│       │   ├── Controllers/
│       │   ├── DTO/
│       │   ├── Service/
│       │   ├── repository/
│       │   ├── Users/
│       │   ├── Security/
│       │   │   ├── Jwt/
│       │   │   └── Stomp/
│       │   └── exceptions/
│       └── resources/
├── pom.xml
└── README.md
```

## 🧠 Planned AI Architecture

```mermaid
flowchart TD
    A[User Query] --> B[AI Service]
    B --> C[Embedding Model]
    C --> D[(Vector Database)]
    D --> E[Authorized Context Retrieval]
    E --> F[Prompt Construction]
    F --> G[Large Language Model]
    G --> H[AI Response]
```

The planned RAG pipeline will retrieve relevant conversation context to generate personalized, context-aware responses while enforcing conversation-level access controls.

## ⚙️ Getting Started

### Prerequisites

- Compatible Java JDK
- Maven
- MySQL
- Git

### Clone the Repository

```bash
git clone https://github.com/bhuvan24-student/ChatConnect-backend.git
cd ChatConnect-backend
```

### Configure the Application

Configure the MySQL connection and JWT signing secret in the application configuration.

Use environment variables or a secure local configuration for sensitive credentials. Never commit database passwords, JWT secrets, or AI API keys.

### Run the Application

```bash
mvn spring-boot:run
```

The application runs on port `8080` by default unless configured otherwise.

## 📍 Development Roadmap

- [x] User management
- [x] JWT authentication
- [x] Spring Security configuration
- [x] Message persistence
- [x] WebSocket configuration
- [x] STOMP connection authentication
- [ ] Complete WebSocket authorization
- [ ] Verify real-time private messaging
- [ ] Conversation history
- [ ] User search
- [ ] Presence management
- [ ] Typing indicators
- [ ] Delivery and read receipts
- [ ] Group messaging
- [ ] File sharing
- [ ] React frontend
- [ ] Unit and integration testing
- [ ] Docker and cloud deployment
- [ ] Generative AI integration
- [ ] RAG pipeline

## 🎯 Project Objectives

- Build a secure real-time communication system.
- Apply backend engineering and software architecture principles.
- Understand event-driven communication.
- Implement authentication and authorization across HTTP and WebSocket protocols.
- Explore practical integration of generative AI and RAG into backend applications.

## 👨‍💻 Developer

**S. Bala Bhuvan Teja**

B.Tech — Computer Science and Engineering (AI & ML)

Java Backend Development | Spring Boot | Artificial Intelligence

GitHub: [bhuvan
