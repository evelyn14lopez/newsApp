# Tech News App

Aplicación Android para visualizar noticias tecnológicas utilizando la API de News API.

## Requisitos Previos

- Android Studio
- JDK 8 o superior
- SDK de Android

## Configuración del Proyecto

### 1. Obtener una API Key de News API

Para que la aplicación funcione correctamente, necesitas obtener una clave API gratuita:

1. Ve a [https://newsapi.org/](https://newsapi.org/)
2. Regístrate para obtener una cuenta gratuita
3. Copia tu API key

### 2. Configurar la API Key

**IMPORTANTE:** La aplicación no funcionará sin esta configuración.

1. Abre el archivo `local.properties` en la raíz del proyecto
2. Agrega tu API key al final del archivo:

```properties
NEWS_API_KEY=tu_clave_api_aqui
```

Reemplaza `tu_clave_api_aqui` con la clave API que obtuviste de newsapi.org

**Ejemplo:**
```properties
NEWS_API_KEY=abc123def456ghi789jkl012mno345pq
```

### 3. Compilar y Ejecutar

1. Abre el proyecto en Android Studio
2. Sincroniza el proyecto con Gradle
3. Ejecuta la aplicación en un emulador o dispositivo físico

## Notas Importantes

- El archivo `local.properties` NO debe ser compartido ni subido a repositorios de control de versiones (está incluido en `.gitignore`)
- La API Key es personal y no debe ser compartida públicamente
- La versión gratuita de News API tiene límites de uso (generalmente 100 solicitudes por día)

## Solución de Problemas

Si la aplicación no muestra noticias:

1. Verifica que agregaste correctamente la API key en `local.properties`
2. Asegúrate de tener conexión a internet
3. Verifica que tu API key sea válida en [https://newsapi.org/](https://newsapi.org/)
4. Revisa que no hayas excedido el límite de solicitudes diarias
