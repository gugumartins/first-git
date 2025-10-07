package com.banco.app;

import com.banco.exceptions.SaldoInsuficienteException;
import com.banco.exceptions.ValorInvalidoException;
import com.banco.model.Conta;
import com.banco.model.ContaCorrente;
import com.banco.model.ContaPoupanca;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Banco {

    private static final Map<String, Conta> contas = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao GuguBank!");

        while (true) {
            exibirMenu();
            String opcao = scanner.nextLine();

            try {
                switch (opcao) {
                    case "1":
                        abrirConta();
                        break;
                    case "2":
                        depositar();
                        break;
                    case "3":
                        sacar();
                        break;
                    case "4":
                        transferir();
                        break;
                    case "5":
                        consultar();
                        break;
                    case "0":
                        System.out.println("Obrigado por usar o nosso banco, até logo!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (ValorInvalidoException e) {
                
                System.out.println("ERRO: " + e.getMessage());
            } catch (Exception e) {
                
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }

            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
        }
    }

    private static void exibirMenu() {
        System.out.println("\n====== Menu ======");
        System.out.println("1) Abrir conta");
        System.out.println("2) Depositar");
        System.out.println("3) Sacar");
        System.out.println("4) Transferir");
        System.out.println("5) Saldo/Extrato");
        System.out.println("0) Sair");
    }

    private static void abrirConta() {
        System.out.print("Digite o nome do titular: ");
        String titular = scanner.nextLine();

        System.out.print("Tipo (C=Corrente, P=Poupança): ");
        String tipo = scanner.nextLine().toUpperCase();

        Conta novaConta;
        if ("C".equals(tipo)) {
            novaConta = new ContaCorrente(titular);
        } else if ("P".equals(tipo)) {
            novaConta = new ContaPoupanca(titular);
        } else {
            System.out.println("Tipo de conta inválido. Operação cancelada.");
            return;
        }

        contas.put(novaConta.getNumeroConta(), novaConta);
        System.out.println("Conta criada com sucesso!");
        System.out.println(novaConta);
    }

    private static void depositar() {
        Conta conta = encontrarContaPorNumero();
        if (conta == null) return;

        System.out.print("Digite o valor para depositar: ");
        double valor = Double.parseDouble(scanner.nextLine());

        conta.depositar(valor);
        System.out.println("Depósito realizado com sucesso.");
        System.out.println("Novo saldo: R$ " + String.format("%.2f", conta.getSaldo()));
    }

    private static void sacar() {
        Conta conta = encontrarContaPorNumero();
        if (conta == null) return;

        System.out.print("Digite o valor para sacar: ");
        double valor = Double.parseDouble(scanner.nextLine());

        try {
            
            conta.sacar(valor);
            System.out.println("Saque realizado com sucesso.");
            System.out.println("Novo saldo: R$ " + String.format("%.2f", conta.getSaldo()));
        } catch (SaldoInsuficienteException e) {
           
            System.err.println("FALHA NO SAQUE: " + e.getMessage());
        }
    }

    private static void transferir() {
        System.out.println("--- Conta de Origem ---");
        Conta origem = encontrarContaPorNumero();
        if (origem == null) return;

        System.out.println("\n--- Conta de Destino ---");
        Conta destino = encontrarContaPorNumero();
        if (destino == null) return;
        
        if(origem.getNumeroConta().equals(destino.getNumeroConta())) {
            System.err.println("A conta de origem e destino não podem ser a mesma.");
            return;
        }

        System.out.print("Digite o valor para transferir: ");
        double valor = Double.parseDouble(scanner.nextLine());

        try {
            
            origem.transferir(destino, valor);
            System.out.println("Transferência realizada com sucesso!");
            System.out.println("Saldo Origem: R$ " + String.format("%.2f", origem.getSaldo()));
            System.out.println("Saldo Destino: R$ " + String.format("%.2f", destino.getSaldo()));
        } catch (SaldoInsuficienteException e) {
            System.err.println("FALHA NA TRANSFERÊNCIA: " + e.getMessage());
        }
    }

    private static void consultar() {
        Conta conta = encontrarContaPorNumero();
        if (conta != null) {
            System.out.println("\n--- Detalhes da Conta ---");
            System.out.println(conta);
            System.out.println("-------------------------");
        }
    }
    
    private static Conta encontrarContaPorNumero() {
        System.out.print("Digite o número da conta (ex: AC-0001): ");
        String numero = scanner.nextLine();
        Conta conta = contas.get(numero);
        if (conta == null) {
            System.err.println("Conta não encontrada.");
            return null;
        }
        return conta;
    }
}