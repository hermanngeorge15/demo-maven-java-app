# Demo Maven Java App

A Spring Boot demo application showcasing code quality tools integration with Maven.

## Prerequisites

- Java 21
- Maven 3.9+

## Code Quality Plugins

This project uses the following quality tools:

| Plugin | Purpose | Phase |
|--------|---------|-------|
| **Checkstyle** | Code style & conventions | validate |
| **SpotBugs** | Bug detection (nulls, concurrency) | verify |
| **JaCoCo** | Code coverage | test |
| **SonarQube** | Aggregated quality gate | on-demand |

## Running Locally

### Build & Test
```bash
# Full build with all checks
mvn clean verify

# Just compile
mvn compile

# Run tests only
mvn test
```

### Individual Plugin Commands

#### Checkstyle (Code Style)
```bash
# Run checkstyle check
mvn checkstyle:check

# Generate checkstyle report
mvn checkstyle:checkstyle
# Report: target/site/checkstyle.html
```

#### SpotBugs (Bug Detection)
```bash
# Run spotbugs analysis
mvn spotbugs:check

# Generate HTML report
mvn spotbugs:spotbugs
# Report: target/spotbugsXml.xml

# Open SpotBugs GUI
mvn spotbugs:gui
```

#### JaCoCo (Code Coverage)
```bash
# Run tests with coverage
mvn test jacoco:report
# Report: target/site/jacoco/index.html

# Check coverage threshold (60% line coverage)
mvn jacoco:check
```

#### SonarQube Analysis
```bash
# Local SonarQube server
mvn sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=YOUR_TOKEN

# SonarCloud
mvn sonar:sonar \
  -Dsonar.host.url=https://sonarcloud.io \
  -Dsonar.organization=YOUR_ORG \
  -Dsonar.projectKey=YOUR_PROJECT_KEY \
  -Dsonar.token=YOUR_TOKEN
```

### Generate All Reports
```bash
mvn site
# Reports: target/site/
```

## Configuration Files

| File | Purpose |
|------|---------|
| `checkstyle.xml` | Checkstyle rules configuration |
| `spotbugs-exclude.xml` | SpotBugs exclusion filters |
| `pom.xml` | Maven configuration with all plugins |

## CI/CD

GitHub Actions workflow runs on every PR:
- Build & Test
- Checkstyle validation
- SpotBugs analysis
- JaCoCo coverage check
- SonarCloud analysis (requires `SONAR_TOKEN` secret)

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### API Endpoints

- `GET /api/users` - List all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user
- `GET /api/users/statistics` - User statistics
- `GET /actuator/health` - Health check
