# Taller 01 · Android nativo y realidad aumentada

**Josué Patiño** · Escuela Politécnica Nacional · Desarrollo de Aplicaciones Móviles  
23 de diciembre de 2026

[Video de la prueba en el emulador](https://github.com/jossuer1/camara_3d/raw/refs/heads/main/evidencias/demo.mp4) · [APK Saludo EPN](apk/Nativa-debug.apk) · [APK Hello AR](apk/HelloAR-debug.apk)

## Resultados

| Aplicación | Prueba | Evidencia |
|---|---|---|
| [Saludo EPN](Nativa) | Compilación, instalación, ingreso de texto, saludo y navegación a la postal | [Gradle](evidencias/Nativa.txt) |
| [EPN AR](HelloAR) | Compilación e instalación correctas. Falló la creación de la sesión de cámara en el AVD | [Gradle](evidencias/HelloAR.txt) · [Logcat final](evidencias/prueba-final.txt) |

<img src="evidencias/inicio.png" width="22%" alt="Pantalla inicial"> <img src="evidencias/saludo.png" width="22%" alt="Saludo generado"> <img src="evidencias/postal.png" width="22%" alt="Segunda pantalla"> <img src="evidencias/helloar.png" width="22%" alt="Diagnóstico personalizado de Hello AR">

## Entorno y ejecución

Se utilizó Android Studio Rabbit 1 (2026.2.1), su JDK integrado 25.0.3, Gradle Wrapper 9.6.1, Android Gradle Plugin 9.3.1 y Kotlin 2.3.20. Ambos proyectos usan API mínima 24 y compilan para API 37. El equipo cuenta con Build Tools 36.0.0 y Platform Tools 37.0.1. [Registro del SDK, JDK y dispositivo detectado por ADB](evidencias/entorno.txt).

1. Clonar este repositorio. Abrir por separado **Nativa** y **HelloAR** en Android Studio. Seleccionar el JDK integrado para Gradle y sincronizar cada proyecto.
2. En SDK Manager comprobar la plataforma 37, Build Tools y Platform Tools. Iniciar el AVD o conectar por USB un teléfono con depuración habilitada. Comprobar el estado con adb devices -l.
3. Seleccionar el módulo app y pulsar Run. En PowerShell también se pueden generar ambos APK desde la raíz, con JAVA_HOME y ANDROID_HOME configurados.

~~~powershell
.\Nativa\gradlew.bat -p Nativa assembleDebug
.\HelloAR\gradlew.bat -p HelloAR assembleDebug
adb install -r apk/Nativa-debug.apk
adb install -r apk/HelloAR-debug.apk
~~~

Gradle deja cada compilación en app/build/outputs/apk/debug/app-debug.apk dentro del proyecto respectivo. La carpeta apk contiene las copias evaluadas.

### Saludo EPN

La actividad única de Kotlin utiliza Compose BOM 2025.10.01, Material 3, Activity Compose 1.11.0 y Navigation Compose 2.9.5. La ilustración vectorial representa los Andes. Escribir un nombre, pulsar **Crear saludo**, abrir **Ver postal** y regresar con **Volver**. El botón de creación se habilita cuando hay texto distinto de espacios. El estado se conserva al navegar.

### Hello AR y evidencia alternativa

Se adaptó el [ejemplo oficial de Google](https://github.com/google-ar/arcore-android-sdk/tree/a56a896df693ff71080fb7e27469cdc0569da613/samples/hello_ar_kotlin) con ARCore 1.58.0 y el lector OBJ 0.4.0. Se conserva la [licencia](HelloAR/LICENSE). Se actualizaron Gradle, AGP y Kotlin para compilar con el entorno disponible. Varias descargas se interrumpieron por errores TLS y se reintentaron.

**Cambios visibles.** El título incluye el nombre del estudiante. Los [mensajes de búsqueda y colocación](HelloAR/app/src/main/res/values/strings.xml) ahora guían al usuario en español. Si falla la sesión, aparece un [aviso personalizado](evidencias/helloar.png) con el error y una indicación para revisar el servicio AR.

**Prueba realizada.** ADB detectó emulator-5554, un Medium Phone x86_64 con API 37 y cámara posterior VirtualScene. Se instaló Google Play Services for AR 1.58 para emulador y se concedió el permiso de cámara. La [primera ejecución](evidencias/diagnostico.txt) registró un fallo al crear las cámaras y un exceso de variables uniformes del shader. Se redujo de 32 a 16 el número de muestras del filtro de iluminación. En la prueba final se mostró el aviso de sesión fallida. El registro sigue indicando un fallo al crear las cámaras. No se verificaron el plano ni el anclaje 3D.

**Cómo reproducir la experiencia en un equipo compatible.** Verificar el [modelo de teléfono](https://developers.google.com/ar/devices) y actualizar Google Play Services for AR o seguir la [guía oficial del emulador](https://developers.google.com/ar/develop/java/emulator). Abrir EPN AR, permitir la cámara y moverla lentamente sobre una mesa iluminada con textura. ARCore combina puntos visuales y movimiento para estimar la posición del dispositivo y detectar planos. Al tocar la superficie, la aplicación proyecta un rayo desde la pantalla, selecciona una intersección válida y crea un ancla. El ejemplo dibuja el modelo pawn.obj respecto a esa ancla. Al desplazarse alrededor de la mesa, el objeto debería conservar su posición respecto a la superficie.

### Prueba en mi Infinix HOT 30

Instalé y abrí EPN AR en mi **Infinix HOT 30 con Android 13**. La aplicación solicitó instalar o actualizar Servicios de Google Play para RA. Al abrir la ficha en Google Play, vi que el servicio solo estaba disponible para otros dispositivos vinculados a mi cuenta.

El HOT 30 no figura en la [lista oficial de dispositivos compatibles con ARCore](https://developers.google.com/ar/devices). Sin el servicio requerido, no pude iniciar la sesión de realidad aumentada ni probar la detección de planos y el anclaje 3D en mi teléfono.

Los otros teléfonos vinculados a mi cuenta pertenecen a la empresa donde trabajo. No tengo autorización para usarlos en actividades académicas.

| Solicitud de actualización | Inicio de sesión fallido | Disponibilidad en Google Play |
|---|---|---|
| [![EPN AR solicita actualizar el servicio](evidencias/infinix-solicitud.png)](evidencias/infinix-solicitud.png) | [![EPN AR indica que falta el servicio](evidencias/infinix-sesion.png)](evidencias/infinix-sesion.png) | [![Google Play ofrece el servicio solo para otros dispositivos](evidencias/infinix-play.png)](evidencias/infinix-play.png) |

## Preguntas de reflexión

1. **¿Qué diferencia hay entre Android nativo, Flutter e Ionic?** En Android nativo usé Kotlin y Compose y accedí directamente al SDK. Flutter usa Dart y su propio sistema de widgets. Ionic emplea tecnologías web y puede acceder a funciones nativas mediante Capacitor. Estos dos últimos permiten compartir más código entre plataformas.
2. **¿Qué hacen Gradle y el SDK?** Gradle organiza las tareas, resuelve dependencias y coordina la compilación y el empaquetado. El SDK aporta las API de Android y herramientas para construir, instalar y depurar la aplicación.
3. **¿Qué sensores utiliza la RA?** La cámara identifica rasgos visuales, el acelerómetro mide aceleraciones y el giroscopio mide la rotación. Algunos dispositivos también aportan profundidad.
4. **¿Qué función cumple ARCore?** Estima la posición y orientación de la cámara, identifica superficies, calcula la iluminación y actualiza las anclas para mantener los objetos alineados con el entorno.
5. **¿Qué aplicación empresarial desarrollaría?** Un catálogo de mobiliario que permita colocar escritorios a escala en una oficina antes de comprarlos. El cliente podría comparar distribuciones y comprobar el espacio de circulación.
