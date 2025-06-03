package br.com.validator;

public class CnpjValidator {

    public static boolean isValid(String cnpj) {
        // Remove qualquer caractere que não seja número
        cnpj = cnpj.replaceAll("\\D", "");

        // Valida se tem 14 dígitos e se não é uma sequência de números iguais
        if (cnpj.length() != 14 || cnpj.matches("(\\d)\\1{13}")) {
            return false;
        }

        // Calcula os dois dígitos verificadores
        int firstCheck = calculateDigit(cnpj, new int[]{5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2});
        int secondCheck = calculateDigit(cnpj, new int[]{6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2});

        // Compara os dígitos calculados com os fornecidos
        return firstCheck == Character.getNumericValue(cnpj.charAt(12)) &&
                secondCheck == Character.getNumericValue(cnpj.charAt(13));
    }

    private static int calculateDigit(String cnpj, int[] weights) {
        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            sum += Character.getNumericValue(cnpj.charAt(i)) * weights[i];
        }
        int mod = sum % 11;
        return (mod < 2) ? 0 : 11 - mod;
    }
}
