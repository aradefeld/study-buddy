import { RouterLink } from '@angular/router';
import { Component, inject, OnInit, signal } from '@angular/core';
import { StudySetSummary } from '../../../core/models/study-set.model';
import { StudySetService } from '../../../core/services/study-set.service';

@Component({
  selector: 'app-set-list',
  templateUrl: './set-list.component.html',
  styleUrls: ['./set-list.component.scss'],
  imports: [RouterLink],
})
export class SetListComponent implements OnInit {
  private readonly studySetService = inject(StudySetService);

  sets = signal<StudySetSummary[]>([]);

  ngOnInit(): void {
    this.studySetService.getAll().subscribe({
      next: (sets) => this.sets.set(sets),
      error: (err) => console.error('Failed to load sets', err),
    });
  }
}