import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class WeatherService {
  private baseUrl = 'http://localhost:8080/weather'; // Backend URL for weather operations

  constructor(private http: HttpClient) { }

  getCurrentWeatherByCity(city: string): Observable<any> {
    return this.http.get(`${this.baseUrl}`, { params: new HttpParams().set('city', city) });
  }

  getCurrentWeatherByCoordinates(lat: number, lon: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/coordinates`, { params: new HttpParams().set('lat', lat).set('lon', lon) });
  }

  getForecastByCity(city: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/forecast`, { params: new HttpParams().set('city', city) });
  }

  getAlertsByCoordinates(lat: number, lon: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/alerts`, { params: new HttpParams().set('lat', lat).set('lon', lon) });
  }

  getHistoricalWeatherByCity(city: string, startDate: string, endDate: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/history/city`, { params: new HttpParams().set('city', city).set('startDate', startDate).set('endDate', endDate) });
  }

  getHistoricalWeatherByCoordinates(lat: number, lon: number, startDate: string, endDate: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/history/coordinates`, { params: new HttpParams().set('lat', lat).set('lon', lon).set('startDate', startDate).set('endDate', endDate) });
  }
}