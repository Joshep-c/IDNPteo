# Recordatorio de Medicamento

Aplicación que permite configurar recordatorios para tomar medicamentos.

## Características

- Registro de medicamento, dosis y hora del recordatorio
- Almacenamiento persistente de datos usando DataStore
- Ajuste personalizado del tamaño de fuente
- Interfaz con Jetpack Compose y Material Design 3

## Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- Material Design 3
- DataStore Preferences
- Gradle

## Funcionalidades

- Campos de entrada: Medicamento, dosis y hora del recordatorio
- Control deslizante: Ajusta el tamaño de fuente entre 14 y 32 puntos
- Guardado automático: Los datos se guardan automáticamente al modificar los campos
- Validación: Verifica que todos los campos estén completos antes de guardar

## ¿Por qué se usa DataStore?

El proyecto utiliza DataStore Preferences como mecanismo de persistencia porque ofrece una alternativa moderna, segura y eficiente frente a herramientas tradicionales como SharedPreferences. Algunas razones clave:

1. **Escritura segura y sin bloqueos**
   DataStore trabaja de manera asíncrona utilizando Kotlin Coroutines, evitando bloqueos del hilo principal y reduciendo el riesgo de errores durante la escritura. Esto mejora la estabilidad de la app, especialmente en dispositivos de gama baja usados por adultos mayores.

2. **Reactividad con Kotlin Flow**
   Los datos almacenados en DataStore se consumen mediante Flow, lo que permite que la UI se actualice automáticamente cuando cambian las preferencias (como el tamaño de fuente). Esto facilita una experiencia más accesible, fluida y responsiva.

3. **Integración moderna con Jetpack Compose**
   DataStore funciona de forma natural con collectAsState() y otros mecanismos de Jetpack Compose, permitiendo una arquitectura simple y limpia, sin necesidad de consultas manuales como en SharedPreferences.

4. **Menor riesgo de corrupción**
   A diferencia de SharedPreferences, DataStore evita condiciones de carrera y corrupciones al almacenar datos, asegurando que las configuraciones del usuario se mantengan íntegras.

5. **Ideal para configuraciones persistentes**
   Los datos de este proyecto (tamaño de fuente, medicamento, dosis, hora) son ligeros y no requieren una base de datos completa. DataStore ofrece un sistema rápido, compacto y menos propenso a errores para este tipo de información.

## Sobre otras herramientas de almacenamiento

Aunque existen alternativas como Room, Realm, ObjectBox o SQLDelight, no se utilizan aquí por estas razones:

- Room es ideal para grandes volúmenes de datos o múltiples entidades relacionadas. En esta app, el almacenamiento es simple y no requiere base de datos relacional.
- Realm y ObjectBox son potentes bases de datos orientadas a objetos, pero estarían sobredimensionadas para almacenar configuraciones pequeñas.
- SQLDelight es excelente para arquitecturas complejas o multiplataforma, aunque innecesario para preferencias sencillas.

En conclusión, DataStore Preferences es la opción óptima para este proyecto debido a su simplicidad, seguridad, modernidad y perfecta integración con Jetpack Compose.

## Requisitos

- Android Studio Narwhal Feature Drop | 2025.1.2 Patch 2 o superior
- SDK mínimo: Android 5.0 (API 21) o superior

## Autor

Joshep Antony Ccahuana Larota
