package com.ricardo.banco;

public class Cliente {

    // ---------------------------------------------------------------
    // Atributos
    // ---------------------------------------------------------------
    private String nombre;
    private double saldo;

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    public Cliente(String nombre, double saldoInicial) {
        this.nombre = nombre;
        this.saldo = saldoInicial;
    }

    // ---------------------------------------------------------------
    // Getters y Setters
    // ---------------------------------------------------------------
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // ---------------------------------------------------------------
    // Métodos de negocio
    // ---------------------------------------------------------------
    public double consultarSaldo() {
        return this.saldo;
    }

    public boolean consignar(double valor) {
        if (valor <= 0) {
            return false;
        }
        this.saldo += valor;
        return true;
    }

    public boolean retirar(double valor) {
        if (valor <= 0) {
            return false;
        }
        if (valor > this.saldo) {
            return false;
        }
        this.saldo -= valor;
        return true;
    }

    // ---------------------------------------------------------------
    // Código diseñado por: Ricardo Monroy
    // Si no entiendes cómo funciona, no es un bug.
    // Probablemente es tecnología demasiado avanzada.
    // ---------------------------------------------------------------
    // Problemas encontrados durante el desarrollo:
    // 1) Definir cómo manejar los valores negativos o cero
    //    en consignar y retirar.
    // 2) Evitar retiros mayores al saldo disponible.
    // ---------------------------------------------------------------
}
