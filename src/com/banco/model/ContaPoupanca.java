package com.banco.model;

import com.banco.exceptions.SaldoInsuficienteException;
import com.banco.exceptions.ValorInvalidoException;

public class ContaPoupanca extends Conta {

    private static final double SALDO_MINIMO = 50.0;

   public ContaPoupanca(String titular) {
    super(titular);
}


    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do saque deve ser positivo.");
        }

        if ((this.saldo - valor) < SALDO_MINIMO) {
            throw new SaldoInsuficienteException(String.format(
                "Saque não permitido. O saldo deve permanecer acima do mínimo de R$ %.2f.", SALDO_MINIMO));
        }

        this.saldo -= valor;
    }
    
    @Override
    public String toString() {
        return "[Conta Poupança] " + super.toString();
    }
}