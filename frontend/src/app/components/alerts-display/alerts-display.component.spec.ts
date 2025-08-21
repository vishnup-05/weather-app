import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AlertsDisplayComponent } from './alerts-display.component';

describe('AlertsDisplayComponent', () => {
  let component: AlertsDisplayComponent;
  let fixture: ComponentFixture<AlertsDisplayComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [AlertsDisplayComponent]
    });
    fixture = TestBed.createComponent(AlertsDisplayComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
