# Use an official Maven image to build and test the project
FROM maven:3.8.5-openjdk-11

# Set the working directory
WORKDIR /app

# Copy the pom.xml file
COPY pom.xml .

# Download all dependencies
RUN mvn dependency:go-offline

# Copy the rest of the project files
COPY . .

# Run the tests
CMD ["mvn", "clean", "test"]
