package br.com.validator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CpfValidatorTest {

    @Test
    void testValidCpf() {
        assertTrue(CpfValidator.isValid("529.982.247-25"));
        assertTrue(CpfValidator.isValid("52998224725"));
    }

    @Test
    void testInvalidCpf() {
        assertFalse(CpfValidator.isValid("123.456.789-00"));
        assertFalse(CpfValidator.isValid("11111111111"));
        assertFalse(CpfValidator.isValid("52998224724")); // erro proposital
    }
}
