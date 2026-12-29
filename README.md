# Sport Live Pro — Live Edition 0.3.0

Proyecto base Android Studio con Kotlin, Jetpack Compose y CameraX.

## Incluye en esta versión
- Vista previa de cámara frontal/trasera.
- Selector visual de perfil objetivo 720p / 1080p; todavía no cambia una salida codificada porque el encoder no está implementado.
- Marcador editable para local y visitante.
- Cronómetro y selector de período: 1T, DESC, 2T y FINAL.
- Capa gráfica del marcador que se puede mostrar u ocultar en la vista previa.
- Interfaz en orientación horizontal.
- Sin grabación local.

## Importante: alcance real de 0.3.0
La capa `MatchGraphics` se dibuja sobre la vista previa de la aplicación. **Todavía no está compuesta dentro de los fotogramas de video codificados**, por lo que esta versión no debe considerarse una emisora terminada ni una salida audiovisual lista para plataformas.

No están implementados:
- Motor de composición de video y codificación de salida.
- Envío a destinos externos.
- Control desde un segundo teléfono.
- Integración con Supabase.
- Cámaras USB/HDMI.

La siguiente fase técnica es conectar `MatchGraphics` a un compositor de frames compartido por la vista previa y el encoder, y validar el resultado con pruebas locales antes de integrar cualquier salida externa.

## Abrir en Android Studio
1. Descomprime el ZIP.
2. Abre la carpeta del proyecto.
3. Usa JDK 17.
4. Sincroniza Gradle.
5. Ejecuta en un dispositivo Android físico con cámara.

## Permisos
La aplicación solicita únicamente permiso de cámara. No solicita permiso de almacenamiento ni guarda video localmente.
