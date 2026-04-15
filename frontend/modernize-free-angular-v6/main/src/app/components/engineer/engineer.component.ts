import { Component, OnInit } from '@angular/core';
import { EngineerService, Engineer } from 'src/app/services/engineer.service';
import { FormGroup, FormControl, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-engineers',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './engineer.component.html',
  styleUrls: ['./engineer.component.scss']
})
export class EngineerComponent implements OnInit {

  engineers: Engineer[] = [];
  showModal = false; // ✅ controle popup

  form = new FormGroup({
    username: new FormControl('', Validators.required),
    password: new FormControl('', Validators.required),
    email: new FormControl('', Validators.required),
    firstName: new FormControl(''),
    lastName: new FormControl(''),
    experience: new FormControl(0),
    dateOfBirth: new FormControl('')
  });

  constructor(private service: EngineerService) {}

  ngOnInit() {
    this.load();
  }

  load() {
    this.service.getAll().subscribe(res => {
      this.engineers = res;
    });
  }

  openModal() {
    this.showModal = true;
  }

  closeModal() {
    this.showModal = false;
    this.form.reset();
  }

  create() {
    if (this.form.invalid) return;

    this.service.create(this.form.value as Engineer).subscribe(() => {
      this.load();
      this.closeModal();
    });
  }

  delete(id: number) {
    this.service.delete(id).subscribe(() => this.load());
  }
}