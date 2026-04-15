import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Engineer {
  id?: number;
  username: string;
  password?: string;
  email: string;
  firstName: string;
  lastName: string;
  experience: number;
  dateOfBirth: string;
}

@Injectable({
  providedIn: 'root'
})
export class EngineerService {

  private apiUrl = 'http://localhost:8089/aiops/admin/engineers';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Engineer[]> {
    return this.http.get<Engineer[]>(this.apiUrl);
  }

  create(engineer: Engineer): Observable<Engineer> {
    return this.http.post<Engineer>(this.apiUrl, engineer);
  }

  delete(id: number) {
    return this.http.delete(`${this.apiUrl}/${id}`);
  }
}