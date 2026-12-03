
# Spring Boot MVC - JSTL ForEach Example

## Project Overview

This project is a simple Spring Boot MVC web application that demonstrates how to transfer data from a Controller to a JSP page using the Model interface and display array elements dynamically using the JSTL forEach tag.

The main objective of this project is to understand Controller-to-View communication, request handling, and dynamic data rendering in Spring MVC.

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- JSP (JavaServer Pages)
- Jakarta JSTL
- Expression Language (EL)
- HTML and CSS
- Apache Tomcat
- Maven
- Git and GitHub

## Features

- Spring MVC request handling using @GetMapping
- Homepage navigation using hyperlinks
- Passing array data using the Model interface
- Dynamic display of book names
- Iterating over arrays using JSTL c:forEach
- JSP view rendering
- Simple and user-friendly interface

## Project Structure

```text
ForLoopInJSPWebApp/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/naresh/
│       │       └── controller/
│       │           └── BookController.java
│       ├── resources/
│       │   └── application.properties
│       └── webapp/
│           └── WEB-INF/
│               └── views/
│                   ├── home.jsp
│                   └── response.jsp
├── pom.xml
└── README.md
```

## Application Workflow

1. The user opens the homepage.
2. The Controller returns the home.jsp view.
3. The user clicks the hyperlink.
4. The browser sends a request to the /response endpoint.
5. The Controller creates an array of book names.
6. The Model interface transfers the array to response.jsp.
7. JSTL forEach iterates over the array.
8. The book names are displayed in the browser.

## Controller Implementation

```java
@Controller
public class BookController {

    @GetMapping("/home")
    public String showHomePage() {
        return "home";
    }

    @GetMapping("/response")
    public String getBookInfo(Model model) {

        String[] books = {
            "Java", "Python", "Hibernate",
            "servlet", "Spring"
        };

        model.addAttribute("books", books);

        return "response";
    }
}
```

## JSTL Implementation

The JSTL forEach tag is used to iterate over the array received from the Controller.

```jsp
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<c:forEach var="bookNames" items="${books}">
    ${bookNames}<br>
</c:forEach>
```

## Required Maven Dependencies

```xml
<dependency>
    <groupId>jakarta.servlet.jsp.jstl</groupId>
    <artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
    <version>3.0.2</version>
</dependency>

<dependency>
    <groupId>org.glassfish.web</groupId>
    <artifactId>jakarta.servlet.jsp.jstl</artifactId>
    <version>3.0.1</version>
</dependency>
```

## Application Endpoints

| Endpoint | HTTP Method | Description |
|----------|-------------|-------------|
| /home | GET | Displays the homepage |
| /response | GET | Displays the book names |

## Expected Output

### Homepage

```text
Homepage

Click to get the response from app
```

### Response Page

```text
Display Data from Array:

Java
Python
Hibernate
servlet
Spring
```

## How to Run the Project

1. Clone the repository.

```bash
git clone https://github.com/nareshyelamoni/SpringBoot-MVC-JSTL-ForEach.git
```

2. Import the project into Eclipse or IntelliJ IDEA.
3. Update the Maven dependencies.
4. Run the Spring Boot application.
5. Open the following URL in your browser.

```text
http://localhost:8484/SubbuTechTalkApp/home
```

## Learning Outcomes

Through this project, I gained practical knowledge of:

- Spring MVC architecture
- Controller-to-View communication
- Model interface and model attributes
- JSP view rendering
- JSTL tags and Expression Language
- Dynamic data rendering using arrays
- HTTP GET request handling
- Maven dependency management

## Future Enhancements

- Display data using ArrayList and custom objects.
- Retrieve book information from a MySQL database.
- Implement CRUD operations.
- Improve the user interface using Bootstrap.
- Add search and filtering functionality.

## Author

**Yelamoni Naresh**

MCA Graduate | Aspiring Java Full Stack Developer

GitHub: [nareshyelamoni](https://github.com/nareshyelamoni)

## Conclusion

This project is part of my Spring Boot and Java Full Stack development learning journey. It helped me understand how Spring MVC transfers backend data to JSP views and displays dynamic content using JSTL.

---

Thank you for visiting this repository!
