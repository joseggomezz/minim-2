# Exam Rush – EETAC Edition

> **Segundo mínimo de DSA – Foro de la comunidad (Jose).**
> Este repositorio es una copia del proyecto del grupo ([tucantas/ExamRush](https://github.com/tucantas/ExamRush))
> con la funcionalidad del foro añadida. La explicación está en la sección
> [Segundo mínimo: foro](#segundo-mínimo-foro) al final del README.

Proyecto de grupo de DSA (EETAC). El backend está hecho con **Jersey + Grizzly + Swagger**,
sin Spring, con las clases y la lógica hechas a mano.

| Carpeta | Qué hay |
|---|---|
| `backend/` | API REST (paquete `edu.upc.dsa`) y sus tests |
| `webapp/` | Páginas web (HTML + JavaScript separado en `webapp/js/`) y Swagger UI |
| `android/` | App Android (Java + Retrofit) |
| `unity/` | Juego en Unity (scripts C#) con mapa de niveles; va dentro de la app de Android |
| `deploy/` | Servicio de systemd y script para actualizar el servidor de producción (dsa4) |
| `docs/` | Contrato de la API, ORM, despliegue y reparto del trabajo |

## El juego: niveles

Cada nivel es el examen de una asignatura, en un sitio de la uni y cada vez más difícil:

| Nivel | Asignatura | Escenario | Un 10 son | Tiempo | Distracciones | Para aprobar |
|---|---|---|---|---|---|---|
| 1 | IO | Mesa de ping pong | 300 puntos | 45 s | 25 % | 5 |
| 2 | PP | Cafetería de la uni | 400 puntos | 43 s | 32 % | 5 |
| 3 | SO | Biblioteca | 500 puntos | 40 s | 40 % | 5 |
| 4 | DSA | Pasillo antes de entrar a clase | 650 puntos | 38 s | 48 % | 5 |
| 5 | EA | Aula de examen | 800 puntos | 35 s | 55 % | 6 |

- Libro +10 puntos, distracción −5. Dentro de cada partida todo cae cada vez más rápido.
- Nota = puntos / (puntos del 10) × 10, máximo 10. Estrellas: ★ con un 5, ★★ con un 7, ★★★ con un 9.
- Al aprobar un nivel se desbloquea el siguiente (los bloqueados salen con 🔒).
- Monedas al acabar: nota × (nivel + 2). Con ellas se compran ventajas en la tienda.
- Antes de cada nivel se elige una ventaja (café +10 s, apuntes libros ×2, cuaderno escudo) y se gasta.

La dificultad está en el backend (`GET /niveles`), y Android y Unity la leen de ahí.

## Base de datos (MariaDB)

Todos los datos (jugadores, tienda, inventario, partidas y progreso) se guardan en **MariaDB**.
Antes de arrancar el servidor por primera vez, o después de actualizar el repositorio:

```bash
sudo mariadb < backend/db/schema.sql     # Windows: abrir schema.sql en HeidiSQL y ejecutarlo (▶)
```

Se puede ejecutar las veces que haga falta: no borra datos, solo crea lo que falte. Más detalles en [docs/ORM.md](docs/ORM.md).

## Arrancar el backend y la web

1. Arrancar MariaDB y ejecutar `backend/db/schema.sql` (ver arriba).
2. Abrir la carpeta `backend/` en IntelliJ (detecta el `pom.xml`).
3. Ejecutar `backend/src/main/java/edu/upc/dsa/Main.java` (botón ▶),
   o desde la raíz del repo: `./start_server.sh` (Windows: `start_server.bat`).
4. Abrir en el navegador:
   - Web: <http://localhost:8080/>
   - Swagger: <http://localhost:8080/swagger/>
   - API: <http://localhost:8080/dsaApp/>

Tests: desde `backend/`, `mvn test`. Usan la base de datos `examrush_test` (no tocan los datos de verdad);
sin MariaDB los tests que la necesitan salen como *skipped*.

## Arrancar Android

Abrir `android/` con Android Studio. La app llama al servidor de la asignatura,
`http://dsa4.upc.edu/dsaApp/` (ver [docs/DESPLIEGUE.md](docs/DESPLIEGUE.md)), tanto en el móvil como en el emulador.
Para probar contra el backend del propio ordenador desde el emulador, cambiar `BASE_URL` en `ApiClient.java`
por `http://10.0.2.2:8080/dsaApp/`.

El juego de Unity va **dentro de la app**: antes de compilar, en Unity, **Exam Rush → Exportar para la app de Android**
(ver [unity/README.md](unity/README.md)). Sin exportarlo, la app funciona igual con el mapa de niveles hecho en Android.

## Servidor de producción (dsa4)

`http://dsa4.upc.edu/` (web) · `http://dsa4.upc.edu/swagger/` · API `http://dsa4.upc.edu/dsaApp/`.
Está instalado como servicio para que esté siempre encendido; para actualizarlo: `bash deploy/actualizar.sh`.
Todo en [docs/DESPLIEGUE.md](docs/DESPLIEGUE.md).

## Estructura del backend

```
backend/src/main/java/edu/upc/dsa/
├── Main.java                  Arranca Grizzly, la API (/dsaApp) y la web (../webapp)
├── MyExceptionMapper.java     Errores no controlados -> JSON {status, mensaje}
├── domain/
│   ├── models/                Jugador, Objeto, Inventario, Partida, Nivel, Progreso
│   ├── repository/            ExamRushManager (interfaz) + ExamRushManagerImpl (Singleton) + Niveles (reglas)
│   ├── requests/              Lo que recibe la API (RegistroRequest, LoginRequest, ...)
│   └── to/                    Lo que devuelve la API (JugadorTO sin contraseña, ProgresoTO, RankingTO, ErrorTO, ...)
├── exceptions/                Una excepción por cada error, con su código HTTP
├── services/                  Servicios REST con anotaciones de Swagger (+ CorsFilter)
├── db/DBUtils.java            Conexión JDBC a MariaDB
├── orm/                       ORM: Session (CRUD + transacciones), FactorySession, dao/ (un DAO por tabla) y util/
└── util/                      PasswordUtils (SHA-256) y Validaciones (validaciones de servidor)
```

Los datos se guardan en **MariaDB** a través del ORM propio con DAO: ver [docs/ORM.md](docs/ORM.md).
Despliegue en la máquina de producción: [docs/DESPLIEGUE.md](docs/DESPLIEGUE.md).
Las rutas de la API están en [docs/API.md](docs/API.md).

## GitHub Actions

`.github/workflows/backend.yml` arranca un MariaDB, ejecuta `schema.sql` y `mvn test` en `backend/`;
`android.yml` compila la app en cada push.

## Segundo mínimo: foro

**Ejercicio:** implementar un foro en el que se muestren los mensajes de los usuarios.

### Qué está implementado
- **T2 – Backend:** nueva ruta `GET /dsaApp/forum` (clase `ForoService`). Es una ruta *dummy*, como pide
  el enunciado: no usa la base de datos, devuelve tres mensajes fijos con el formato
  `[{"message": "...", "user": "...", "date": "..."}]` y escribe en la consola
  `GET /forum: se pide la lista de mensajes del foro`. El modelo de la respuesta es `MensajeForoTO`.
  Se puede probar desde Swagger.
- **T1 – Android:** nueva pantalla `ForumActivity`, a la que se entra con el botón **Foro** del menú
  principal (con la sesión iniciada). Hace la petición `GET forum` con Retrofit (`ApiService.forum()`)
  y enseña cada mensaje con su usuario y su fecha. Mientras carga sale el diálogo de "Conectando…" y,
  si falla la conexión, un aviso.

### Qué funciona
- La ruta responde con la lista de mensajes y se ve el mensaje en la consola del servidor.
- La app compila y la pantalla del foro carga los mensajes desde la API.

### Qué queda pendiente
- Guardar los mensajes en MariaDB y poder escribir mensajes nuevos desde la app (`POST /forum`).
  No se pedía en este mínimo: ahora los mensajes son fijos.

### Cómo probarlo
1. Arrancar el backend (`Main.java`) y abrir <http://localhost:8080/swagger/> → **forum** → *Try it out*.
2. Para la app en el emulador contra el backend local, cambiar en `ApiClient.java` la `BASE_URL`
   por `http://10.0.2.2:8080/dsaApp/` (por defecto apunta al servidor dsa4).
3. Iniciar sesión en la app y pulsar **Foro**.

### Evidencias
Capturas en `docs/capturas/`:

**`GET /forum` en Swagger** (código 200 con los mensajes del foro):

![GET /forum en Swagger](docs/capturas/swagger-forum.png)

Pendientes de añadir: `android-foro.png` (pantalla del foro en la app) y `consola-forum.png`
(mensaje en la consola del servidor).
