# Arquitectura — Sport Live Pro 0.3.0

## Flujo objetivo
`CameraSource -> ProductionCompositor -> Encoder -> OutputRouter`

La interfaz del operador administra un `MatchState` (equipos, marcador, período y reloj). El compositor debe consumir ese estado como datos, no leer directamente componentes visuales de Compose.

## Estado de implementación
- `CameraSource`: vista previa CameraX integrada.
- `MatchState`: estado de partido mantenido en la interfaz Compose.
- `MatchGraphics`: componente visual de marcador superpuesto a la vista previa.
- `ProductionCompositor`: **pendiente**. Debe dibujar gráficos en el frame de salida, no solo encima de PreviewView.
- `Encoder`: **pendiente**.
- `OutputRouter`: **pendiente**.
- `OperatorSession`: control remoto **pendiente**.

## Criterio para la siguiente fase
El marcador y la cámara deben compartir una misma composición de salida. La prueba de aceptación será comprobar que el gráfico forma parte de los frames producidos por el compositor, independientemente de la interfaz de control. No se debe afirmar que el gráfico está incrustado en una transmisión hasta completar esa prueba.

## Restricciones
- No se guarda video localmente.
- El selector 720p/1080p expresa un perfil objetivo; el dispositivo puede no soportar ambos perfiles.
- No hay destinos públicos ni conectores de emisión en esta versión.
- No hay sincronización de segundo teléfono ni backend Supabase.
