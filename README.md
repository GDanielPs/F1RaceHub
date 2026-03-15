F1RaceHub 🏎️

Aplicación móvil desarrollada en Android Studio con Java que permite consultar información básica de la Fórmula 1 en tiempo real. La app muestra la clasificación actual de pilotos, la próxima carrera del calendario y una cuenta regresiva hasta el evento.

⸻

📱 Descripción del proyecto

F1RaceHub es una aplicación Android que combina interfaz gráfica, múltiples pantallas y consumo de una API externa para mostrar información actualizada de Fórmula 1.

El usuario primero se registra indicando su nombre, país y equipo favorito. Posteriormente la aplicación muestra una pantalla principal personalizada donde se puede consultar:
	•	Clasificación actual de pilotos
	•	Próxima carrera del campeonato
	•	Cuenta regresiva hasta la carrera
	•	Información visual de los equipos

⸻

🚀 Funcionalidades principales
	•	Animación inicial de un carro de Fórmula 1
	•	Registro de usuario (nombre, país y equipo favorito)
	•	Pantalla de confirmación del registro
	•	Pantalla principal personalizada
	•	Consulta de datos desde una API de Fórmula 1
	•	Tabla dinámica de pilotos utilizando RecyclerView
	•	Cuenta regresiva en tiempo real para la próxima carrera
	•	Visualización de logos de equipos
	•	Botón para cerrar la aplicación

⸻

🧱 Estructura de la aplicación

La aplicación está organizada en diferentes Activities, cada una representando una pantalla.

MainActivity

Pantalla inicial que muestra una animación de un carro de Fórmula 1 antes de comenzar el registro.

RegisterActivity

Pantalla donde el usuario ingresa:
	•	Nombre
	•	País
	•	Equipo favorito

Los datos se envían a la siguiente pantalla mediante Intents.

SuccessActivity

Muestra los datos ingresados por el usuario junto con el logo del equipo seleccionado y permite acceder a la pantalla principal.

HomeActivity

Pantalla principal donde se muestran:
	•	Datos del usuario
	•	Próxima carrera
	•	Cuenta regresiva
	•	Tabla de clasificación de pilotos

⸻

🔌 Consumo de API

La aplicación obtiene información de Fórmula 1 mediante una API pública.

Los datos se reciben en formato JSON y se procesan dentro de la aplicación para extraer:
	•	Nombre del piloto
	•	Posición en el campeonato
	•	Puntos
	•	Equipo del piloto
	•	Próxima carrera

Para realizar las solicitudes HTTP se utilizó la librería Volley.

⸻

📊 RecyclerView

La clasificación de pilotos se muestra utilizando RecyclerView, que permite mostrar listas dinámicas de forma eficiente.

Para esto se implementaron:
	•	Driver.java → Modelo de datos del piloto
	•	DriverAdapter.java → Conecta los datos con la interfaz
	•	driver_item.xml → Diseño visual de cada fila de la tabla

Cada fila muestra:
	•	Posición
	•	Logo del equipo
	•	Nombre del piloto
	•	Puntos del campeonato

⸻

⏱ Cuenta regresiva

La aplicación calcula el tiempo restante para la próxima carrera utilizando un CountDownTimer, que actualiza el tiempo cada segundo y muestra:
	•	Días
	•	Horas
	•	Minutos
	•	Segundos

⸻

🛠 Tecnologías utilizadas
	•	Android Studio
	•	Java
	•	XML Layouts
	•	RecyclerView
	•	Volley (HTTP Requests)
	•	JSON Parsing
	•	Git y GitHub

⸻

📂 Estructura del proyecto

app
 ├─ java/com/example/f1racehub
 │   ├─ MainActivity.java
 │   ├─ RegisterActivity.java
 │   ├─ SuccessActivity.java
 │   ├─ HomeActivity.java
 │   ├─ Driver.java
 │   └─ DriverAdapter.java
 │
 ├─ res/layout
 │   ├─ activity_main.xml
 │   ├─ activity_register.xml
 │   ├─ activity_success.xml
 │   ├─ activity_home.xml
 │   └─ driver_item.xml
 │
 └─ res/drawable
     └─ logos de equipos y circuitos


⸻

👨‍💻 Autor

Daniel Patiño
UMB

Proyecto desarrollado como actividad académica para la asignatura de Desarrollo de Aplicaciones Móviles.

⸻

📌 Notas

Este proyecto tiene fines educativos y demuestra cómo integrar:
	•	interfaz gráfica
	•	múltiples actividades
	•	consumo de APIs
	•	listas dinámicas en Android

para construir una aplicación móvil funcional.
