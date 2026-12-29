# Crear el APK desde el celular usando GitHub Actions

1. Sube el contenido de esta carpeta `SportLivePro` a un repositorio de GitHub (la carpeta `.github/workflows` debe quedar en la raíz del repositorio).
2. En GitHub abre la pestaña **Actions**.
3. Selecciona **Build Sport Live Pro APK**.
4. Pulsa **Run workflow** si no se inició automáticamente al subir los archivos.
5. Espera a que el trabajo termine con estado verde.
6. Abre la ejecución y descarga el artefacto `SportLivePro-0.3.0-debug-apk`.
7. Descomprime el artefacto descargado: dentro estará el archivo `.apk`.

Este flujo genera un APK de depuración para pruebas. No es una versión firmada para publicar en Google Play. La compilación puede revelar errores que habrá que corregir.
