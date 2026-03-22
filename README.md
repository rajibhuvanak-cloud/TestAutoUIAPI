# Selenium UI Project

This is a simple Selenium UI project using Java and Maven. It includes a basic test that opens a browser and checks the title of a web page.

## Prerequisites
- Java JDK 8 or higher
- Maven
- Chrome browser (or update the test to use another browser)

## How to Run
1. Install dependencies:
   ```
   mvn clean install
   ```
2. Run the test:
   ```
   mvn test
   ```

## Project Structure
- `src/test/java` - Contains test classes
- `pom.xml` - Maven configuration file

## Notes
- Update the Selenium WebDriver version in `pom.xml` if needed.
- You may need to download the appropriate WebDriver executable (e.g., chromedriver) and ensure it's in your PATH.
