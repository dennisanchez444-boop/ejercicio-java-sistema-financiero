package com.krakedev.financiero.servicios.test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBanco {

	public static void main(String[] args) {
		Cliente cliente = new Cliente("1233456", "DE", "SA");
		Banco banco = new Banco();

		Cuenta cuentaCreada = banco.crearCuenta(cliente);

		boolean resultado = banco.depositar(100, cuentaCreada);
		System.out.println("Resultado: " + resultado);
		resultado = banco.depositar(-100, cuentaCreada);
		System.out.println("Resultado: " + resultado);
		resultado = banco.depositar(80, cuentaCreada);
		System.out.println("Resultado: " + resultado);
	}

}
