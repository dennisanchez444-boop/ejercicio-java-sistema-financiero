package com.krakedev.financiero.servicios.test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBanco {

	public static void main(String[] args) {
		Cliente cliente = new Cliente("1233456", "DE", "SA");
		Banco banco = new Banco();

		Cuenta cuentaCreada = banco.crearCuenta(cliente);

		boolean resultado = banco.depositar(500, cuentaCreada);
		System.out.println("Resultado del Deposito: " + resultado);
		

		boolean retiro;

		System.out.println(" ---- RETIRO ---- ");
		retiro = banco.retirar(300, cuentaCreada);
		System.out.println(retiro);
		

		System.out.println(" ---- RETIRO2 ---- ");
		retiro = banco.retirar(300, cuentaCreada);
		System.out.println(retiro);
	
	}

}
