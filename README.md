# Product Management System - Spring Boot Console Application

A comprehensive console-based Product Management System built with Spring Boot and Oracle Database, featuring full CRUD operations, RESTful architecture, and efficient product inventory management.

## 🚀 Features

- **Add Products**: Register new products with details (ID, name, price, quantity, category)
- **View Products**: Display all products in a formatted console output
- **Update Products**: Modify existing product information
- **Delete Products**: Remove products from inventory
- **Search Products**: Find products by ID, name, or category
- **Stock Management**: Track and update product quantities
- **Category Management**: Organize products by categories
- **Spring Boot Console Runner**: Console-based interface using CommandLineRunner
- **Database Persistence**: All data stored in Oracle Database with JPA/Hibernate

## 🛠️ Technologies Used

- **Framework**: Spring Boot 3.x
- **Programming Language**: Java 17+
- **Database**: Oracle SQL
- **ORM**: Hibernate/JPA
- **Build Tool**: Maven
- **Additional**: Spring Data JPA, Lombok
- **Tools**: IntelliJ IDEA, Oracle SQL Developer

## 📋 Prerequisites

Before running this application, ensure you have:

- Java Development Kit (JDK) 17 or higher
- Oracle Database 11g or higher
- Maven 3.6+
- IDE (IntelliJ IDEA recommended)

## 📦 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/rohankumar62/Product_management_system-console-base.git
cd Product_management_system-console-base
```

### 2. Database Setup

Create the database user and schema in Oracle:

```sql
-- Oracle will auto-create tables via JPA/Hibernate
-- Or manually create:
CREATE TABLE products (
    product_id NUMBER PRIMARY KEY,
    product_name VARCHAR2(100) NOT NULL,
    price NUMBER(10,2) NOT NULL,
    quantity NUMBER NOT NULL,
    category VARCHAR2(50),
    description VARCHAR2(255),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP
);

CREATE SEQUENCE product_seq START WITH 1 INCREMENT BY 1;
```

### 3. Configure Database Connection

Update `application.properties` or `application.yml`:

```properties
# Database Configuration
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.Oracle12cDialect
spring.jpa.properties.hibernate.format_sql=true

# Application Configuration
spring.application.name=Product-Management-System
logging.level.org.hibernate.SQL=DEBUG
```

### 4. Build and Run

```bash
# Using Maven
mvn clean install
mvn spring-boot:run

# Or run the JAR
java -jar target/product-management-system-0.0.1-SNAPSHOT.jar
```

## 💻 Usage

### Console Interface

When you run the application, you'll see:

```
========================================
   PRODUCT MANAGEMENT SYSTEM
   Powered by Spring Boot
========================================
1. Add New Product
2. View All Products
3. Search Product by ID
4. Search Products by Category
5. Update Product
6. Delete Product
7. Exit
========================================
Enter your choice:
```

### Sample Operations

**Adding a Product:**
```
Enter Product Name: Laptop
Enter Price: 45000.50
Enter Quantity: 10
Enter Category: Electronics
Enter Description: High-performance laptop
✓ Product added successfully! ID: 1
```

**Viewing Products:**
```
========================================
           ALL PRODUCTS
========================================
ID: 1
Name: Laptop
Price: ₹45000.50
Quantity: 10
Category: Electronics
Description: High-performance laptop
Created: 2025-02-15 10:30:00
========================================
```

## 📂 Project Structure

```
Product_management_system-console-base/
│
├── src/main/java/com/rohan/productmanagement/
│   ├── ProductManagementApplication.java    # Main Spring Boot class
│   ├── ConsoleRunner.java                   # CommandLineRunner implementation
│   │
│   ├── model/
│   │   └── Product.java                     # JPA Entity
│   │
│   ├── repository/
│   │   └── ProductRepository.java           # Spring Data JPA Repository
│   │
│   ├── service/
│   │   ├── ProductService.java              # Service interface
│   │   └── ProductServiceImpl.java          # Service implementation
│   │
│   └── util/
│       └── ConsoleUtil.java                 # Console utility methods
│
├── src/main/resources/
│   ├── application.properties               # Configuration
│   └── data.sql                            # Sample data (optional)
│
├── pom.xml                                  # Maven dependencies
└── README.md
```

## 🔧 Spring Boot Features Used

- **Spring Boot Starter**: Auto-configuration
- **CommandLineRunner**: Console interface implementation
- **Spring Data JPA**: Repository pattern and CRUD operations
- **Dependency Injection**: Service layer injection
- **Transaction Management**: @Transactional annotations
- **Exception Handling**: Custom exception handlers
- **Lombok**: Reducing boilerplate code
- **Bean Validation**: Input validation with @Valid

## 🗄️ Key Components

### 1. Product Entity (JPA)
```java
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(name = "product_seq", sequenceName = "product_seq", allocationSize = 1)
    private Long productId;
    
    @Column(nullable = false)
    private String productName;
    
    @Column(nullable = false)
    private Double price;
    
    private Integer quantity;
    private String category;
    private String description;
    
    @Column(updatable = false)
    private LocalDateTime createdDate;
    
    private LocalDateTime updatedDate;
}
```

### 2. Repository Layer
```java
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByProductNameContaining(String name);
}
```

### 3. Service Layer
```java
@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    
    // CRUD operations implementation
}
```

## 📊 Maven Dependencies

```xml
<dependencies>
    <!-- Spring Boot Starter -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- Oracle JDBC Driver -->
    <dependency>
        <groupId>com.oracle.database.jdbc</groupId>
        <artifactId>ojdbc8</artifactId>
        <scope>runtime</scope>
    </dependency>
    
    <!-- Lombok -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
    
    <!-- Validation -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
</dependencies>
```

## 🔐 Security & Best Practices

- Input validation using Bean Validation
- Transaction management for data consistency
- Exception handling with custom exceptions
- Proper resource management
- Externalized configuration
- SQL injection prevention via JPA

## 🎯 Future Enhancements

- [ ] Add REST API endpoints
- [ ] Implement user authentication with Spring Security
- [ ] Add pagination and sorting
- [ ] Export data to CSV/Excel using Apache POI
- [ ] Add email notifications
- [ ] Implement caching with Redis
- [ ] Add Swagger/OpenAPI documentation
- [ ] Create web UI with Thymeleaf or React
- [ ] Add unit and integration tests

## 🧪 Testing

```bash
# Run tests
mvn test

# Run with coverage
mvn clean test jacoco:report
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👤 Author

**Rohan Kumar**
- GitHub: [@rohankumar62](https://github.com/rohankumar62)
- LinkedIn: [rohan62](https://linkedin.com/in/rohan62)
- Email: rohankumarengineer@gmail.com

## 🙏 Acknowledgments

- Naresh i Technologies for Spring Boot training
- Spring Boot documentation
- Oracle Database documentation
- Java and Spring community

---

⭐ If you found this project helpful, please give it a star!

## 📞 Support

For questions or issues, please open an issue on GitHub or contact via email.
