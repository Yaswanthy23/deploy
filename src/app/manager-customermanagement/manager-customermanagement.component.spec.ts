import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManagerCustomermanagementComponent } from './manager-customermanagement.component';

describe('ManagerCustomermanagementComponent', () => {
  let component: ManagerCustomermanagementComponent;
  let fixture: ComponentFixture<ManagerCustomermanagementComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManagerCustomermanagementComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ManagerCustomermanagementComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
