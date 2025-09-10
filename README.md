# README
E-Commerce Project

This is a Java-based e-commerce application built with Spring Boot and Maven. The project provides a backend API for managing products, orders, customers, and other e-commerce functionalities.

## Features

- Product catalog management
- Customer registration and authentication
- Order processing and management
- RESTful API endpoints
- Integration with a relational database
- Unit and integration tests

## Core Entities and Relationships

### Entities

- **Product**: Represents an item available for sale. Contains details such as name, description, price, and stock quantity.
- **Customer**: Represents a user of the platform. Stores information like name, email, address, and authentication credentials.
- **Order**: Represents a purchase made by a customer. Contains order date, status, total amount, and references to the customer and ordered items.
- **OrderItem**: Represents an individual product within an order, including quantity and price at the time of purchase.
- **Category**: (If implemented) Groups products for easier browsing and management.
- **Cart**: (If implemented) Temporarily holds products a customer intends to purchase before placing an order.

### Relationships

- **Customer ↔ Order**:  
  A customer can place multiple orders (One-to-Many). Each order is linked to a single customer.

- **Order ↔ OrderItem**:  
  An order contains multiple order items (One-to-Many). Each order item belongs to a single order.

- **OrderItem ↔ Product**:  
  Each order item references a single product (Many-to-One). A product can appear in multiple order items.

- **Product ↔ Category**:  
  A product can belong to one category (Many-to-One). A category can have multiple products (One-to-Many).

- **Customer ↔ Cart**:  
  Each customer can have one cart (One-to-One). The cart contains multiple products (Many-to-Many, if implemented).

## Project Structure

```
.
├── src/
│   ├── main/
│   │   ├── java/         # Application source code
│   │   └── resources/    # Configuration files and static resources
│   └── test/
│       └── java/         # Test source code
├── pom.xml               # Maven build configuration
├── README.md             # Project documentation
└── ...
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- (Optional) IDE such as Eclipse or VS Code

### Build and Run

1. **Clone the repository:**
   ```sh
   git clone <repository-url>
   cd <project-directory>
   ```

2. **Build the project:**
   ```sh
   ./mvnw clean install
   ```

3. **Run the application:**
   ```sh
   ./mvnw spring-boot:run
   ```

4. The API will be available at `http://localhost:8080`.

### Running Tests

To execute unit and integration tests:
```sh
./mvnw test
```

## Configuration

Application configuration files are located in resources. You can modify `application.properties` or `application.yml` to set up database connections and other settings.

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/YourFeature`)
3. Commit your changes (`git commit -am 'Add some feature'`)
4. Push to the branch (`git push origin feature/YourFeature`)
5. Open a pull request

