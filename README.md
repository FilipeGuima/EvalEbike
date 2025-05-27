# Team Members
- Philipe Souza
- Michael Lukyanov
- Anna Mestres Casadesus
- Pamela Barbosa de Almeida
- Filipe Kososki Guimarães

# Build and Run Instructions

## Prerequisites
- JDK 17 or higher
- Gradle installed (or use the Gradle wrapper)
- PostgreSQL database running

## Build the Project
```sh
./gradlew build
```

## Run the Application
```sh
./gradlew bootRun
```

## Running Tests
```sh
./gradlew test
```


## Docker config
- ports:
  - '5050:5432'


## ApplicationProperties 
- server.port=8080
