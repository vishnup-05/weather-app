import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-forecast-display',
  templateUrl: './forecast-display.component.html',
  styleUrls: ['./forecast-display.component.css']
})
export class ForecastDisplayComponent {
  @Input() forecasts: any[] = []; // Input property to receive forecast data
}