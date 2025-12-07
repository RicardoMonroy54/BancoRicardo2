package com.ricardo.banco;

import java.util.ArrayList;
import java.util.List;

public class Banco {

    // ---------------------------------------------------------------
    // Atributos
    // ---------------------------------------------------------------
    private List<Cliente> clientes;
    private double totalIngresos;
    private double totalEgresos;

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    public Banco() {
        this.clientes = new ArrayList<>();
        this.totalIngresos = 0.0;
        this.totalEgresos = 0.0;
    }

    // ---------------------------------------------------------------
    // Métodos para manejo de clientes
    // ---------------------------------------------------------------

    /**
     * Agrega un nuevo cliente al banco.
     *
     * @param cliente Cliente a agregar
     */
    public void agregarCliente(Cliente cliente) {
        if (cliente != null) {
            this.clientes.add(cliente);
        }
    }

    /**
     * Busca un cliente por su nombre.
     *
     * @param nombre Nombre del cliente
     * @return Cliente encontrado o null si no existe
     */
    public Cliente buscarClientePorNombre(String nombre) {
        for (Cliente cliente : clientes) {
            if (cliente.getNombre().equalsIgnoreCase(nombre)) {
                return cliente;
            }
        }
        return null;
    }

    // ---------------------------------------------------------------
    // Operaciones bancarias
    // ---------------------------------------------------------------

    /**
     * Realiza una consignación a un cliente identificado por su nombre.
     *
     * @param nombreCliente Nombre del cliente
     * @param valor         Valor a consignar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean consignar(String nombreCliente, double valor) {
        Cliente cliente = buscarClientePorNombre(nombreCliente);
        if (cliente == null) {
            return false;
        }

        boolean operacionExitosa = cliente.consignar(valor);
        if (operacionExitosa) {
            totalIngresos += valor;
        }
        return operacionExitosa;
    }

    /**
     * Realiza un retiro a un cliente identificado por su nombre.
     *
     * @param nombreCliente Nombre del cliente
     * @param valor         Valor a retirar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean retirar(String nombreCliente, double valor) {
        Cliente cliente = buscarClientePorNombre(nombreCliente);
        if (cliente == null) {
            return false;
        }

        boolean operacionExitosa = cliente.retirar(valor);
        if (operacionExitosa) {
            totalEgresos += valor;
        }
        return operacionExitosa;
    }

    /**
     * Calcula la caja total del banco sumando el saldo de todos los clientes.
     *
     * @return Suma de los saldos de todos los clientes
     */
    public double obtenerCajaTotal() {
        double suma = 0.0;
        for (Cliente cliente : clientes) {
            suma += cliente.getSaldo();
        }
        return suma;
    }

    // ---------------------------------------------------------------
    // Getters de apoyo
    // ---------------------------------------------------------------
    public double getTotalIngresos() {
        return totalIngresos;
    }

    public double getTotalEgresos() {
        return totalEgresos;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    // ---------------------------------------------------------------
    // Código diseñado por: Ricardo Monroy
    // Si no entiendes cómo funciona, no es un bug.
    // Probablemente es tecnología demasiado avanzada.
    // ---------------------------------------------------------------
    // Problemas encontrados durante el desarrollo:
    // 1) Definir si el banco debía guardar solo la caja total o también
    //    la lista completa de clientes.
    // 2) Mantener coherencia entre los ingresos, egresos y el saldo de
    //    cada cliente para que la caja total sea correcta.
    // ---------------------------------------------------------------
}
