import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Encadrentnavbar } from './encadrentnavbar';

describe('Encadrentnavbar', () => {
  let component: Encadrentnavbar;
  let fixture: ComponentFixture<Encadrentnavbar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Encadrentnavbar]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Encadrentnavbar);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
