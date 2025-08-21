import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-historical-weather-display',
  templateUrl: './historical-weather-display.component.html',
  styleUrls: ['./historical-weather-display.component.css']
})
export class HistoricalWeatherDisplayComponent {
  @Input() historicalData: any[] = []; // Input property to receive historical weather data
}