const formulario = document.querySelector('#registro');
const campos = {
  nombre: formulario.elements.nombre,
  email: formulario.elements.email,
  password: formulario.elements.password,
  password2: formulario.elements.password2
};

function validarFormulario() {
  const resultados = [
    validarCampo(campos.nombre, 'nombre'),
    validarCampo(campos.email, 'email'),
    validarCampo(campos.password, 'password'),
    validarIguales(campos.password2, campos.password)
  ];
  return resultados.every(Boolean);
}

// Validación en directo al salir de cada campo
campos.nombre.addEventListener('blur', () => validarCampo(campos.nombre, 'nombre'));
campos.email.addEventListener('blur', () => validarCampo(campos.email, 'email'));
campos.password.addEventListener('blur', () => validarCampo(campos.password, 'password'));
campos.password2.addEventListener('blur', () => validarIguales(campos.password2, campos.password));

formulario.addEventListener('submit', async (event) => {
  event.preventDefault();
  if (!validarFormulario()) {
    mostrarMensaje('Revisa los campos marcados en rojo.');
    return;
  }
  const datos = {
    nombre: campos.nombre.value.trim(),
    email: campos.email.value.trim(),
    password: campos.password.value,
    password2: campos.password2.value
  };
  try {
    const jugador = await enviarJson('/usuarios/registro', datos);
    mostrarMensaje(`Cuenta creada para ${jugador.nombre}. Ya puedes iniciar sesión.`);
    formulario.reset();
  } catch (error) {
    mostrarMensaje(textoError(error));
  }
});
