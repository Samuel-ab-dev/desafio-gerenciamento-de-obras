package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.CpfAnnotation;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CPFConstraintValidator implements ConstraintValidator<CpfAnnotation, String> {
    @Override
    public boolean isValid(String cpf, ConstraintValidatorContext context) {
        if (cpf == null || cpf.isBlank()) {
            return true;
        }

        if (!cpf.matches("[0-9.\\-/\\s]+")) {
            return false;
        }

        String digits = cpf.replaceAll("\\D", "");

        if (digits.length() != 11 || digits.matches("(\\d)\\1{10}")) {
            return false;
        }

        int firstDigit = calcDigit(digits, 9, 10);
        if (firstDigit != Character.getNumericValue(digits.charAt(9))) {
            return false;
        }

        int secondDigit = calcDigit(digits, 10, 11);

        return secondDigit == Character.getNumericValue(digits.charAt(10));
    }

    private static int calcDigit(String digits, int length, int startWeight) {
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += (digits.charAt(i) - '0') * (startWeight - i);
        }
        int remainder = sum % 11;
        return remainder < 2 ? 0 : 11 - remainder;
    }
}
