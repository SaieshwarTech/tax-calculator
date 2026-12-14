# Currency & Tax Calculator Utility

![Java](https://img.shields.io/badge/Java-17%2B-007396?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)
![JUnit5](https://img.shields.io/badge/Tests-JUnit%205-25A162?logo=junit5&logoColor=white)
![Gson](https://img.shields.io/badge/JSON-Gson%202.10.1-4285F4?logo=google&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue)

A lightweight command-line **Currency & Tax Calculator** built in **Java** and powered by **Apache Maven** — standardizing the build lifecycle, automating **JUnit 5** unit testing, integrating **Google Gson** for JSON output, and packaging a **self-contained executable fat JAR**.

**Keywords:** java maven cli tool, gst tax calculator java, maven shade plugin executable jar, junit 5 unit testing example, gson json formatting, maven build lifecycle, fat jar / uber jar.

> **Experiment 2 — Using Maven to simplify the build process**
> Scenario: FinTech Corp migrates a utility that was previously compiled by hand (`javac`) with manually downloaded JARs — eliminating "works on my machine" errors.

## Features

- Calculates total price with GST/tax using the formula:
  `amount + (amount * (taxRatePercent / 100.0))`
- Formats the result as JSON using **Google Gson 2.10.1**
- Validates input (rejects negative amounts and tax rates)
- Automated unit tests with **JUnit Jupiter 5.10.0**
- Packaged as a self-contained executable "fat JAR" via the **Maven Shade Plugin**

## Project Coordinates

| | |
|---|---|
| groupId | `com.fintech.utils` |
| artifactId | `tax-calculator` |
| version | `1.0-SNAPSHOT` |

## Requirements

- Java 17 or higher
- Apache Maven 3.9+

## Build & Run

Run all commands from the project root.

**Run the unit tests:**
```bash
mvn test
```

**Build the executable fat JAR:**
```bash
mvn clean package
```
This produces `target/tax-calculator-1.0-SNAPSHOT.jar` with Gson bundled inside.

**Run the application:**
```bash
java -jar target/tax-calculator-1.0-SNAPSHOT.jar <amount> <taxRatePercent>
```

### Examples

```bash
$ java -jar target/tax-calculator-1.0-SNAPSHOT.jar 1000 18
{
  "amount": 1000.0,
  "taxRatePercent": 18.0,
  "taxAmount": 180.0,
  "totalPrice": 1180.0
}

$ java -jar target/tax-calculator-1.0-SNAPSHOT.jar 250 5
{
  "amount": 250.0,
  "taxRatePercent": 5.0,
  "taxAmount": 12.5,
  "totalPrice": 262.5
}

$ java -jar target/tax-calculator-1.0-SNAPSHOT.jar -100 18
Error: Amount cannot be negative: -100.0
```

Running with no arguments prints usage help and a demo.

## Project Structure

```
tax-calculator/
├── pom.xml
└── src
    ├── main/java/com/fintech/utils
    │   ├── App.java          # Command-line entry point (main class)
    │   └── TaxService.java   # Tax calculation + Gson JSON formatting
    └── test/java/com/fintech/utils
        └── TaxServiceTest.java  # JUnit 5 tests
```

## Tests Covered

- Normal tax calculation (e.g. 1000 at 18% = 1180)
- Zero-tax edge case (tax rate of 0 returns original amount)
- Zero-amount edge case
- Negative amount validation (throws `IllegalArgumentException`)
- Negative tax rate validation
- JSON output content
