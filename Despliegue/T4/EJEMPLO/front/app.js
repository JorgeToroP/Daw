const boton = document.getElementById("boton-cargar");
const estado = document.getElementById("estado");
const resultado = document.getElementById("resultado");

// El cliente está en Apache (puerto 80), pero esta URL apunta a Tomcat
// (puerto 8080). Son orígenes diferentes y por eso Tomcat habilita CORS.
const URL_API = "http://localhost:8080/api-curso/datos.json";

async function cargarInformacion() {
    estado.textContent = "Consultando el servidor Tomcat...";

    try {
        const respuesta = await fetch(URL_API);

        if (!respuesta.ok) {
            throw new Error(`Error HTTP: ${respuesta.status}`);
        }

        const datos = await respuesta.json();

        document.getElementById("titulo-curso").textContent = datos.curso;
        document.getElementById("profesor").textContent = datos.profesor;
        document.getElementById("aula").textContent = datos.aula;
        document.getElementById("alumnos").textContent = datos.alumnosMatriculados;

        const lista = document.getElementById("lista-temas");
        lista.innerHTML = "";

        datos.temas.forEach(tema => {
            const elemento = document.createElement("li");
            elemento.textContent = tema;
            lista.appendChild(elemento);
        });

        resultado.classList.remove("oculto");
        estado.textContent = "Datos recibidos correctamente desde Tomcat.";
    } catch (error) {
        resultado.classList.add("oculto");
        estado.textContent = `No se pudieron recuperar los datos: ${error.message}`;
        console.error(error);
    }
}

boton.addEventListener("click", cargarInformacion);
