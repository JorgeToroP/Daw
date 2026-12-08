import { Component, signal } from '@angular/core';

import { Contador } from './components/contador/contador';
import { Reloj } from './components/reloj/reloj';

@Component({
  imports: [Contador, Reloj],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  mostrarReloj = true;
  alternarReloj() {
    this.mostrarReloj = !this.mostrarReloj;
  }
}
