import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  private baseUrl = 'http://localhost:8080/users'; // Backend URL for user operations

  constructor(private http: HttpClient) { }

  addFavoriteLocation(location: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/favorite-locations`, { location });
  }

  removeFavoriteLocation(location: string): Observable<any> {
    return this.http.delete(`${this.baseUrl}/favorite-locations`, { body: { location } });
  }

  getFavoriteLocations(): Observable<string[]> {
    return this.http.get<string[]>(`${this.baseUrl}/favorite-locations`);
  }

  updateTemperatureUnit(unit: string): Observable<any> {
    return this.http.put(`${this.baseUrl}/preferences/temperature-unit`, { unit });
  }

  updateWindSpeedUnit(unit: string): Observable<any> {
    return this.http.put(`${this.baseUrl}/preferences/wind-speed-unit`, { unit });
  }

  getTemperatureUnit(): Observable<string> {
    return this.http.get(`${this.baseUrl}/preferences/temperature-unit`, { responseType: 'text' });
  }

  getWindSpeedUnit(): Observable<string> {
    return this.http.get(`${this.baseUrl}/preferences/wind-speed-unit`, { responseType: 'text' });
  }
}