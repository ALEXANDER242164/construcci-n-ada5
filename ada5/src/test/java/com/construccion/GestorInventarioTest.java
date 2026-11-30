package com.construccion;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class GestorInventarioTest {
    private final GestorInventario gestor = new GestorInventario();

    @Test
    void aplicaDescuentoFrecuenteSobrePrecioRebajado() {
        double resultado = gestor.calcularPrecioFinal(200, 20, true);

        assertEquals(152.0, resultado, 0.000001);
    }

    @Test
    void conservaPrecioSinDescuento() {
        double resultado = gestor.calcularPrecioFinal(200, 0, false);

        assertEquals(200.0, resultado, 0.000001);
    }

    @Test
    void descuentoCompletoDejaPrecioEnCero() {
        double resultado = gestor.calcularPrecioFinal(200, 100, false);

        assertEquals(0.0, resultado, 0.000001);
    }

    @Test
    void aceptaStockExacto() {
        boolean resultado = gestor.hayStockSuficiente(5, 5);

        assertTrue(resultado);
    }

    @Test
    void rechazaStockInsuficiente() {
        boolean resultado = gestor.hayStockSuficiente(4, 5);

        assertFalse(resultado);
    }

    @Test
    void normalizaCategoriaDelLote() {
        String resultado = gestor.generarCodigoLote(" madera ", 1);

        assertEquals("MADERA-1", resultado);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1, 101, Double.NaN})
    void rechazaDescuentoInvalido(double porcentaje) {
        Executable calcular = () -> gestor.calcularPrecioFinal(200, porcentaje, false);

        assertThrows(IllegalArgumentException.class, calcular);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  "})
    void categoriaSinContenidoDevuelveNull(String categoria) {
        String resultado = gestor.generarCodigoLote(categoria, 1);

        assertNull(resultado);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void loteSinNumeroPositivoDevuelveNull(int numero) {
        String resultado = gestor.generarCodigoLote("madera", numero);

        assertNull(resultado);
    }
}
