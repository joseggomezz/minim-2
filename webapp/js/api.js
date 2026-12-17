// Funciones comunes que usan todas las páginas.
// La API está en el mismo servidor que la web, en /dsaApp.
const API = '/dsaApp';

async function llamarApi(ruta, opciones = {}) {
  const respuesta = await fetch(API + ruta, opciones);
  const texto = await respuesta.text();
  const datos = texto ? JSON.parse(texto) : null;
  if (!respuesta.ok) {
    throw new Error((datos && datos.mensaje) || 'Error ' + respuesta.status + ' en la API.');
  }
  return datos;
}

function enviarJson(ruta, cuerpo) {
  return llamarApi(ruta, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(cuerpo)
  });
}

function jugadorActual() {
  return JSON.parse(sessionStorage.getItem('jugador') || 'null');
}

function guardarJugador(jugador) {
  sessionStorage.setItem('jugador', JSON.stringify(jugador));
}

function mostrarMensaje(texto) {
  document.querySelector('#mensaje').textContent = texto;
}

function textoError(error) {
  return error.message || 'No se pudo conectar con la API.';
}

// ---- Sesión: páginas interiores protegidas ----
// Si alguien escribe directamente tienda.html o perfil.html sin haber hecho login,
// se le manda al login y, al entrar, vuelve a la página que quería.
function requerirLogin() {
  const jugador = jugadorActual();
  if (!jugador || !jugador.id) {
    const pagina = location.pathname.split('/').pop() || 'index.html';
    location.replace('login.html?volver=' + encodeURIComponent(pagina));
    return null;
  }
  return jugador;
}

function cerrarSesion() {
  sessionStorage.removeItem('jugador');
  location.href = 'login.html';
}

// Cualquier enlace con id="salir" cierra la sesión
document.addEventListener('DOMContentLoaded', () => {
  const salir = document.querySelector('#salir');
  if (salir) salir.addEventListener('click', (event) => { event.preventDefault(); cerrarSesion(); });
});
