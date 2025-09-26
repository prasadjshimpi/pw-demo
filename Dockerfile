# Use official Playwright image
FROM mcr.microsoft.com/playwright/java:v1.55.0-jammy

# Set working directory
WORKDIR /app

# Copy Maven files
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

# Download dependencies
RUN ./mvnw dependency:go-offline -B

# Copy source code
COPY src ./src

# Create reports directory
RUN mkdir -p reports

# Expose port for reports
EXPOSE 8080

# Set environment variables
ENV MAVEN_OPTS="-Xmx1024m -XX:MaxPermSize=256m"
ENV PLAYWRIGHT_BROWSERS_PATH=/ms-playwright

# Run tests
CMD ["./mvnw", "test", "-Dsuite=playwright_suites/web-playwright.xml"]
