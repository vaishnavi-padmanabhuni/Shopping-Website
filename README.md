\# Aavira – Full Stack E-Commerce Platform



Aavira is a full-stack e-commerce web application built using Java, Spring Boot, Thymeleaf and MySQL. It provides a complete online shopping experience with customer and administrator functionality.

## Screenshots

### 1. Homepage
![Aavira Homepage](screenshots/home.png)

### 2. Product Catalogue
![Product Catalogue](screenshots/products.png)

### 3. Product Details
![Product Details](screenshots/product-details.png)

### 4. Shopping Cart
![Shopping Cart](screenshots/cart.png)

### 5. Admin Dashboard
![Admin Dashboard](screenshots/admin.png)

![Aavira Homepage](screenshots/home.png)

\## Features



\### Customer Application

\- Customer registration and login

\- Secure password hashing using BCrypt

\- Browse and search products

\- Product details and customer reviews

\- Product ratings

\- Shopping cart with quantity management

\- Wishlist management

\- Checkout and order placement

\- Order history and status tracking

\- Customer profile management



\### Admin Application

\- Admin authentication using Spring Security

\- Product management

\- Add and delete products

\- View customer orders

\- Update order statuses

\- View and manage customer reviews



\## Technologies Used



\- Java 19

\- Spring Boot

\- Spring MVC

\- Spring Data JPA

\- Hibernate

\- Spring Security

\- Thymeleaf

\- MySQL

\- HTML5

\- CSS3

\- JavaScript

\- Maven



\## Project Structure



```text

ShoppingWebsite/

│

├── Admin/

│   ├── src/

│   └── pom.xml

│

├── Customer/

│   ├── src/

│   └── pom.xml

│

├── add\_products.sql

├── .gitignore

└── README.md

```



\## Application URLs



| Application | URL |

|---|---|

| Customer Website | http://localhost:8082 |

| Admin Dashboard | http://localhost:8081 |



\## Database Configuration



1\. Install MySQL.

2\. Create a database named `shopping\_website`.

3\. Configure your database credentials using environment variables:

&#x20;  - `DB\_USERNAME`

&#x20;  - `DB\_PASSWORD`

4\. Run the SQL script `add\_products.sql` to insert sample products.



\## Running the Applications



Run each application in a separate terminal.



\### Customer Application



```bash

cd Customer

mvn spring-boot:run

```



\### Admin Application



```bash

cd Admin

mvn spring-boot:run

```



Set the required Java and environment variables before starting each application.



\## Highlights



Aavira demonstrates full-stack application development, database integration, customer authentication, product management, shopping cart functionality, order processing and administrative operations.



\## Author



Developed as a full-stack Java web development project.