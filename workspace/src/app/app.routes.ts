import { Routes } from '@angular/router';
import { RxjsDemoComponent } from './rxjs-demo/rxjs-demo.component';
import { PipesDemoComponent } from './pipes-demo/pipes-demo.component';
import { HomeComponent } from './home/home.component';
import { NotFoundComponent } from './error/not-found/not-found.component';
import { AuthGuardService } from './service/auth-guard.service';
import { LoginComponent } from './security/login/login.component';
import { NgrxDemoComponent } from './ngrx/ngrx-demo/ngrx-demo.component';

export const routes: Routes = [
    {
        path: '', component: HomeComponent
    },
    {
        path: 'rxjs-demo', component: RxjsDemoComponent, canActivate: [AuthGuardService]
    },
    {
        path: 'pipes-demo', component: PipesDemoComponent,canActivate: [AuthGuardService]
    },
    {
        path: 'login', component: LoginComponent
    },
    {
        path: 'ngrx-demo', component: NgrxDemoComponent, canActivate: []
    },
    {
        path: 'register', loadComponent: () => import('./security/register/register.component').then(m => m.RegisterComponent)
    },
    {
        path: 'mat-lib', loadChildren:() => import('./matlib/matlib.component').then(m => m.MatlibComponent)
    },
    {
        path: '**', component: NotFoundComponent
    }

];
