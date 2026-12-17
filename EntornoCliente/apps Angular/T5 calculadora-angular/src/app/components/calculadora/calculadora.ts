import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { resultado } from '../../datos';

@Component({
  imports: [FormsModule],
  selector: 'app-calculadora',
  styleUrl: './calculadora.css',
  templateUrl: './calculadora.html',
})
export class Calculadora {
  numero1 = 0;
  numero2 = 0;

  sumar()       { resultado.set(this.numero1 + this.numero2); }
  restar()      { resultado.set(this.numero1 - this.numero2); }
  multiplicar() { resultado.set(this.numero1 * this.numero2); }
  dividir()     { resultado.set(this.numero1 / this.numero2); }
}
