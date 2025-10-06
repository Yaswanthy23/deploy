import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CustTransHistComponent } from './cust-trans-hist.component';

describe('CustTransHistComponent', () => {
  let component: CustTransHistComponent;
  let fixture: ComponentFixture<CustTransHistComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CustTransHistComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CustTransHistComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
