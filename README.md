# Student Result Management System

A comprehensive full-stack web application for managing student records, courses, and academic results. This project demonstrates advanced Object-Oriented Programming (OOP) concepts, modern web development technologies, and database integration.

## 🎯 Project Overview

This application implements a Student Records Information System that allows users to:
- Manage student information
- Create and manage courses
- Enter and track student marks
- Calculate and display academic results automatically
- View detailed performance reports

## 🏗️ Architecture

### Backend (Java Spring Boot)
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: MySQL with JPA/Hibernate
- **API**: RESTful API with validation and error handling

### Frontend (React TypeScript)
- **Framework**: React 18 with TypeScript
- **Styling**: Tailwind CSS
- **HTTP Client**: Axios
- **Build Tool**: Create React App

### Database
- **Type**: MySQL
- **ORM**: JPA with Hibernate
- **Schema**: Normalized relational design

## 📋 OOP Concepts Implemented

### 1. Data Types and Variables
- Primitive types (int, double, String)
- Reference types (Objects, Arrays)
- Collections (List, Map)

### 2. Methods
- Instance methods
- Static methods
- Constructor methods
- Getter/Setter methods

### 3. Classes
- Person (Abstract base class)
- Student (Concrete class extending Person)
- Course (Concrete class)
- Entity classes (JPA entities)

### 4. Encapsulation
- Private fields with controlled access
- Public getter/setter methods
- Data validation in setters

### 5. Inheritance
- Student class extends Person class
- Method overriding in displayInfo()

### 6. Polymorphism
- Abstract method implementation
- Method overriding
- Interface implementation

### 7. Abstraction
- Abstract Person class
- Abstract methods
- Interface definitions

### 8. Database Support
- JPA entity mapping
- Repository pattern
- Database relationships (One-to-Many, Many-to-One)

### 9. Input Validation
- Client-side validation (React forms)
- Server-side validation (Spring Boot)
- Database constraints

### 10. Error Handling
- Global exception handling
- HTTP status codes
- User-friendly error messages

## 🚀 Features

### Student Management
- Add, edit, and delete students
- Unique student ID validation
- Name validation

### Course Management
- Add, edit, and delete courses
- Unique course code validation
- Course name validation

### Mark Management
- Enter marks for students in specific courses
- Mark validation (0-100 range)
- Prevent duplicate marks per student-course combination

### Results Display
- Automatic calculation of totals and averages
- Grade calculation (A, B, C, D, F)
- Detailed performance reports
- Color-coded grade indicators

## 🛠️ Installation & Setup

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

### Database Setup
1. Create a MySQL database named `student_management`
2. Run the SQL script in `database/schema.sql`

### Backend Setup
1. Navigate to the backend directory:
   ```bash
   cd student-management-system/backend
   ```
2. Update database configuration in `src/main/resources/application.properties`
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. The backend will start on `http://localhost:8080`

### Frontend Setup
1. Navigate to the frontend directory:
   ```bash
   cd student-management-system/frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm start
   ```
4. The frontend will start on `http://localhost:3000`

## 📁 Project Structure

```
student-management-system/
├── backend/                          # Spring Boot backend
│   ├── src/main/java/com/studentmanagement/
│   │   ├── controller/              # REST controllers
│   │   ├── entity/                  # JPA entities
│   │   ├── exception/               # Global exception handling
│   │   ├── model/                   # OOP model classes
│   │   ├── repository/              # JPA repositories
│   │   └── StudentManagementApplication.java
│   ├── src/main/resources/
│   │   └── application.properties   # Database configuration
│   └── pom.xml                      # Maven dependencies
├── frontend/                         # React TypeScript frontend
│   ├── src/
│   │   ├── components/              # React components
│   │   ├── services/                # API service layer
│   │   ├── App.tsx                  # Main application component
│   │   └── index.tsx                # Application entry point
│   ├── tailwind.config.js           # Tailwind CSS configuration
│   └── package.json                 # NPM dependencies
├── database/                         # Database scripts
│   └── schema.sql                   # MySQL schema
└── docs/                            # Documentation
    └── report.md                    # Detailed project report
```

## 🔧 API Endpoints

### Students
- `GET /api/students` - Get all students
- `GET /api/students/{id}` - Get student by ID
- `POST /api/students` - Create new student
- `PUT /api/students/{id}` - Update student
- `DELETE /api/students/{id}` - Delete student

### Courses
- `GET /api/courses` - Get all courses
- `GET /api/courses/{code}` - Get course by code
- `POST /api/courses` - Create new course
- `PUT /api/courses/{code}` - Update course
- `DELETE /api/courses/{code}` - Delete course

### Marks
- `GET /api/marks` - Get all marks
- `GET /api/marks/student/{studentId}` - Get marks by student
- `GET /api/marks/course/{courseCode}` - Get marks by course
- `POST /api/marks` - Create new mark
- `PUT /api/marks/{id}` - Update mark
- `DELETE /api/marks/{id}` - Delete mark

## 🎨 UI/UX Features

- **Responsive Design**: Works on desktop and mobile devices
- **Modern Interface**: Clean, professional design with Tailwind CSS
- **Navigation**: Tab-based navigation between different sections
- **Form Validation**: Real-time validation with error messages
- **Loading States**: Loading indicators during API calls
- **Error Handling**: User-friendly error messages
- **Color Coding**: Grade indicators with appropriate colors

## 📊 Grading System

| Average Score | Grade |
|---------------|-------|
| 90-100        | A     |
| 80-89         | B     |
| 70-79         | C     |
| 60-69         | D     |
| 0-59          | F     |

## 🧪 Testing

### Backend Testing
- Unit tests for model classes
- Integration tests for controllers
- Repository tests

### Frontend Testing
- Component tests with React Testing Library
- API integration tests

## 📝 Development Notes

### Code Quality
- Clean, readable code with proper naming conventions
- Comprehensive error handling
- Input validation at multiple levels
- Separation of concerns

### Best Practices
- RESTful API design
- Proper HTTP status codes
- CORS configuration
- Environment-based configuration

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For questions or support, please open an issue in the GitHub repository.

---

**Note**: This project was developed as part of an academic assignment to demonstrate proficiency in Object-Oriented Programming, full-stack web development, and database design.