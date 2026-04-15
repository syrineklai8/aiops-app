import { Component } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { RouterModule } from '@angular/router';
import { MaterialModule } from 'src/app/material.module';
import { FormsModule } from '@angular/forms';
import { ReactiveFormsModule } from '@angular/forms';
import { AuthService } from 'src/app/services/AuthService ';

@Component({
  selector: 'app-side-login',
  standalone: true,
  imports: [RouterModule, MaterialModule, FormsModule, ReactiveFormsModule],
  templateUrl: './side-login.component.html',
})
export class AppSideLoginComponent {

  errorMessage = '';

  constructor(
    private router: Router,
    private authService: AuthService
  ) {}

  form = new FormGroup({
    uname: new FormControl('', [Validators.required]),
    password: new FormControl('', [Validators.required]),
  });

  get f() {
    return this.form.controls;
  }

  submit() {
  if (this.form.invalid) return;

  const loginData = {
    username: this.form.value.uname!,
    password: this.form.value.password!
  };

  // ✅ reset ancien user
  this.authService.logout();

  this.authService.login(loginData).subscribe({
    next: (res) => {
      console.log('LOGIN SUCCESS', res);

      // ✅ sauvegarde complète
      this.authService.saveAuth(res);

      this.router.navigate(['/dashboard']);
    },
    error: (err) => {
      console.error(err);
      this.errorMessage = 'Username ou password incorrect';
    }
  });
}
}