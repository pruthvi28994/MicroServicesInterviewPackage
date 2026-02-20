import { Component } from '@angular/core';
import { CamelCasePipe } from '../pipes/camel-case.pipe';
import { BootstrapComponent } from "../bootstrap/bootstrap.component";

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CamelCasePipe, BootstrapComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.scss'
})
export class HomeComponent {

}
