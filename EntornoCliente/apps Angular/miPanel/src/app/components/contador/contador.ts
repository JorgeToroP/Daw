import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-contador',
  styleUrl: './contador.css',
  templateUrl: './contador.html',
})
export class Contador {
  valor=0;
  sumar() {
    this.valor++;
  }
  restar() {
    this.valor--;
  }
  reiniciar() {
    this.valor=0;
  }
}
