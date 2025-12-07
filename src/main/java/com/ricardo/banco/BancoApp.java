package com.ricardo.banco;

public class BancoApp {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ricardo", 1000);
        System.out.println("Saldo inicial: " + cliente.getSaldo());

        cliente.consignar(500);
        System.out.println("Después de consignar 500: " + cliente.getSaldo());

        cliente.retirar(300);
        System.out.println("Después de retirar 300: " + cliente.getSaldo());
    }
}
