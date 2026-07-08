# Agendapp

Aplicacion Android para gestion de usuarios y acceso a una agenda, construida con Kotlin, Jetpack Compose y arquitectura por capas.

## Caracteristicas

- Flujo de autenticacion con pantallas de login y registro.
- Separacion en capas `data`, `domain` y `presentation`.
- Inyeccion de dependencias con Hilt.
- Persistencia local preparada con Room.
- Integracion remota preparada con Supabase Auth/PostgREST/Storage.
- Navegacion declarativa con Navigation Compose.

## Stack

- Kotlin
- Jetpack Compose y Material 3
- Hilt
- Room
- Supabase Kotlin
- Gradle Version Catalog

## Ejecutar

1. Abrir el proyecto en Android Studio.
2. Configurar `local.properties` con el SDK local.
3. Completar las credenciales de Supabase en `SupabaseClient.kt` o migrarlas a `BuildConfig` antes de distribuir.
4. Ejecutar:

```powershell
.\gradlew :app:assembleDebug
```

## Estado

Proyecto en desarrollo. La base esta preparada para autenticacion, persistencia local y sincronizacion remota.
