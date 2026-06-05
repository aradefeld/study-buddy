import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import {
  StudySetDetail,
  StudySetSummary,
  TermRequest,
} from '../models/study-set.model';

export interface CreateStudySetRequest {
  title: string;
  description?: string;
  terms: TermRequest[];
}

@Injectable({ providedIn: 'root' })
export class StudySetService {
  private readonly http = inject(HttpClient);
  private readonly api = 'http://localhost:8080/api/sets';

  getAll(): Observable<StudySetSummary[]> {
    return this.http.get<StudySetSummary[]>(this.api);
  }

  getById(id: number): Observable<StudySetDetail> {
    return this.http.get<StudySetDetail>(`${this.api}/${id}`);
  }

  create(body: CreateStudySetRequest): Observable<StudySetDetail> {
    return this.http.post<StudySetDetail>(this.api, body);
  }
}