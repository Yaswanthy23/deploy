import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CustomerTranscationComponent } from './customer-transcation.component';

describe('CustomerTranscationComponent', () => {
  let component: CustomerTranscationComponent;
  let fixture: ComponentFixture<CustomerTranscationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CustomerTranscationComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CustomerTranscationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
