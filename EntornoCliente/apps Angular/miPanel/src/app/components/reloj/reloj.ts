import { Component, OnInit, OnDestroy, signal } from '@angular/core';

@Component({
  selector: 'app-reloj',
  imports: [],
  templateUrl: './reloj.html',
  styleUrl: './reloj.css'
})
export class Reloj implements OnInit, OnDestroy {
  hora = signal('');
  intervalo: any;

  ngOnInit(): void {
    console.log('Reloj creado: arranco el intervalo');
    this.actualizar();
    this.intervalo = setInterval(() => this.actualizar(), 1000);
  }

  ngOnDestroy(): void {
    console.log('Reloj destruido: paro el intervalo');
    clearInterval(this.intervalo);
  }

  actualizar() {
    this.hora.set(new Date().toLocaleTimeString());
  }
}