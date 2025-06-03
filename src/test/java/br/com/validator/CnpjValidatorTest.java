package br.com.validator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CnpjValidatorTest {

    @Test
    void testValidCnpj() {
        assertTrue(CnpjValidator.isValid("04.252.011/0001-10"));
        assertTrue(CnpjValidator.isValid("04252011000110"));
    }

    @Test
    void testInvalidCnpj() {
        assertFalse(CnpjValidator.isValid("12.345.678/9012-34"));
        assertFalse(CnpjValidator.isValid("00000000000000"));
        assertFalse(CnpjValidator.isValid("04252011000111")); // erro proposital
    }
}
