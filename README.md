# Reading & Movie Diary

A web application for keeping track of books and movies. Semester project for Team Project IT built by a team of two:

Banu Asgarova **73795**
Alina Muradova **73686**

**Live application:** https://reading-movie-diary.onrender.com

- Books: https://reading-movie-diary.onrender.com/index.html
- Movies: https://reading-movie-diary.onrender.com/movies.html

The application runs on a free hosting plan, so the first request may take about a minute.

**Repository:** https://github.com/73795/reading-movie-diary

## Reused code

We took a code from our previous Cross-Application REST API Integration assignment project as a base for this project. For this project we created new repository and extended our application with shelves, reading and watching progress, filtering, statistics and a new design

These are the links to our **previous Cross-Application REST API Integration assignment project** which we used as our base
- (https://github.com/73795/book-tracker)
- (https://github.com/alinkamalinka73686/movie-tracker)

## Team and contributions

| Student        | ID | Contribution                                                                                                                                                                                                                                       |
|----------------|---|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Banu Asgarova  | 73795 | Book management and authors, public book API, reading status and rating, shelves, reading progress, book search and filters, shelf statistics, adding genres, book tests, shared design for books and movies, initial Dockerfile and documentation |
| Alina Muradova | 73686 | Movie CRUD (REST API and web page), movie validation, movie search, rating, filters, sorting and statistics, posters, notes and favorites, movie tests                                                                                                        |

Work was done on separate branches and merged into `main` through Pull Requests.

## Features

**Books**
- Add, edit, delete and search books; add authors
- Reading status (planned, in progress, completed) and rating from 1 to 10
- Shelves: create, delete and assign books to them
- Reading progress by pages, with validation of page numbers
- Add new genres
- Filter by status and shelf, case-insensitive search by title
- Statistics per shelf, calculated with SQL (`JOIN`, `GROUP BY`)

**Movies**
- Add, edit and delete movies
- Watched flag and rating from 1 to 10
- Poster image (by link), personal notes and favorites
- Search by title, filter by watched status
- Sort by rating or year
- Statistics

## Technologies

Java 21, Micronaut, PostgreSQL, Flyway, HTML, CSS, JavaScript, Gradle, Docker, Render, Neon (hosted PostgreSQL).

## Architecture

```mermaid
flowchart LR
    U[Browser<br>HTML, CSS, JavaScript] -- REST / JSON --> C[Controllers]
    subgraph A[Micronaut application on Render]
        C --> S[BookService]
        C --> R[Repositories]
        S --> R
    end
    R --> D[(PostgreSQL)]
    C -- shelf statistics SQL --> D
```

- `controller/` - REST endpoints
- `service/` - book business logic
- `repository/` - database access
- `src/main/resources/db/migration/` - database schema (Flyway)
- `src/main/resources/public/` - web pages

## REST API

| Method | Endpoint | Description |
|---|---|---|
| GET, POST | `/books` | List or create books |
| GET, PUT, DELETE | `/books/{id}` | Get, update or delete a book |
| GET | `/books/search?title=Dune` | Search books by title |
| GET | `/books/filter?title=&status=&shelfId=` | Filter books |
| GET | `/api/books` | Books with author and genre names |
| GET, POST | `/authors` | List or create authors |
| GET, POST | `/categories` | List or create genres |
| GET, POST | `/shelves` | List or create shelves |
| DELETE | `/shelves/{id}` | Delete a shelf |
| GET | `/stats/shelves` | Statistics per shelf |
| GET, POST | `/api/movies` | List or create movies |
| GET, PUT, DELETE | `/api/movies/{id}` | Get, update or delete a movie |

### Example: create a movie

```http
POST /api/movies
Content-Type: application/json

{
  "title": "Divergent",
  "director": "Neil Burger",
  "year": 2014,
  "genre": "Sci-Fi",
  "watched": true,
  "rating": 10,
  "notes": "Watched twice",
  "favorite": true
}
```

The response is `201 Created` with the saved movie, including its `id`. The title is required, `year` must be between 1888 and 2100, and `rating` between 1 and 10. Invalid data returns `400 Bad Request`.

### Example: create a book

```http
POST /books
Content-Type: application/json

{
  "title": "Quo Vadis",
  "publicationYear": 1896,
  "authorId": 9,
  "categoryId": 12,
  "status": "COMPLETED",
  "rating": 10
}
```

Use IDs returned by `/authors` and `/categories`.

## Running locally

Requirements: Java 21 and PostgreSQL.

1. Clone the repository:
   ```bash
   git clone https://github.com/73795/reading-movie-diary.git
   cd reading-movie-diary
   ```
2. Create a PostgreSQL database named `readingdiary`.
3. Set the database password and start the application (PowerShell):
   ```powershell
   $env:DB_PASSWORD="your_password"
   .\gradlew.bat run
   ```
4. Open http://localhost:8080

Flyway creates the tables automatically.

| Variable | Default |
|---|---|
| `JDBC_URL` | `jdbc:postgresql://localhost:5432/readingdiary` |
| `DB_USERNAME` | `postgres` |
| `DB_PASSWORD` | required |

Tests use the settings in `src/test/resources/application-test.properties`:

```powershell
.\gradlew.bat test
```

## Screenshots

### Books

![Books page](screenshots/books1.png)
![Books page](screenshots/books2.png)


### Movies

![Movies page](screenshots/movies.png) 
