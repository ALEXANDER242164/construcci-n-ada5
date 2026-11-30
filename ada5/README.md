# Gestor de inventario

## Cambios en version1

El gestor valida los descuentos comerciales y los números de lote. Las pruebas con JUnit 5 cubren el cálculo de precios, la disponibilidad de stock y la generación de códigos.

Esta versión incorpora la [documentación de la API](docs/index.html). El Javadoc explica cómo se combinan los descuentos, cuándo se puede surtir un pedido completo y qué ocurre si los datos de un lote son inválidos.

Para regenerar el HTML desde la raíz del repositorio con el JDK, ejecuta el siguiente comando.

```shell
javadoc --release 11 -encoding UTF-8 -docencoding UTF-8 -author -version -notimestamp -d docs src/main/java/com/construccion/GestorInventario.java
```
