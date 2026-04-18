#  Auth API Service (Spring Boot + JWT)

A production-ready backend authentication system built using Spring Boot, implementing secure user authentication and authorization using JWT.

---

## 👨‍💻 Author

**Avishek Kumar Jha**  
🔗 GitHub: https://github.com/AI-NextGen-design
📧 Email: avishek.av.jha@gmail.com

##  Features

- ✅ User Registration (Create User)
- ✅ Login with BCrypt Password Hashing
- ✅ JWT Token Generation
- ✅ JWT-based Request Authentication
- ✅ Secure REST APIs
- ✅ Layered Architecture (Controller → Service → Repository)
- ✅ Exception Handling
- ✅ DTO-based Design

---

##  Tech Stack

- Java 17
- Spring Boot
- Spring Security
- JWT (jjwt)
- PostgreSQL
- Maven

---

##  Authentication Flow

1. User logs in with email & password
2. Backend validates credentials using BCrypt
3. JWT token is generated
4. Token is sent in response
5. Client sends token in `Authorization` header
6. JWT Filter validates token for every request

---

## 📡 API Endpoints

### Public APIs

| Method | Endpoint | Description |
|--------|--------|------------|
| POST | /api/users | Register user |
| POST | /api/users/login | Login |

---

### Protected APIs

| Method | Endpoint | Description |
|--------|--------|------------|
| GET | /api/users | Get all users |
| PUT | /api/users/{id} | Update user |
| DELETE | /api/users/{id} | Delete user |

---

## 🔑 Sample Request

### Login

```json
{
  "email": "user@gmail.com",
  "password": "12345"
}