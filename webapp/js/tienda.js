const jugador = requerirLogin();

function mostrarJugador() {
  if (jugador) {
    document.querySelector('#jugador').textContent = `Jugador: ${jugador.nombre} · Saldo: ${jugador.saldo}`;
  }
}

async function cargarTienda() {
  try {
    // Saldo actualizado desde el servidor (por si ha cambiado en otra página o en Android)
    Object.assign(jugador, await llamarApi(`/jugadores/${jugador.id}`));
    guardarJugador(jugador);
    mostrarJugador();
    const objetos = await llamarApi('/tienda/objetos');
    const tabla = document.querySelector('#objetos');
    tabla.replaceChildren();
    for (const objeto of objetos) {
      const fila = document.createElement('tr');
      for (const valor of [objeto.id, objeto.nombre, objeto.descripcion || '', objeto.ventaja || '—', objeto.precio, objeto.existencias]) {
        const celda = document.createElement('td');
        celda.textContent = valor;
        fila.append(celda);
      }
      const accion = document.createElement('td');
      const comprar = document.createElement('button');
      comprar.type = 'button';
      comprar.textContent = 'Comprar 1';
      comprar.disabled = !jugador || objeto.existencias < 1 || jugador.saldo < objeto.precio;
      if (objeto.existencias < 1) comprar.textContent = 'Agotado';
      else if (jugador && jugador.saldo < objeto.precio) comprar.title = 'No tienes saldo suficiente';
      comprar.addEventListener('click', () => movimiento(objeto.id, false));
      accion.append(comprar);
      fila.append(accion);
      tabla.append(fila);
    }
    if (jugador) await cargarInventario();
  } catch (error) {
    mostrarMensaje(textoError(error));
  }
}

async function cargarInventario() {
  const inventario = await llamarApi(`/jugadores/${jugador.id}/inventario`);
  const lista = document.querySelector('#inventario');
  lista.replaceChildren();
  if (!inventario.length) lista.textContent = 'Todavía no tienes objetos.';
  for (const item of inventario) {
    const li = document.createElement('li');
    li.append(document.createTextNode(`${item.nombreObjeto}: ${item.cantidad} `));
    const devolver = document.createElement('button');
    devolver.type = 'button';
    devolver.textContent = 'Devolver 1';
    devolver.addEventListener('click', () => movimiento(item.objetoId, true));
    li.append(devolver);
    lista.append(li);
  }
}

async function movimiento(objetoId, devolver) {
  if (!jugador) {
    mostrarMensaje('Inicia sesión antes de realizar esta operación.');
    return;
  }
  try {
    const ruta = devolver ? '/tienda/devoluciones' : '/tienda/compras';
    const resultado = await enviarJson(ruta, { jugadorId: jugador.id, objetoId: Number(objetoId), cantidad: 1 });
    Object.assign(jugador, resultado.jugador);
    guardarJugador(jugador);
    mostrarJugador();
    mostrarMensaje(resultado.mensaje);
    await cargarTienda();
  } catch (error) {
    mostrarMensaje(textoError(error));
  }
}

if (jugador) {
  mostrarJugador();
  document.querySelector('#recargar').addEventListener('click', cargarTienda);
  cargarTienda();
}
