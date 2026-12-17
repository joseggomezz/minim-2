// Si ya hay sesión iniciada no hace falta volver a hacer login
const destino = new URLSearchParams(location.search).get('volver') || 'tienda.html';
const paginaDestino = /^[a-z]+\.html$/.test(destino) ? destino : 'tienda.html';
if (jugadorActual()) location.replace(paginaDestino);

const formulario = document.querySelector('#login');
const email = formulario.elements.email;
const password = formulario.elements.password;

email.addEventListener('blur', () => validarCampo(email, 'email'));

formulario.addEventListener('submit', async (event) => {
  event.preventDefault();
  const emailOk = validarCampo(email, 'email');
  const passwordOk = marcarCampo(password, password.value ? '' : 'Escribe tu contraseña.');
  if (!emailOk || !passwordOk) {
    mostrarMensaje('Revisa los campos marcados en rojo.');
    return;
  }
  try {
    const jugador = await enviarJson('/usuarios/login', { email: email.value.trim(), password: password.value });
    guardarJugador(jugador);
    location.href = paginaDestino;
  } catch (error) {
    mostrarMensaje(textoError(error));
  }
});
