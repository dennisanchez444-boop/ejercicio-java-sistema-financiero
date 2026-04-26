package com.krakedev.financiero.servicios.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestUnitarioJUnit { // Agregado public
    private Banco banco;
    private Cliente cliente;
    private Cuenta cuenta;

    @BeforeEach
    public void setUp() { // Agregado public
        banco = new Banco();
        cliente = new Cliente("1712345678", "Juan", "Perez");
        cuenta = banco.crearCuenta(cliente); 
    }

    @Test
    public void testCrearCuentaExitosa() {
        assertNotNull(cuenta);
        assertEquals("1000", cuenta.getId());
        assertEquals(cliente, cuenta.getPropietario());
    }

    @Test
    public void testDepositarExitoso() {
        boolean resultado = banco.depositar(100.0, cuenta);
        assertTrue(resultado, "El depósito debería ser exitoso");
        // Usando delta para evitar errores de precisión en decimales
        assertEquals(100.0, cuenta.getSaldoActual(), 0.01);
        banco.setUltimoCodigo(10);
        banco.getUltimoCodigo();
    }

    @Test
    public void testDepositarMontoNegativo() {
        boolean resultado = banco.depositar(-50.0, cuenta);
        assertFalse(resultado, "No se debería permitir depósitos negativos");
        assertEquals(0.0, cuenta.getSaldoActual(), 0.01);
    }

    @Test
    public void testRetirarExitoso() {
        banco.depositar(200.0, cuenta);
        boolean resultado = banco.retirar(50.0, cuenta);
        assertTrue(resultado);
        assertEquals(150.0, cuenta.getSaldoActual(), 0.01);
    }

    @Test
    public void testRetirarSaldoInsuficiente() {
        banco.depositar(100.0, cuenta);
        boolean resultado = banco.retirar(150.0, cuenta);
        assertFalse(resultado, "No debería permitir retirar más del saldo disponible");
        assertEquals(100.0, cuenta.getSaldoActual(), 0.01);
    }

    @Test
    public void testTransferenciaExitosa() {
        Cuenta cuentaDestino = banco.crearCuenta(new Cliente("179999", "Ana", "Diaz"));
        banco.depositar(500.0, cuenta);
        
        boolean resultado = banco.transferir(200.0, cuenta, cuentaDestino);
        
        assertTrue(resultado);
        assertEquals(300.0, cuenta.getSaldoActual(), 0.01);
        assertEquals(200.0, cuentaDestino.getSaldoActual(), 0.01);
    }
}