package com.banco.model;

import com.banco.exceptions.SaldoInsuficienteException;
import com.banco.exceptions.ValorInvalidoException;

public class ContaCorrente extends Conta {

    private static final double TARIFA_SAQUE = 5.00;

    public ContaCorrente(String titular) {
        super(titular);
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do saque deve ser positivo.");
        }

        double valorTotalSaque = valor + TARIFA_SAQUE;

        if (this.saldo < valorTotalSaque) {
            throw new SaldoInsuficienteException(String.format(
                "Saldo insuficiente. Necessário R$ %.2f para saque + tarifa.", valorTotalSaque));
        }

        this.saldo -= valorTotalSaque;
    }
    
    @Override
    public String toString() {
        return "[Conta Corrente] " + super.toString();
    }
}