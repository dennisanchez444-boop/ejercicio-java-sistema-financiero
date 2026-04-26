package com.krakedev.financiero.servicios.test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBanco {
	public static void main(String[] args) {
		Banco banco = new Banco();

		// Crear clientes y cuentas
		Cliente cliente1 = new Cliente("1111111111", "Ana", "Pérez");
		Cliente cliente2 = new Cliente("2222222222", "Luis", "Gómez");

		Cuenta cuenta1 = banco.crearCuenta(cliente1);
		Cuenta cuenta2 = banco.crearCuenta(cliente2);

		// DEPÓSITOS
		banco.depositar(500, cuenta1);
		
		//RETIROS
		banco.retirar(100, cuenta2);

		// TRANSFERENCIAS
		System.out.println("\n=== TRANSFERENCIAS ===");
		boolean resultado = banco.transferir(200, cuenta1, cuenta2);
		System.out.println("valor Trasferencia 1: " + resultado);
		resultado = banco.transferir(1000, cuenta1, cuenta2);
		System.out.println("valor Trasferencia 2: " + resultado);

	}
}
