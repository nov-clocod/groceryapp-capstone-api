# GroceryApp API

## Description of the Project

This project is a backend API (Application Programming Interface) designed to help various grocery e-commerce 
applications by providing core backend capabilities without needing to build their own. 
It's developed using the SpringBoot Framework and JDBC (Java Database Connectivity) to interact with the database, 
which hold all the data on categories, products, users, profiles, shopping cart, orders, and order line items.
The functionalities the API supports are product management, user interactions, and order processing.

![Class Diagram](src/main/resources/assets/groceryappEERdiagram.png)

## User Stories

- As a user, I want the ability to add new product categories so that I can categorize new products that don't fit into existing categories.
- As a user, I want product filtering to function correctly so that I can easily find products that match my preferences and stay within my budget.
- As a user, I don't want to see duplicate products with slight differences in price/description to appear so that browsing products is not confusing.
- As a user, I want a feature to add products to my shopping cart so that I can keep track of the products I need.
- As a user, I want to view/update my profile when I am logged in so that I can review my account details and make changes as needed.
- As a user, I want to place an order of my shopping cart so that I can receive my order and start with a fresh cart.

## Setup

Instructions on how to set up and run the project using IntelliJ IDEA.

### Prerequisites

- IntelliJ IDEA: Ensure you have IntelliJ IDEA installed, which you can download from [here](https://www.jetbrains.com/idea/download/).
- Java SDK: Make sure Java SDK is installed and configured in IntelliJ.

### Running the Application in IntelliJ

Follow these steps to get your application running within IntelliJ IDEA:

1. Open IntelliJ IDEA.
2. Select "Open" and navigate to the directory where you cloned or downloaded the project.
3. After the project opens, wait for IntelliJ to index the files and set up the project.
4. Find the main class with the `public static void main(String[] args)` method.
5. Right-click on the file and select 'Run 'YourMainClassName.main()'' to start the application.

## Technologies Used

- Java: JDK Amazon Corretto-17
- SpringBoot Framework
- Spring JDBC, MySQL, DBCP2
- Spring Security
- JWT

## Demo

![Application Screenshot](src/main/resources/assets/gifs/groceryappdemo.gif)

## Future Work

- Implement product sorting functionality, allowing users to sort products by criteria such as price or name.
- Implement additional order-related request operations to support full CRUD functionality.

## Resources

- [MySQL Insert Documentation](https://dev.mysql.com/doc/refman/5.7/en/insert.html)

## Team Members

- **Andy** - Code Contributor

## Thanks

Express gratitude towards those who provided help, guidance, or resources:

- Special thanks to **Raymond** for all the guidance throughout Java bootcamp.
