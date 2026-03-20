# Tutor DREMDR - App Android

## Contexto del Proyecto
App Android nativa (Kotlin + Jetpack Compose) que reemplaza la interfaz WhatsApp del tutor médico DREMDR.
El backend ya existe en el repo `rcalejo/tutor-dremdr` (FastAPI + ChromaDB con RAG sobre 210 videos + 31 capítulos de libros).

## Estado Actual (2026-03-20)
Se creó la estructura base del proyecto pero **faltan pantallas por completar**:

### Archivos YA creados:
- `build.gradle.kts` (root + app) - Configuración Gradle con dependencias
- `AndroidManifest.xml` - Permisos y actividad principal
- `MainActivity.kt` - Entry point con Compose
- `navigation/TutorNavHost.kt` - Navegación entre pantallas (Home, Module, Quiz, Chat)
- `data/models/Models.kt` - Data classes (Module, QuizQuestion, ChatMessage, etc.)
- `data/api/TutorApi.kt` + `ApiClient.kt` - Retrofit client para el backend
- `data/ModulesData.kt` - 6 módulos UC12 hardcodeados como fallback
- `ui/theme/Theme.kt` - Material3 theme
- `ui/screens/HomeScreen.kt` - Pantalla principal con lista de módulos

### Archivos que FALTAN por crear:
- `ui/screens/ModuleScreen.kt` - Pantalla de detalle de módulo (opciones: Quiz, Chat, Videos)
- `ui/screens/QuizScreen.kt` - Preguntas múltiple opción interactivas con feedback
- `ui/screens/ChatScreen.kt` - Chat con el tutor RAG
- `ui/components/VideoPlayer.kt` - Componente ExoPlayer para embeber videos
- `ui/components/QuizOption.kt` - Componente de opción múltiple con animación
- `app/src/main/res/values/themes.xml` - Theme XML para splash/compat
- `app/src/main/res/mipmap-*/ic_launcher.png` - Iconos de la app
- `app/proguard-rules.pro` - Reglas ProGuard

## Arquitectura
```
App Android (Kotlin + Jetpack Compose)
  ↕ HTTPS/REST (Retrofit)
Backend existente (api_server.py en tutor-dremdr)
  ↕
ChromaDB + books + videos (RAG)
```

## Stack Tecnológico
- **Kotlin** + **Jetpack Compose** (UI declarativa)
- **Retrofit + OkHttp** (HTTP)
- **kotlinx.serialization** (JSON)
- **ExoPlayer/Media3** (video player)
- **Coil** (imágenes)
- **Navigation Compose** (navegación)
- **Material3** (design system)

## Endpoints del Backend (por implementar en tutor-dremdr)
- `GET /api/modules` → Lista de módulos
- `GET /api/question?modulo=X&disciplina=Y` → Genera pregunta múltiple opción
- `POST /api/chat` → Chat con tutor RAG (body: {pregunta, modulo, disciplina})

## Módulos UC12 DREMDR 2026
1. **Biología del Desarrollo** (G, H, F)
2. **Sistema Digestivo** (H, F, B)
3. **Nutrición y Metabolismo** (B)
4. **Sistema Endócrino** (H, F, B)
5. **Sistema Renal** (H, F)
6. **Sistema Reproductor** (H, F)

Disciplinas: H=Histología, F=Fisiología, B=Bioquímica, G=Genética

## Prioridades de Implementación
1. Completar las 3 pantallas faltantes (ModuleScreen, QuizScreen, ChatScreen)
2. Agregar resources XML (themes.xml, colores, strings)
3. Agregar endpoints al backend (tutor-dremdr/api_server.py)
4. Testing y ajustes de UI

## Convenciones
- Package: `com.dremdr.tutor`
- Idioma del código: inglés (nombres de clases/funciones)
- Idioma del contenido: español (textos visibles al usuario)
- Un archivo por screen/componente
- ViewModels para lógica de negocio (no en Composables)
