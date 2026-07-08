# 📓 Bitácora del Proyecto — agendapp

## 📌 Tech Stack
- Lenguaje: Kotlin
- UI: Jetpack Compose
- BD Local: Room
- Backend: Supabase
- Arquitectura: MVVM / Clean Architecture
- Async: Coroutines + StateFlow
- DI: Hilt

## 📁 Estructura de Carpetas
`app/`
`├── src/main/java/cl/arriagada/agendapp/`
`│   ├── AgendappApplication.kt`
`│   ├── MainActivity.kt`
`│   ├── data/`
`│   │   ├── local/`
`│   │   │   ├── AppDatabase.kt`
`│   │   │   ├── dao/`
`│   │   │   └── entity/`
`│   │   ├── remote/`
`│   │   │   ├── SupabaseClient.kt`
`│   │   │   └── dto/`
`│   │   └── repository/`
`│   ├── di/`
`│   ├── domain/`
`│   │   ├── model/`
`│   │   ├── repository/`
`│   │   └── usecase/`
`│   ├── presentation/`
`│   │   ├── theme/`
`│   │   ├── ui/`
`│   │   │   ├── components/`
`│   │   │   └── screens/`
`│   │   └── viewmodel/`
`│   └── utils/`
`└── BITACORA.md`

## 🔖 Registro de Sesiones

### Sesión 1 — 31/07/2024
- ✅ Dependencias Gradle configuradas (Room, Hilt, Supabase).
- ✅ Estructura de carpetas de Clean Architecture creada.
- ✅ Configuración inicial de Hilt completada (`Application`, `AndroidManifest`, `MainActivity`).
- ✅ Archivo `BITACORA.md` inicializado y actualizado.
- ⚠️ Problemas conocidos o bloqueantes: Ninguno.
- 📌 Próximos pasos para la siguiente sesión: Iniciar el desarrollo de la autenticación de usuarios (pantallas de Login y Registro).
