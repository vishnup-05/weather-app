import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { FormsModule } from '@angular/forms'; // Import FormsModule

import { AppComponent } from './app.component';
import { LoginComponent } from './components/login/login.component';
import { RegisterComponent } from './components/register/register.component'; // Corrected import path
import { DashboardComponent } from './components/dashboard/dashboard.component'; // Corrected import path
import { WeatherDisplayComponent } from './components/weather-display/weather-display.component';
import { ForecastDisplayComponent } from './components/forecast-display/forecast-display.component';
import { AlertsDisplayComponent } from './components/alerts-display/alerts-display.component';
import { HistoricalWeatherDisplayComponent } from './components/historical-weather-display/historical-weather-display.component';

import { JwtInterceptor } from './interceptors/jwt.interceptor';

@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    RegisterComponent,
    DashboardComponent,
    WeatherDisplayComponent,
    ForecastDisplayComponent,
    AlertsDisplayComponent,
    HistoricalWeatherDisplayComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule // Add FormsModule here
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: JwtInterceptor, multi: true }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }