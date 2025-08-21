import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-alerts-display',
  templateUrl: './alerts-display.component.html',
  styleUrls: ['./alerts-display.component.css']
})
export class AlertsDisplayComponent {
  @Input() alerts: any[] = []; // Input property to receive alerts data
}