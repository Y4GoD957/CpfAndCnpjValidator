package br.com.validator;

import java.util.Scanner;

public class ValidatorApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("O que você deseja validar?");
        System.out.println("1 - CPF");
        System.out.println("2 - CNPJ");
        System.out.println("3 - Ambos");
        System.out.println("4 - Nenhum");
        System.out.print("Escolha uma opção: ");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1:
                validarCpf(scanner);
                break;
            case 2:
                validarCnpj(scanner);
                break;
            case 3:
                validarCpf(scanner);
                validarCnpj(scanner);
                break;
            case 4:
                System.out.println("Nenhuma validação selecionada. Encerrando.");
                break;
            default:
                System.out.println("Opção inválida!");
        }

        scanner.close();
    }

    private static void validarCpf(Scanner scanner) {
        System.out.print("Digite o CPF para validação: ");
        String cpf = scanner.nextLine().replaceAll("\\D", "");

        if (cpf.length() != 11) {
            System.out.println("Não é possível enviar o CPF com dígitos inválidos.");
            return;
        }

        String cpfFormatado = cpf.substring(0, 3) + "." +
                cpf.substring(3, 6) + "." +
                cpf.substring(6, 9) + "-" +
                cpf.substring(9, 11);

        System.out.println("CPF formatado: " + cpfFormatado);

        if (CpfValidator.isValid(cpf)) {
            System.out.println("CPF válido!");
        } else {
            System.out.println("CPF inválido!");
        }
    }

    private static void validarCnpj(Scanner scanner) {
        System.out.print("Digite o CNPJ para validação: ");
        String cnpj = scanner.nextLine().replaceAll("\\D", "");

        if (cnpj.length() != 14) {
            System.out.println("Não é possível enviar o CNPJ com dígitos inválidos.");
            return;
        }

        String cnpjFormatado = cnpj.substring(0, 2) + "." +
                cnpj.substring(2, 5) + "." +
                cnpj.substring(5, 8) + "/" +
                cnpj.substring(8, 12) + "-" +
                cnpj.substring(12, 14);

        System.out.println("CNPJ formatado: " + cnpjFormatado);

        if (CnpjValidator.isValid(cnpj)) {
            System.out.println("CNPJ válido!");
        } else {
            System.out.println("CNPJ inválido!");
        }
    }
}
