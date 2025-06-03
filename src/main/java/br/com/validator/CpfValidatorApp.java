package br.com.validator;

import java.util.Scanner;

public class CpfValidatorApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o CPF para validação:");
        String cpf = scanner.nextLine();

        // Remove tudo que não for número
        cpf = cpf.replaceAll("\\D", "");

        if (cpf.length() != 11) {
            System.out.println("Não é possível enviar o CPF com dígitos inválidos.");
        } else {
            // Formata o CPF: XXX.XXX.XXX-XX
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

        scanner.close();
    }
}
