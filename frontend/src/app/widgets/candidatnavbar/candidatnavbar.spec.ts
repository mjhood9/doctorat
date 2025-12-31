import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Candidatnavbar } from './candidatnavbar';

describe('Candidatnavbar', () => {
  let component: Candidatnavbar;
  let fixture: ComponentFixture<Candidatnavbar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Candidatnavbar]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Candidatnavbar);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
