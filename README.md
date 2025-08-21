# WeatherAppUi

This project was generated with [Angular CLI](https://github.com/angular/angular-cli) version 16.2.0.

## Development server

Run `ng serve` for a dev server. Navigate to `http://localhost:4200/`. The application will automatically reload if you change any of the source files.

## Code scaffolding

Run `ng generate component component-name` to generate a new component. You can also use `ng generate directive|pipe|service|class|guard|interface|enum|module`.

## Build

Run `ng build` to build the project. The build artifacts will be stored in the `dist/` directory.

## Running unit tests

Run `ng test` to execute the unit tests via [Karma](https://karma-runner.github.io).

## Running end-to-end tests

Run `ng e2e` to execute the end-to-end tests via a platform of your choice. To use this command, you need to first add a package that implements end-to-end testing capabilities.

## Further help

To get more help on the Angular CLI use `ng help` or go check out the [Angular CLI Overview and Command Reference](https://angular.io/cli) page.


# How to Run the Frontend Application:

1.  **Ensure you have Node.js and npm installed.**
2.  **Navigate to the `frontend` directory** in your terminal:
    ```bash
    cd D:\Projects\GeminiCLI_PR\weather-app\frontend
    ```
3.  **Install dependencies (if you haven't already or if there are new ones):**
    ```bash
    npm install
    ```
4.  **Run the Angular development server:**
    ```bash
    ng serve --open
    ```
    This will compile the application and open it in your default web browser, usually at `http://localhost:4200/`.

**Important Notes:**
*   **Backend Server**: Ensure your backend Spring Boot application is running (`mvn spring-boot:run` in the `backend` directory) before starting the frontend, as the frontend will try to communicate with it.
*   **API Key and JWT Secret**: Remember to configure your OpenWeatherMap API key and JWT secret in the backend's `application.properties` file as instructed previously.