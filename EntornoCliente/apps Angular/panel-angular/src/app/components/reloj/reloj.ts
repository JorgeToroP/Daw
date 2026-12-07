import { Component, OnInit, OnDestroy, signal } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-reloj',
  styleUrl: './reloj.css',
  templateUrl: './reloj.html',
})
export class Reloj implements OnInit, OnDestroy {
  // signal: avisa a Angular cada vez que cambia la hora
  hora = signal('');
  private intervalo: any;

  constructor() {
    console.log('1. constructor del Reloj');
  }

  ngOnInit(): void {
    console.log('2. ngOnInit: arranco el reloj');
    this.actualizar();
    this.intervalo = setInterval(() => this.actualizar(), 1000);
  }

  ngOnDestroy(): void {
    console.log('3. ngOnDestroy: paro el reloj');
    clearInterval(this.intervalo);
  }

  private actualizar() {
    this.hora.set(new Date().toLocaleTimeString('es-ES'));
  }
}
