# AUsensorGame - Mini-juego con Sensores

Un mini-juego desarrollado con [libGDX](https://libgdx.com/) que utiliza el acelerómetro del dispositivo Android para controlar una pelota.

## 🎮 Descripción del Juego

**"Pelota Sensorial"** es un mini-juego donde:
- Una pelota roja se mueve según la inclinación del dispositivo
- Debes seguir un camino con puntos de control (checkpoints) verdes
- El objetivo es llegar al punto final naranja pasando por todos los checkpoints
- Cada checkpoint y el objetivo final suman puntos a tu puntuación
- El juego tiene múltiples niveles con caminos cada vez más complejos

## 🎯 Características

- ✅ **Sensor utilizado**: Acelerómetro (X e Y)
- ✅ **Objeto reactivo**: Pelota que se mueve con la inclinación del dispositivo
- ✅ **Meta del juego**: Seguir un camino y llegar al objetivo final
- ✅ **Sistema de niveles**: 3+ niveles con dificultad progresiva
- ✅ **Checkpoints**: Puntos de control que debes alcanzar en orden
- ✅ **Mensaje de bienvenida**: Pantalla de inicio con instrucciones
- ✅ **Interfaz visual**: Muestra puntuación, tiempo, nivel y valores del sensor

## 🚀 Cómo Ejecutar

### En Android Studio:
1. Abre el proyecto en Android Studio
2. Conecta tu dispositivo Android o usa un emulador
3. Haz clic en "Run" (▶️) o presiona Shift+F10
4. El juego se instalará y ejecutará automáticamente

### Desde Terminal:
```bash
# Compilar APK
.\gradlew android:assembleDebug

# Ejecutar en desktop (para pruebas)
.\gradlew lwjgl3:run
```

## 🎮 Cómo Jugar

1. **Inicio**: Toca la pantalla para comenzar
2. **Control**: Inclina tu dispositivo para mover la pelota
3. **Objetivo**: Sigue el camino blanco y pasa por todos los checkpoints verdes
4. **Meta**: Llega al objetivo naranja para completar el nivel
5. **Progresión**: Completa niveles para desbloquear caminos más complejos
6. **Puntuación**: Cada checkpoint (10 pts) y objetivo final (50 pts) suma puntos

## 🔧 Tecnologías Utilizadas

- **LibGDX 1.13.1**: Framework de desarrollo de juegos
- **Java 8**: Lenguaje de programación
- **Android SDK**: Para desarrollo móvil
- **Gradle**: Sistema de construcción

## 📱 Sensores Android Utilizados

### Acelerómetro
- **Propósito**: Detectar inclinación del dispositivo
- **Implementación**: `Gdx.input.getAccelerometerX()` y `Gdx.input.getAccelerometerY()`
- **Uso**: Controlar el movimiento de la pelota

### Otros sensores disponibles en Android:
- **Giroscopio**: Para rotación 3D
- **Sensor de luz**: Para ajustar brillo automático
- **Magnetómetro**: Para brújula digital
- **Proximidad**: Para detectar objetos cercanos

## 🏗️ Estructura del Proyecto

- `core/`: Lógica del juego compartida entre plataformas
- `android/`: Módulo específico para Android
- `lwjgl3/`: Módulo para desktop (pruebas)

## 📊 Funcionalidades del Juego

- **Física realista**: La pelota tiene inercia y fricción
- **Control suave**: Zona muerta para evitar movimientos accidentales
- **Velocidad limitada**: Control preciso sin movimientos excesivos
- **Sistema de camino**: Líneas blancas que guían al jugador
- **Checkpoints**: Puntos de control que cambian de color al ser alcanzados
- **Múltiples niveles**: Dificultad progresiva con caminos más complejos
- **Interfaz**: Muestra valores del sensor y velocidad en tiempo real
- **Puntuación**: Sistema de puntos por checkpoints y objetivos
- **Progresión**: Avance automático al siguiente nivel

## 🎨 Personalización

Puedes modificar:
- Color de la pelota
- Velocidad de movimiento
- Fricción del sistema
- Tamaño de la pelota
- Colores de la interfaz

¡Disfruta jugando con sensores! 🎮📱
