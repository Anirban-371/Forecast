# Forecast Application

## Overview
The Forecast Application is a Spring Boot REST API that provides sunrise and sunset timing forecasts for cities, enhanced with AI-generated natural language descriptions using OpenAI's GPT models via LangChain4j.

## Technology Stack
- **Framework**: Spring Boot 3.5.6
- **Java Version**: 21
- **AI Integration**: LangChain4j with OpenAI
- **Build Tool**: Maven
- **Documentation**: SpringDoc OpenAPI (Swagger)
- **Security**: Spring Security
- **Testing**: JUnit 5, Mockito

## Architecture

### Project Structure
```
src/main/java/com/epam/forecast/
├── config/           # Configuration classes
│   ├── OpenAIConfig.java
│   ├── RestClientConfig.java
│   └── SecurityConfig.java
├── controller/       # REST controllers
│   └── ForecastController.java
├── domain/          # Data models
│   ├── Daily.java
│   ├── DailyUnits.java
│   ├── ForecastApiResponse.java
│   └── OpenMetroForecastClientResponse.java
├── enums/           # Enumerations
│   ├── AIModels.java
│   └── City.java
├── exception/       # Exception handlers
│   └── GlobalExceptionHandler.java
├── gateway/         # External API clients
│   └── OpenMetroGateway.java
├── prompts/         # AI prompt templates
│   └── PromptCollection.java
├── service/         # Business logic
│   └── ForecastService.java
└── ForecastApplication.java
```

### Key Components

#### 1. Controller Layer
- **ForecastController**: REST endpoint `/v1/api/sun-forecast`
- Accepts city parameter and returns forecast data

#### 2. Service Layer
- **ForecastService**: Core business logic
- Integrates weather data with AI-enhanced responses
- Validates AI response quality

#### 3. Gateway Layer
- **OpenMetroGateway**: External weather API client
- Fetches sunrise/sunset data

#### 4. Configuration
- **OpenAIConfig**: AI model configuration
- **SecurityConfig**: Security settings
- **RestClientConfig**: HTTP client setup

## Setup Instructions

### Prerequisites
- Java 21
- Maven 3.6+
- OpenAI API Key

### Installation

1. **Clone the repository**
```bash
git clone <repository-url>
cd forecast
```

2. **Set Environment Variables**
```bash
export OPENAI_API_KEY=your_openai_api_key_here
```

3. **Configure Application**
Update `src/main/resources/application.yml`:
```yaml
openai:
  chat-model:
    api-key: ${OPENAI_API_KEY}
    model-name: GPT35TURBO
```

4. **Build the Application**
```bash
./mvnw clean compile
```

5. **Run Tests**
```bash
./mvnw test
```

6. **Start the Application**
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## API Documentation

### Swagger UI
- URL: `http://localhost:8080/swagger-ui.html`
- OpenAPI Spec: `http://localhost:8080/v3/api-docs`

### Endpoints

#### Get Sun Forecast
```http
GET /v1/api/sun-forecast?city=PARIS
```

**Parameters:**
- `city` (required): City name (currently supports: PARIS)

**Response:**
```json
{
  "city": "PARIS",
  "sunrise": "2024-01-15T07:30:00",
  "sunset": "2024-01-15T17:45:00",
  "enhancedMessage": "AI-generated natural language description"
}
```

**Error Responses:**
- `400 Bad Request`: Invalid city supplied
- `500 Internal Server Error`: Service unavailable

## Configuration

### Supported Cities
Currently supports: PARIS (configurable in `City.java` enum)

To add new cities:
1. Add city to `City.java` enum with latitude/longitude coordinates
2. No other changes required

### AI Models
- Default: GPT-3.5-turbo
- Configurable via `AIModels.java` enum

### Quality Validation
AI responses are validated for:
- Minimum length (20 characters)
- Sun-related content mention
- City name inclusion

## Development

### Running Tests
```bash
# Run all tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=ForecastServiceTest
```

### Adding New Features

#### Adding New Cities
1. Update `City.java` enum:
```java
public enum City {
    PARIS("52.5", "13.41"),
    LONDON("51.5074", "-0.1278"); // Add new city
}
```

#### Adding New AI Models
1. Update `AIModels.java` enum:
```java
public enum AIModels {
    GPT35TURBO("gpt-3.5-turbo"),
    GPT4("gpt-4"); // Add new model
}
```

### Code Quality
- Unit tests for all layers
- Mock external dependencies
- Input validation and error handling
- AI response quality validation

## Security
- Spring Security enabled
- API key management via environment variables
- Input validation and sanitization
- Global exception handling

## Monitoring & Observability
- Structured error responses
- Retry mechanism enabled
- Comprehensive logging
- Health checks available

## Dependencies

### Main Dependencies
- `spring-boot-starter-web`: Web framework
- `spring-boot-starter-security`: Security
- `langchain4j-spring-boot-starter`: AI integration
- `langchain4j-open-ai`: OpenAI integration
- `springdoc-openapi-starter-webmvc-ui`: API documentation

### Test Dependencies
- `spring-boot-starter-test`: Testing framework
- `spring-security-test`: Security testing

## Troubleshooting

### Common Issues

1. **OpenAI API Key Issues**
   - Ensure `OPENAI_API_KEY` environment variable is set
   - Verify API key is valid and has sufficient credits

2. **City Not Found**
   - Check if city is defined in `City.java` enum
   - Ensure city name matches exactly (case-sensitive)

3. **AI Response Validation Failures**
   - Check AI response quality validation rules
   - Verify prompt templates in `PromptCollection.java`

### Logs
Application logs provide detailed information about:
- API requests and responses
- AI model interactions
- External API calls
- Validation failures

## Contributing
1. Fork the repository
2. Create a feature branch
3. Add tests for new functionality
4. Ensure all tests pass
5. Submit a pull request

## License
This project is licensed under the MIT License.