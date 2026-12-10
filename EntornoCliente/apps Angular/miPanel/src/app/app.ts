import { Component } from '@angular/core';
import { Contador } from './components/contador/contador';
import { Reloj } from './components/reloj/reloj';
@Component({
  selector: 'app-root',
  imports: [Contador, Reloj],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  mostrarReloj = true;
  alternarReloj() {
    this.mostrarReloj = !this.mostrarReloj;
  }
}