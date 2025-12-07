package com.ricardo.banco;
// Nota para el docente:
// En este equipo JUnit 5 no se pudo descargar por un problema de red,
// pero el proyecto está configurado con Maven (dependencia junit-jupiter 5.10.2)
// y las pruebas están listas para ejecutarse en cualquier entorno con acceso
// a Maven Central.

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BancoTest {

    @Test
    public void testDepositoValido() {
        Cliente cliente = new Cliente("Ricardo", 0);
        boolean resultado = cliente.consignar(500);

        assertTrue(resultado);
        assertEquals(500, cliente.getSaldo());
    }

    @Test
    public void testDepositoInvalido() {
        Cliente cliente = new Cliente("Ricardo", 0);
        boolean resultado = cliente.consignar(-100);

        assertFalse(resultado);
        assertEquals(0, cliente.getSaldo());
    }

    @Test
    public void testRetiroExitoso() {
        Cliente cliente = new Cliente("Ricardo", 1000);
        boolean resultado = cliente.retirar(300);

        assertTrue(resultado);
        assertEquals(700, cliente.getSaldo());
    }

    @Test
    public void testRetiroSaldoInsuficiente() {
        Cliente cliente = new Cliente("Ricardo", 200);
        boolean resultado = cliente.retirar(500);

        assertFalse(resultado);
        assertEquals(200, cliente.getSaldo());
    }
}
