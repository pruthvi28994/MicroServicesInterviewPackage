import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MatlibComponent } from './matlib.component';

describe('MatlibComponent', () => {
  let component: MatlibComponent;
  let fixture: ComponentFixture<MatlibComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MatlibComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MatlibComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
