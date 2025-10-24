package com.macchanger.unitvmac;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppDetectionTest {

    /**
     * Testa a validação do nome do pacote
     */
    @Test
    public void testPackageNameValidation() {
        String validPackage = "com.unitv2024.unitv";
        String invalidPackage = "";
        String nullPackage = null;

        assertTrue("Pacote válido deve ser aceito", isValidPackageName(validPackage));
        assertFalse("Pacote vazio deve ser rejeitado", isValidPackageName(invalidPackage));
        assertFalse("Pacote nulo deve ser rejeitado", isValidPackageName(nullPackage));
    }

    /**
     * Testa o formato do nome do pacote
     */
    @Test
    public void testPackageNameFormat() {
        String validPackage = "com.unitv2024.unitv";
        String[] parts = validPackage.split("\\.");

        assertTrue("Pacote deve ter pelo menos 2 partes", parts.length >= 2);
        for (String part : parts) {
            assertFalse("Cada parte do pacote não deve estar vazia", part.isEmpty());
        }
    }

    /**
     * Verifica se um nome de pacote é válido
     */
    private boolean isValidPackageName(String packageName) {
        if (packageName == null || packageName.trim().isEmpty()) {
            return false;
        }

        // Verificar se contém pelo menos um ponto
        if (!packageName.contains(".")) {
            return false;
        }

        // Verificar se não começa ou termina com ponto
        if (packageName.startsWith(".") || packageName.endsWith(".")) {
            return false;
        }

        return true;
    }
}

