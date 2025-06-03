package br.com.validator;

public class CpfValidator {

    public static boolean isValid(String cpf) {
        cpf = cpf.replaceAll("\\D", "");

        // Utiliza do Regex para remover qualquer que não seja um número ("\\D", "")

        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {

            /* Também utiliza o regex para capturar apenas dígitos (\\d),
                e verificar se os dígitos não se repetem 10 vezes (\\1{10})
             */

            return false;
        }
        return checkDigits(cpf);
    }

    private static boolean checkDigits(String cpf) {
        int firstCheck = calculateDigit(cpf, 10);
        int secondCheck = calculateDigit(cpf, 11);
        return firstCheck == Character.getNumericValue(cpf.charAt(9)) &&
                secondCheck == Character.getNumericValue(cpf.charAt(10));
    }

    private static int calculateDigit(String cpf, int weight) {
        int sum = 0;
        for (int i = 0; i < weight - 1; i++) {
            sum += Character.getNumericValue(cpf.charAt(i)) * (weight - i);
        }
        int mod = 11 - (sum % 11);
        return mod >= 10 ? 0 : mod;
    }
}