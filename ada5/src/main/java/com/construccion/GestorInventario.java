package com.construccion;

/**
 * Reúne las reglas de precios, disponibilidad de existencias e identificación
 * de lotes. Cada consulta opera sobre los datos recibidos y conserva el inventario.
 *
 * @author Alexander
 * @version version1
 */
public class GestorInventario {

    /** Crea un gestor sin estado que puede reutilizarse entre consultas. */
    public GestorInventario() {
    }

    /**
     * Calcula el importe a cobrar después del descuento comercial. El beneficio
     * por fidelidad es un 5 % adicional sobre el importe ya rebajado.
     *
     * @param precioBase importe antes de descuentos, mayor o igual a cero
     * @param porcentajeDescuento descuento comercial entre 0 y 100, ambos incluidos
     * @param esClienteFrecuente indica si corresponde el beneficio por fidelidad
     * @return importe final en la misma unidad monetaria, sin redondeo a centavos
     * @throws IllegalArgumentException si el precio es negativo, el descuento
     *         queda fuera del intervalo permitido o el descuento es {@code NaN}
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (Double.isNaN(porcentajeDescuento) || porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }

        return total;
    }

    /**
     * Comprueba si se puede surtir el pedido completo. Un pedido puede agotar
     * las existencias, y la consulta por sí sola no reserva unidades.
     *
     * @param stockActual unidades disponibles
     * @param cantidadSolicitada unidades que se desea surtir
     * @return {@code true} si la cantidad solicitada es positiva y el stock
     *         alcanza para cubrirla; {@code false} en cualquier otro caso
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        return stockActual >= cantidadSolicitada;
    }

    /**
     * Forma un identificador con la categoría en mayúsculas, sin espacios en
     * los extremos, y el número de lote. Así, por ejemplo, la categoría
     * {@code " madera "} y el número 1 producen {@code MADERA-1}.
     *
     * @param categoria nombre de la categoría del lote
     * @param numero número positivo que identifica el lote dentro de su categoría
     * @return código de lote, o {@code null} si la categoría es nula, está vacía
     *         o contiene solo espacios en blanco, o si el número es cero o negativo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
