# Bakery Application
[![Ask DeepWiki](https://devin.ai/assets/askdeepwiki.png)](https://deepwiki.com/Bidursahoo/week-1-assignment-)

This repository contains a simple Spring Boot application that demonstrates the core concepts of dependency injection. The application simulates a bakery that can bake a cake and list the available types of frostings and syrups.

## Project Overview

The "Bakery" is a command-line application built with Java and the Spring Boot framework. Its primary purpose is to showcase how Spring's Inversion of Control (IoC) container manages objects (beans) and their dependencies.

When the application runs, it initializes a `CakeBaker` which, through autowired dependencies, has access to different types of `Frosting` and `Syrup`. The application then prints messages to the console indicating that a cake is being baked and lists the available frosting and syrup options.

### Key Concepts Demonstrated
*   **Dependency Injection:** Using `@Autowired` to let the Spring framework inject required dependencies automatically.
*   **Component Scanning:** Using `@Component` to mark classes as Spring-managed beans and `@SpringBootApplication` to enable auto-configuration and scanning.
*   **Interfaces for Loose Coupling:** Defining `FrostingType` and `SyrupType` interfaces to decouple the `CakeBaker` from concrete implementations like `ChocolateFrosting` or `StrawberrySyrup`.

## Project Structure

The project follows a standard Maven structure. Key files include:

| File/Directory                  | Description                                                                                             |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `pom.xml`                       | Maven project configuration, defining dependencies like `spring-boot-starter`.                            |
| `src/main/java/.../`              | Main application source code.                                                                           |
| `BakeryApplication.java`        | The main entry point of the Spring Boot application. It implements `CommandLineRunner` to run the demo. |
| `CakeBaker.java`                | A component that depends on `Frosting` and `Syrup` to perform its actions.                              |
| `Frosting.java` / `Syrup.java`  | Components that aggregate all available types of their respective toppings.                             |
| `FrostingType.java`             | Interface defining the contract for a type of frosting.                                                 |
| `SyrupType.java`                | Interface defining the contract for a type of syrup.                                                    |
| `ChocolateFrosting.java`        | An implementation of `FrostingType`.                                                                    |
| `StrawberryFrosting.java`       | An implementation of `FrostingType`.                                                                    |
| `ChocolateSyrup.java`           | An implementation of `SyrupType`.                                                                       |
| `StrawberrySyrup.java`          | An implementation of `SyrupType`.                                                                       |

## Prerequisites

*   Java Development Kit (JDK) 21 or later.
*   Apache Maven.

## Getting Started

1.  **Clone the repository:**
    ```sh
    git clone https://github.com/bidursahoo/week-1-assignment-.git
    cd week-1-assignment-
    ```

2.  **Run the application:**
    Use the Maven wrapper included in the repository to build and run the project.

    On macOS/Linux:
    ```sh
    ./mvnw spring-boot:run
    ```

    On Windows:
    ```sh
    ./mvnw.cmd spring-boot:run
    ```

## Expected Output

After running the application, you will see the following output in your console, preceded by Spring Boot's startup logs:

```
cake is baking....
we have Chocolate Frosting and Strawberry Frosting
we have Chocolate Syrup and Strawberry Syrup
