import { ComponentFixture, TestBed } from '@angular/core/testing';

import { HistoricalWeatherDisplayComponent } from './historical-weather-display.component';

describe('HistoricalWeatherDisplayComponent', () => {
  let component: HistoricalWeatherDisplayComponent;
  let fixture: ComponentFixture<HistoricalWeatherDisplayComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [HistoricalWeatherDisplayComponent]
    });
    fixture = TestBed.createComponent(HistoricalWeatherDisplayComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
