import { Component } from '@angular/core';
import { Calculadora } from './components/calculadora/calculadora';
import { Resultado } from './components/resultado/resultado';

@Component({
  imports: [Calculadora, Resultado],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {}
