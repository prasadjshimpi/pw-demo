#!/bin/bash

echo "🚀 Starting Comprehensive Test Execution with Allure Reports"
echo "=========================================================="

# Clean previous results
echo "🧹 Cleaning previous test results..."
mvn clean
rm -rf target/allure-results
rm -rf target/allure-report

# Run all tests with Allure reporting
echo "🧪 Running all tests (Selenium + Playwright)..."
mvn test -Dsuite=allure-complete-tests -Dheadless=true -DthreadCount=2

# Generate Allure report
echo "📊 Generating Allure report..."
mvn allure:report

# Open Allure report
echo "🌐 Opening Allure report..."
echo "Allure report generated at: target/allure-report/index.html"
echo "You can view the report by opening: target/allure-report/index.html in your browser"

# Also run a simple test to verify setup
echo "🔍 Running a quick verification test..."
mvn test -Dsuite=helloWorld -Dheadless=true

echo "✅ Test execution completed!"
echo "📈 Check the Allure report at: target/allure-report/index.html"
