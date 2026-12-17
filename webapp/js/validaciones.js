// Validaciones de cliente de los formularios.
// Son las MISMAS reglas que comprueba el servidor (edu.upc.dsa.util.Validaciones):
// el cliente avisa al usuario antes de enviar y el servidor vuelve a comprobarlo
// por si alguien se salta la web y llama a la API directamente.
const REGLAS = {
  nombre: { patron: /^[A-Za-zÀ-ÿ0-9 ]{2,30}$/, mensaje: 'El nombre debe tener entre 2 y 30 letras, números o espacios.' },
  email: { patron: /^[^\s@]{1,64}@[^\s@]+\.[^\s@]{2,}$/, mensaje: 'Escribe un email válido (ejemplo: nombre@correo.com).' },
  password: { patron: /^(?=.*[A-Za-z])(?=.*\d).{6,30}$/, mensaje: 'La contraseña debe tener entre 6 y 30 caracteres, con al menos una letra y un número.' }
};

// Marca un campo como correcto o incorrecto y escribe el error debajo.
function marcarCampo(input, error) {
  let aviso = input.parentElement.querySelector('.error-campo');
  if (!aviso) {
    aviso = document.createElement('span');
    aviso.className = 'error-campo';
    input.parentElement.append(aviso);
  }
  aviso.textContent = error ? ' ' + error : '';
  input.classList.toggle('invalido', Boolean(error));
  return !error;
}

function validarCampo(input, regla) {
  const valor = input.value.trim();
  if (!valor) return marcarCampo(input, 'Este campo es obligatorio.');
  return marcarCampo(input, REGLAS[regla].patron.test(valor) ? '' : REGLAS[regla].mensaje);
}

function validarIguales(input, otro) {
  if (!input.value) return marcarCampo(input, 'Repite la contraseña.');
  return marcarCampo(input, input.value === otro.value ? '' : 'Las contraseñas no coinciden.');
}
