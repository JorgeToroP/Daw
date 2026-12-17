import { Component } from '@angular/core';
import { resultado } from '../../datos';

@Component({
  imports: [],
  selector: 'app-resultado',
  styleUrl: './resultado.css',
  templateUrl: './resultado.html',
})
export class Resultado {
  resultado = resultado; // la guardamos en la clase para usarla en el HTML
}
