import { Routes } from '@angular/router';
import { BlankComponent } from './layouts/blank/blank.component';
import { FullComponent } from './layouts/full/full.component';
import { EngineerComponent } from './components/engineer/engineer.component';
export const routes: Routes = [

  // ✅ DEFAULT → LOGIN
  {
    path: '',
    redirectTo: '/authentication/login',
    pathMatch: 'full',
  },

  // ✅ LAYOUT AUTH (login/register)
  {
    path: '',
    component: BlankComponent,
    children: [
      {
        path: 'authentication',
        loadChildren: () =>
          import('./pages/authentication/authentication.routes')
            .then((m) => m.AuthenticationRoutes),
      },
    ],
  },

  // ✅ LAYOUT APP (dashboard)
  {
    path: '',
    component: FullComponent,
    children: [
      {
        path: 'dashboard',
        loadChildren: () =>
          import('./pages/pages.routes').then((m) => m.PagesRoutes),
      },
      {
        path: 'ui-components',
        loadChildren: () =>
          import('./pages/ui-components/ui-components.routes')
            .then((m) => m.UiComponentsRoutes),
      },
      {
        path: 'extra',
        loadChildren: () =>
          import('./pages/extra/extra.routes')
            .then((m) => m.ExtraRoutes),
      },
      {
  path: 'engineers',
  component: EngineerComponent , 
  canActivate: [ () => {const role = localStorage.getItem('role');
        if (role === 'ADMIN') {
          return true;
        }

        return false;
      }
    ]
    },
    ],
  },

  // ❌ fallback
  {
    path: '**',
    redirectTo: 'authentication/login',
  },
];