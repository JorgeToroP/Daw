# Tema 4 · Tercer ejemplo con Angular: Panel con Contador y Reloj

Práctica guiada para clase. Un componente padre (`App`) muestra dos hijos: un **Contador** con botones y un **Reloj** que se puede ocultar.

Repasa del tema 4: crear componentes con la CLI, anidar componentes standalone, estilos globales frente a estilos de componente y ciclo de vida (`constructor`, `ngOnInit`, `ngOnDestroy`).

Probado con Angular 22 (`ng build` correcto y comportamiento comprobado en el navegador).

---

## Paso 1 · Crear el proyecto

```bash
ng new panel-angular
cd panel-angular
ng serve -o
```

Respuestas: **CSS** · SSR **No** · herramientas de IA **None**.
Si el puerto 4200 está ocupado: `ng serve -o --port 4201`.

Deja `ng serve` abierto: cada vez que guardes, el navegador se recarga solo.

## Paso 2 · Generar los dos componentes

En **otra** terminal, dentro de `panel-angular`:

```bash
ng g c components/contador --skip-tests
ng g c components/reloj --skip-tests
```

Cada uno crea una carpeta con `.ts` (lógica), `.html` (vista) y `.css` (estilo solo de ese componente).

## Paso 3 · Estilos globales

`src/styles.css` (afecta a toda la aplicación):

```css
/* Estilos GLOBALES: afectan a todos los componentes */
body {
  margin: 0;
  font-family: Arial, sans-serif;
  background-color: #f4f4f4;
}

.tarjeta {
  padding: 20px;
  border-radius: 8px;
  text-align: center;
}

.numero {
  font-size: 48px;
  font-weight: bold;
  margin: 10px 0;
}

button {
  font-size: 16px;
  padding: 6px 14px;
  margin: 0 4px;
  cursor: pointer;
}
```

## Paso 4 · Contador: la lógica

`src/app/components/contador/contador.ts`

```ts
import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-contador',
  styleUrl: './contador.css',
  templateUrl: './contador.html',
})
export class Contador {
  valor = 0;

  sumar()     { this.valor++; }
  restar()    { this.valor--; }
  reiniciar() { this.valor = 0; }
}
```

## Paso 5 · Contador: vista y estilo

`contador.html`

```html
<div class="tarjeta">
  <h2>Contador</h2>
  <p class="numero">{{ valor }}</p>
  <button (click)="restar()">-1</button>
  <button (click)="reiniciar()">0</button>
  <button (click)="sumar()">+1</button>
</div>
```

`contador.css`

```css
/* Estos estilos SOLO afectan al componente Contador */
.tarjeta {
  border: 2px solid #c8102e;
  background-color: #fdecee;
}

h2 {
  color: #c8102e;
}
```

- `{{ valor }}` pinta el valor de la propiedad.
- `(click)="sumar()"` ejecuta el método al pulsar.
- `.tarjeta` también está en `styles.css`: aquí solo se añade el color. No afecta al Reloj.

## Paso 6 · Reloj: la lógica con ciclo de vida

`src/app/components/reloj/reloj.ts`

```ts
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
```

- `constructor`: solo prepara el objeto.
- `ngOnInit`: se ejecuta una vez al aparecer el componente; arranca el temporizador.
- `ngOnDestroy`: se ejecuta al desaparecer; para el temporizador (sin esto habría una fuga de memoria).
- `signal`: Angular 22 crea los proyectos *zoneless*. Un cambio dentro de `setInterval` no repinta la vista si es una propiedad normal; la signal avisa a Angular. Se lee con paréntesis: `hora()`.

## Paso 7 · Reloj: vista y estilo

`reloj.html`

```html
<div class="tarjeta">
  <h2>Reloj</h2>
  <p class="numero">{{ hora() }}</p>
</div>
```

`reloj.css`

```css
/* Estos estilos SOLO afectan al componente Reloj */
.tarjeta {
  border: 2px solid #1e3a5f;
  background-color: #e8eef6;
}

h2 {
  color: #1e3a5f;
}
```

## Paso 8 · El padre importa a sus hijos

`src/app/app.ts`

```ts
import { Component } from '@angular/core';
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
```

Standalone: los hijos se declaran en `imports: [ ]` del propio componente padre, sin `AppModule`.

## Paso 9 · La plantilla y el estilo del padre

`src/app/app.html` (borra todo el contenido de ejemplo y deja solo esto)

```html
<header>
  <h1>Mi panel en Angular</h1>
  <button (click)="alternarReloj()">
    {{ mostrarReloj ? 'Ocultar' : 'Mostrar' }} reloj
  </button>
</header>

<main class="panel">
  <app-contador></app-contador>

  @if (mostrarReloj) {
    <app-reloj></app-reloj>
  }
</main>
```

`src/app/app.css`

```css
header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #333;
  color: white;
  padding: 10px 20px;
}

.panel {
  display: flex;
  gap: 20px;
  padding: 20px;
}

/* Las etiquetas de los hijos son elementos del padre:
   aquí hacemos que cada una ocupe la mitad del panel */
app-contador,
app-reloj {
  flex: 1;
}
```

## Paso 10 · Probar y ver el ciclo de vida

1. Pulsa **+1** tres veces: el contador marca 3.
2. El reloj cambia cada segundo.
3. Abre la consola (F12) y pulsa **Ocultar reloj** y luego **Mostrar reloj**. Verás:

```
1. constructor del Reloj
2. ngOnInit: arranco el reloj
3. ngOnDestroy: paro el reloj
1. constructor del Reloj
2. ngOnInit: arranco el reloj
```

`@if` no esconde el componente: lo **destruye** y, al volver, crea uno nuevo. El Contador nunca aparece en la consola porque no se destruye.

## Errores típicos

| Síntoma | Causa |
|---|---|
| `'app-reloj' is not a known element` | Falta `Reloj` en `imports: [ ]` de `app.ts` o su `import` arriba |
| La hora no se mueve | Propiedad normal en vez de signal, o `{{ hora }}` sin paréntesis |
| No aparece ngOnDestroy en consola | Falta `implements OnDestroy` o el nombre del método está mal escrito |
| Las tarjetas salen estrechas | Falta `app-contador, app-reloj { flex: 1; }` en `app.css` |

## Retos

1. **De 5 en 5**: añade los botones -5 y +5 al Contador.
2. **Fecha bajo la hora**: añade una signal `fecha` al Reloj con `toLocaleDateString('es-ES')`.
3. **Botón para el contador**: copia la idea de `mostrarReloj` para ocultar también el Contador.
4. **Un tercer hijo**: genera un componente `Saludo` con su propia tarjeta verde y añádelo al panel.

## Ejecutar la solución incluida

```bash
cd panel-angular
npm install
ng serve -o
```
