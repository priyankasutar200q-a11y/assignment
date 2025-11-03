# To-Do CRUD API

A simple REST API for managing to-do items built with Spring Boot. This application stores data in a local JSON file and provides full CRUD operations with input validation.

## Features

- Create, read, update, and delete to-do items
- Mark todos as completed/incomplete
- Input validation for required fields
- Timestamps for creation and updates
- JSON file persistence (no database required)
- CORS enabled for frontend integration
- Proper HTTP status codes and responses

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Installation & Setup

### Local Development

1. **Clone the repository**
   \`\`\`bash
   git clone <your-repo-url>
   cd backend
   \`\`\`

2. **Build the project**
   \`\`\`bash
   mvn clean install
   \`\`\`

3. **Run the application**
   \`\`\`bash
   mvn spring-boot:run
   \`\`\`

   The API will be available at `http://localhost:8080/api`

## API Endpoints

### Base URL
\`\`\`
http://localhost:8080/api
\`\`\`

### 1. Get All Todos
**GET** `/todos`

Response:
\`\`\`json
[
  {
    "id": "uuid-string",
    "title": "Buy groceries",
    "description": "Milk, eggs, bread",
    "completed": false,
    "createdAt": "2024-11-03T10:30:00",
    "updatedAt": "2024-11-03T10:30:00"
  }
]
\`\`\`

### 2. Create a Todo
**POST** `/todos`

Request Body:
\`\`\`json
{
  "title": "Learn Spring Boot",
  "description": "Complete Spring Boot tutorial",
  "completed": false
}
\`\`\`

Response (201 Created):
\`\`\`json
{
  "id": "generated-uuid",
  "title": "Learn Spring Boot",
  "description": "Complete Spring Boot tutorial",
  "completed": false,
  "createdAt": "2024-11-03T10:30:00",
  "updatedAt": "2024-11-03T10:30:00"
}
\`\`\`

### 3. Update a Todo
**PUT** `/todos/:id`

Request Body:
\`\`\`json
{
  "title": "Learn Spring Boot Advanced",
  "description": "Complete advanced tutorials",
  "completed": true
}
\`\`\`

Response (200 OK):
\`\`\`json
{
  "id": "uuid-string",
  "title": "Learn Spring Boot Advanced",
  "description": "Complete advanced tutorials",
  "completed": true,
  "createdAt": "2024-11-03T10:30:00",
  "updatedAt": "2024-11-03T10:35:00"
}
\`\`\`

### 4. Delete a Todo
**DELETE** `/todos/:id`

Response (204 No Content)

## Error Handling

- **400 Bad Request**: Invalid input (missing or empty title)
- **404 Not Found**: Todo ID doesn't exist
- **500 Internal Server Error**: Server error

## Data Storage

Todos are persisted in a `todos.json` file in the project root directory. This file is automatically created on the first POST request.

Example `todos.json`:
\`\`\`json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "title": "Buy groceries",
    "description": "Milk, eggs, bread",
    "completed": false,
    "createdAt": "2024-11-03T10:30:00",
    "updatedAt": "2024-11-03T10:30:00"
  }
]
\`\`\`

## Deployment

### Deploy to Render

1. Push your code to GitHub
2. Go to [Render.com](https://render.com)
3. Create a new Web Service
4. Connect your GitHub repository
5. Set the following:
   - **Build Command**: `mvn clean install`
   - **Start Command**: `java -jar target/todo-api-1.0.0.jar`
6. Deploy

### Deploy to Railway

1. Push your code to GitHub
2. Go to [Railway.app](https://railway.app)
3. Create a new project and connect GitHub
4. Railway will auto-detect Maven and build/deploy automatically
5. Your API will be live with a public URL

### Deploy to Cyclic

1. Push your code to GitHub
2. Go to [Cyclic.sh](https://cyclic.sh)
3. Create a new app from GitHub
4. Set the start script in `package.json` (if using Node.js alternative)
5. Deploy

## Testing with cURL

\`\`\`bash
# Get all todos
curl http://localhost:8080/api/todos

# Create a todo
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"New Task","description":"Task description","completed":false}'

# Update a todo (replace {id} with actual todo id)
curl -X PUT http://localhost:8080/api/todos/{id} \
  -H "Content-Type: application/json" \
  -d '{"title":"Updated Task","description":"Updated description","completed":true}'

# Delete a todo
curl -X DELETE http://localhost:8080/api/todos/{id}
\`\`\`

## Project Structure

\`\`\`
backend/
├── src/
│   ├── main/
│   │   ├── java/com/example/todoapi/
│   │   │   ├── TodoApiApplication.java
│   │   │   ├── controller/
│   │   │   │   └── TodoController.java
│   │   │   ├── model/
│   │   │   │   └── Todo.java
│   │   │   └── service/
│   │   │       └── TodoService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
└── todos.json (auto-generated)
\`\`\`

## Technologies Used

- **Spring Boot 3.2.0**: Web framework
- **Maven**: Build tool
- **Jackson**: JSON serialization
- **Lombok**: Boilerplate reduction
- **Java 17**: Programming language

## License

MIT License

## Support

For issues or questions, please open an issue on GitHub.
