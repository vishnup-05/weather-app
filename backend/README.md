# Backend Functional Requirements (Spring Boot)

## Weather Data API Integration
- Connect and fetch real-time weather data from external providers (e.g., OpenWeatherMap, Weatherstack).
- Parse and process weather API responses in a standardized format.

## RESTful Endpoints
- Expose endpoints for querying weather by city name, latitude/longitude, or user profile.
- Endpoints for current weather, daily/weekly forecast, and severe weather alerts.

## User Management (Optional)
- Registration, login, and authentication (JWT or OAuth).
- Store favorite locations per user.
- Manage user preferences (units: Celsius/Fahrenheit, wind speed, etc.).

## Error Handling
- Gracefully handle invalid city/location input.
- Return appropriate errors (e.g., 404 for city not found, 500 for service unavailable).

## Caching (Optional)
- Cache frequent weather requests to reduce load and improve performance.

## Historical Data (Optional)
- Store and retrieve historical weather data for analytics or display.

## Notifications (Optional)
- Push notifications for severe weather alerts (requires integration with notification services).


# How to Run the Backend Application:

1.  **Ensure you have Maven and Java 17 installed.**
2.  **Navigate to the `backend` directory** in your terminal:
    ```bash
    cd D:\Projects\GeminiCLI_PR\weather-app\backend
    ```
3.  **Run the application using Maven Spring Boot plugin**:
    ```bash
    mvn spring-boot:run
    ```
    The application will start on `http://localhost:8080`.

# How to Test the Implemented Functionalities:

You can use tools like Postman, Insomnia, or `curl` to test the endpoints.

**1. User Registration:**
*   **Endpoint**: `POST http://localhost:8080/register`
*   **Body (JSON)**:
    ```json
    {
        "username": "testuser",
        "password": "password"
    }
    ```
*   **Expected Response**: `User registered successfully`

**2. User Authentication (Login):**
*   **Endpoint**: `POST http://localhost:8080/authenticate`
*   **Body (JSON)**:
    ```json
    {
        "username": "testuser",
        "password": "password"
    }
    ```
*   **Expected Response**: A JSON object containing a JWT token:
    ```json
    {
        "token": "eyJhbGciOiJIUzI1NiJ9..."
    }
    ```
    *   **Important**: Copy this token. You will need it for authenticated requests.

**3. Get Current Weather by City (Authenticated):**
*   **Endpoint**: `GET http://localhost:8080/weather?city=London`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN` (Replace `YOUR_JWT_TOKEN` with the token obtained from login)
*   **Expected Response**: JSON object with weather data (e.g., `{"description":"clear sky","temperature":15.0}`).

**4. Get Current Weather by Coordinates (Authenticated):**
*   **Endpoint**: `GET http://localhost:8080/weather/coordinates?lat=51.5074&lon=0.1278`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Expected Response**: JSON object with weather data.

**5. Get Weather Forecast by City (Authenticated):**
*   **Endpoint**: `GET http://localhost:8080/weather/forecast?city=London`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Expected Response**: JSON array of forecast data.

**6. Get Severe Weather Alerts by Coordinates (Authenticated):**
*   **Endpoint**: `GET http://localhost:8080/weather/alerts?lat=51.5074&lon=0.1278`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Expected Response**: JSON array of alert data (might be empty if no alerts).

**7. Add Favorite Location (Authenticated):**
*   **Endpoint**: `POST http://localhost:8080/users/favorite-locations`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Body (JSON)**:
    ```json
    {
        "location": "Paris"
    }
    ```
*   **Expected Response**: `Favorite location added successfully.`

**8. Get Favorite Locations (Authenticated):**
*   **Endpoint**: `GET http://localhost:8080/users/favorite-locations`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Expected Response**: JSON array of favorite locations (e.g., `["Paris"]`).

**9. Update Temperature Unit (Authenticated):**
*   **Endpoint**: `PUT http://localhost:8080/users/preferences/temperature-unit`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Body (JSON)**:
    ```json
    {
        "unit": "FAHRENHEIT"
    }
    ```
*   **Expected Response**: `Temperature unit updated successfully.`

**10. Get Temperature Unit (Authenticated):**
*   **Endpoint**: `GET http://localhost:8080/users/preferences/temperature-unit`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Expected Response**: `FAHRENHEIT` (or `CELSIUS` if not changed).

**11. Get Historical Weather by City (Authenticated):**
*   **Endpoint**: `GET http://localhost:8080/weather/history/city?city=London&startDate=2023-01-01T00:00:00&endDate=2023-12-31T23:59:59`
*   **Headers**:
    *   `Authorization: Bearer YOUR_JWT_TOKEN`
*   **Expected Response**: JSON array of historical weather data (will contain data only if you made requests for London within the specified date range).

**Important Notes:**
*   **OpenWeatherMap API Key**: Remember to replace `YOUR_API_KEY` in `backend/src/main/resources/application.properties` with your actual OpenWeatherMap API key.
*   **JWT Secret**: Remember to replace `your_jwt_secret_key_replace_this_with_a_strong_secret` in `backend/src/main/resources/application.properties` with a strong, unique secret key.
*   **H2 Console**: You can access the H2 console at `http://localhost:8080/h2-console` to view the database. Use `jdbc:h2:mem:weatherappdb` as the JDBC URL, `sa` as username, and an empty password.