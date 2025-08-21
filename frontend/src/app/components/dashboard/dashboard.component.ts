import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { UserService } from '../../services/user.service';
import { WeatherService } from '../../services/weather.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  username: string | null = null;
  favoriteLocations: string[] = [];
  newFavoriteLocation: string = '';
  temperatureUnit: string = '';
  windSpeedUnit: string = '';
  selectedTemperatureUnit: string = '';
  selectedWindSpeedUnit: string = '';

  currentWeather: any;
  forecastData: any[] = [];
  alertsData: any[] = [];
  historicalWeatherData: any[] = [];

  city: string = '';
  lat: number | null = null;
  lon: number | null = null;
  startDate: string = '';
  endDate: string = '';

  constructor(
    private authService: AuthService,
    private userService: UserService,
    private weatherService: WeatherService,
    private router: Router
  ) { }

  ngOnInit(): void {
    if (!this.authService.isLoggedIn()) {
      this.router.navigate(['/login']);
      return;
    }
    this.username = localStorage.getItem('username'); // Assuming username is stored after login
    this.loadFavoriteLocations();
    this.loadUserPreferences();
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  loadFavoriteLocations(): void {
    this.userService.getFavoriteLocations().subscribe(
      locations => {
        this.favoriteLocations = locations;
      },
      error => {
        console.error('Error loading favorite locations:', error);
      }
    );
  }

  addFavoriteLocation(): void {
    if (this.newFavoriteLocation) {
      this.userService.addFavoriteLocation(this.newFavoriteLocation).subscribe(
        () => {
          this.loadFavoriteLocations();
          this.newFavoriteLocation = '';
        },
        error => {
          console.error('Error adding favorite location:', error);
        }
      );
    }
  }

  removeFavoriteLocation(location: string): void {
    this.userService.removeFavoriteLocation(location).subscribe(
      () => {
        this.loadFavoriteLocations();
      },
      error => {
        console.error('Error removing favorite location:', error);
      }
    );
  }

  loadUserPreferences(): void {
    this.userService.getTemperatureUnit().subscribe(
      unit => {
        this.temperatureUnit = unit;
        this.selectedTemperatureUnit = unit;
      },
      error => {
        console.error('Error loading temperature unit:', error);
      }
    );
    this.userService.getWindSpeedUnit().subscribe(
      unit => {
        this.windSpeedUnit = unit;
        this.selectedWindSpeedUnit = unit;
      },
      error => {
        console.error('Error loading wind speed unit:', error);
      }
    );
  }

  updateTemperatureUnit(): void {
    this.userService.updateTemperatureUnit(this.selectedTemperatureUnit).subscribe(
      () => {
        this.temperatureUnit = this.selectedTemperatureUnit;
      },
      error => {
        console.error('Error updating temperature unit:', error);
      }
    );
  }

  updateWindSpeedUnit(): void {
    this.userService.updateWindSpeedUnit(this.selectedWindSpeedUnit).subscribe(
      () => {
        this.windSpeedUnit = this.selectedWindSpeedUnit;
      },
      error => {
        console.error('Error updating wind speed unit:', error);
      }
    );
  }

  // Weather data fetching methods
  getWeatherByCity(): void {
    if (this.city) {
      this.weatherService.getCurrentWeatherByCity(this.city).subscribe(
        data => {
          this.currentWeather = data;
        },
        error => {
          console.error('Error fetching current weather by city:', error);
          this.currentWeather = null;
        }
      );
    }
  }

  getWeatherByCoordinates(): void {
    if (this.lat !== null && this.lon !== null) {
      this.weatherService.getCurrentWeatherByCoordinates(this.lat, this.lon).subscribe(
        data => {
          this.currentWeather = data;
        },
        error => {
          console.error('Error fetching current weather by coordinates:', error);
          this.currentWeather = null;
        }
      );
    }
  }

  getForecast(): void {
    if (this.city) {
      this.weatherService.getForecastByCity(this.city).subscribe(
        data => {
          this.forecastData = data;
        },
        error => {
          console.error('Error fetching forecast:', error);
          this.forecastData = [];
        }
      );
    }
  }

  getAlerts(): void {
    if (this.lat !== null && this.lon !== null) {
      this.weatherService.getAlertsByCoordinates(this.lat, this.lon).subscribe(
        data => {
          this.alertsData = data;
        },
        error => {
          console.error('Error fetching alerts:', error);
          this.alertsData = [];
        }
      );
    }
  }

  getHistoricalWeatherByCity(): void {
    if (this.city && this.startDate && this.endDate) {
      this.weatherService.getHistoricalWeatherByCity(this.city, this.startDate, this.endDate).subscribe(
        data => {
          this.historicalWeatherData = data;
        },
        error => {
          console.error('Error fetching historical weather by city:', error);
          this.historicalWeatherData = [];
        }
      );
    }
  }

  getHistoricalWeatherByCoordinates(): void {
    if (this.lat !== null && this.lon !== null && this.startDate && this.endDate) {
      this.weatherService.getHistoricalWeatherByCoordinates(this.lat, this.lon, this.startDate, this.endDate).subscribe(
        data => {
          this.historicalWeatherData = data;
        },
        error => {
          console.error('Error fetching historical weather by coordinates:', error);
          this.historicalWeatherData = [];
        }
      );
    }
  }
}