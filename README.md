# NavegacionXml

Mini proyecto Android hecho **para aprender** cómo funciona el Navigation Component con vistas XML (sin Compose). No es una app para publicar.

## Qué practica

- Una sola `Activity` con un `NavHostFragment` y 3 `Fragment` como pantallas.
- Grafo de navegación en `res/navigation/nav_graph.xml` (destinos y acciones).
- Pasar datos entre pantallas con `Bundle` (`bundleOf` + `requireArguments()`).
- Volver al inicio limpiando la pila con `popUpTo` + `popUpToInclusive`.
- `ViewBinding` en Fragments y la flecha "atrás" de la ActionBar.

## Flujo

```
Pantalla 1 (escribe una palabra)
  -> Pantalla 2 (la muestra y cuenta sus letras)
  -> Pantalla 3 (resumen + palabra al revés)
  -> vuelve a Pantalla 1
```

## Cómo correrlo

Abrir la carpeta en Android Studio y ejecutar el módulo `app`.
