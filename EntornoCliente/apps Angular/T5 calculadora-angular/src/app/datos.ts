import { signal } from '@angular/core';

// Una signal COMPARTIDA: la puede usar cualquier componente que la importe
export const resultado = signal(0);
