package com.banco.model;

import com.banco.exceptions.SaldoInsuficienteException;
import com.banco.exceptions.ValorInvalidoException;


public abstract class Conta {

    private static int SEQUENCIAL = 1;

    protected String numeroConta;
    protected String titular;
    protected double saldo;

    public Conta(String titular) {
        this.numeroConta = String.format("AC-%04d", SEQUENCIAL++);
        this.titular = titular;
        this.saldo = 0.0;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

   
    public void depositar(double valor) {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do depósito deve ser positivo.");
        }
        this.saldo += valor;
    }

 
    public void transferir(Conta destino, double valor) throws SaldoInsuficienteException {
        this.sacar(valor);
        destino.depositar(valor);
    }

    
    public abstract void sacar(double valor) throws SaldoInsuficienteException;

    @Override
    public String toString() {
        return String.format("Conta: %s | Titular: %s | Saldo: R$ %.2f",
                this.numeroConta, this.titular, this.saldo);
    }
}