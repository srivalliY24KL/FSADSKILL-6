# 📚 LibraryDemo – Spring MVC Web Request Handling

A Spring Boot REST project demonstrating Spring MVC fundamentals: `@RestController`,
`@GetMapping`, `@PostMapping`, `@PathVariable`, `@RequestParam`, and `@RequestBody`.

---

## 🚀 How to Run in Eclipse

1. **File → Import → Existing Maven Projects**
2. Browse to the unzipped `LibraryDemo` folder → Finish
3. Right-click project → **Run As → Spring Boot App**
4. Server starts at `http://localhost:8080`

---

## 🔗 API Endpoints Reference

| # | Method | URL | Description |
|---|--------|-----|-------------|
| 1 | GET | `/welcome` | Returns welcome message |
| 2 | GET | `/count` | Returns total book count (int) |
| 3 | GET | `/price` | Returns sample book price (double) |
| 4 | GET | `/books` | Returns list of book titles |
| 5 | GET | `/books/{id}` | Returns book details by ID (1–5) |
| 6 | GET | `/search?title=1984` | Searches book by title param |
| 7 | GET | `/author/{name}` | Returns author info message |
| 8 | POST | `/addbook` | Adds a new Book (JSON body) |
| 9 | GET | `/viewbooks` | Returns all added books |

---

## 🧪 Test with Browser or Postman

### GET Requests (open in browser)
```
http://localhost:8080/welcome
http://localhost:8080/count
http://localhost:8080/price
http://localhost:8080/books
http://localhost:8080/books/1
http://localhost:8080/books/3
http://localhost:8080/search?title=1984
http://localhost:8080/search?title=The Great Gatsby
http://localhost:8080/author/Jane Austen
http://localhost:8080/viewbooks
```

### POST /addbook (use Postman or curl)

**URL:** `POST http://localhost:8080/addbook`  
**Headers:** `Content-Type: application/json`  
**Body (raw JSON):**
```json
{
  "title": "Harry Potter",
  "author": "J.K. Rowling",
  "price": 450.00,
  "genre": "Fantasy"
}
```

---

## 📁 Project Structure
```
LibraryDemo/
├── pom.xml
└── src/main/java/com/library/demo/
    ├── LibraryDemoApplication.java       ← @SpringBootApplication
    ├── controller/
    │   └── LibraryController.java        ← All 10 endpoints
    └── model/
        └── Book.java                     ← Book POJO
```

---

## ⚙️ Tech Stack
- Java 17
- Spring Boot 3.2.0
- Spring Web MVC
- Maven
