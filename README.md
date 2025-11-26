Mi Presentación App
Aplicación Android nativa desarrollada en Kotlin que presenta información personal, permite la navegación entre múltiples pantallas y cuenta con un formulario de contacto con validaciones completas.
Descripción del Proyecto
Mi Presentación App es una aplicación móvil para Android que cumple con los siguientes requisitos:

Pantalla principal con logo y navegación
Pantalla de presentación personal con información del usuario
Formulario de contacto con validaciones completas
Navegación entre Activities mediante Intents explícitos
Diseño responsive con ConstraintLayout
Estilos personalizados y paleta de colores propia


Características Principales
1. Pantalla Principal (MainActivity2)

Logo de la aplicación
Título y subtítulo de bienvenida
Botón para navegar a la pantalla de presentación

2. Pantalla de Presentación (PresentationActivity)

Información personal del usuario:

Nombre: Carlos Martínez López
Edad: 25 años
Descripción: Estudiante de 2º DAM apasionado por el desarrollo Android


Diseño con CardView para mejor presentación visual
Botón para acceder al formulario de contacto

3. Pantalla de Formulario (FormularioActivity)

Campos de entrada:

Nombre: Campo de texto para nombre completo
Correo Electrónico: Campo con validación de formato
Mensaje: Campo multilínea para mensajes largos


Sistema de validaciones completo
Feedback visual mediante Toast y TextView
ScrollView para compatibilidad con teclado

Validaciones Implementadas
El formulario incluye las siguientes validaciones:
1. Campos No Vacíos

Verifica que todos los campos contengan información
Muestra mensaje de error en el campo específico
Coloca el foco automáticamente en el campo vacío

2. Formato de Email

Utiliza Patterns.EMAIL_ADDRESS de Android
Valida que el email tenga formato correcto (ej: usuario@dominio.com)
Rechaza formatos inválidos como usuario@, @dominio.com, etc.

3. Longitud Mínima del Mensaje

Requiere al menos 10 caracteres en el mensaje
Evita envíos de mensajes demasiado cortos o sin contenido útil

4. Feedback al Usuario

Errores: Muestra mensajes en rojo directamente en los campos con .error
Toast: Notificaciones emergentes con información específica del error
TextView de confirmación: Muestra resumen completo de los datos enviados

🛠️ Tecnologías Utilizadas

Lenguaje: Kotlin
SDK mínimo: API 24 (Android 7.0)
Layouts: XML con ConstraintLayout

Estructura del Proyecto
MiPresentacionApp/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/mipresentacionapp/
│   │   │   │   ├── MainActivity2.kt
│   │   │   │   ├── PresentationActivity.kt
│   │   │   │   └── FormularioActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── activity_presentation.xml
│   │   │   │   │   └── activity_formulario.xml
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   ├── styles.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── mipmap/
│   │   │   │       └── ic_launcher
│   │   │   └── AndroidManifest.xml
│   │   └── build.gradle.kts
│   └── build.gradle.kts
└── README.md

Instalación y Ejecución
Requisitos Previos

Android Studio Hedgehog (2023.1.1) o superior
JDK 17 o superior
SDK de Android con API 24 o superior
Emulador Android o dispositivo físico

Pasos para ejecutar el proyecto:

Clonar o descargar el proyecto

bash   git clone [URL-del-repositorio]
O descarga el ZIP y extráelo.

Abrir el proyecto en Android Studio

Abre Android Studio
Selecciona File → Open
Navega hasta la carpeta del proyecto
Haz clic en OK


Sincronizar dependencias

Android Studio detectará automáticamente el proyecto
Espera a que termine el proceso de sincronización (Gradle Sync)
Si aparece el mensaje "Sync Now", haz clic en él


Limpiar y compilar el proyecto

Ve a Build → Clean Project
Luego Build → Make Project (o presiona Ctrl + F9)


Ejecutar la aplicación

Conecta un dispositivo Android o inicia un emulador
Haz clic en el botón (Run) o presiona Shift + F10
Selecciona el dispositivo donde quieres ejecutar la app

Diseño y Estilos
Paleta de Colores

Primary: #6200EE (Púrpura)
Primary Dark: #3700B3 (Púrpura oscuro)
Accent: #03DAC5 (Turquesa)
Background: #F5F5F5 (Gris claro)
Text Primary: #212121 (Negro)
Text Secondary: #757575 (Gris)

Estilos Personalizados

TitleText: Títulos principales (28sp, bold)
SubtitleText: Subtítulos (20sp, bold)
BodyText: Texto normal (16sp, con espaciado)
PrimaryButton: Botones con color primario

Navegación
La aplicación utiliza Intents explícitos para la navegación entre Activities:
kotlin// Ejemplo de navegación desde MainActivity2 a PresentationActivity
val intent = Intent(this, PresentationActivity::class.java)
startActivity(intent)
Flujo de navegación:
MainActivity2 
    ↓ [Botón "Ver mi Presentación"]
PresentationActivity
    ↓ [Botón "Contactar Conmigo"]
FormularioActivity
    ↓ [Botón "Enviar Mensaje" + Validaciones]
Confirmación mostrada

Autor
Alejandro García Salmerón
Estudiante de 2º DAM
