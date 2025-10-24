package com.macchanger.unitvmac;

import org.junit.Test;
import static org.junit.Assert.*;

public class MACGeneratorTest {

    /**
     * Testa a geração de endereços MAC aleatórios
     */
    @Test
    public void testGenerateRandomMAC() {
        String baseMac = "9c:00:d3:d9:c4:21";
        String[] generatedMacs = new String[10];

        // Gerar 10 MACs diferentes
        for (int i = 0; i < 10; i++) {
            generatedMacs[i] = generateRandomMAC(baseMac);
            System.out.println("Generated MAC " + (i + 1) + ": " + generatedMacs[i]);
        }

        // Verificar que todos os MACs começam com os 2 primeiros octetos
        for (String mac : generatedMacs) {
            assertTrue("MAC deve começar com 9c:00", mac.startsWith("9c:00"));
        }

        // Verificar que pelo menos alguns MACs são diferentes
        boolean hasDifferences = false;
        for (int i = 0; i < generatedMacs.length - 1; i++) {
            if (!generatedMacs[i].equals(generatedMacs[i + 1])) {
                hasDifferences = true;
                break;
            }
        }
        assertTrue("Deve haver variação nos MACs gerados", hasDifferences);
    }

    /**
     * Testa o formato do MAC gerado
     */
    @Test
    public void testMACFormat() {
        String baseMac = "9c:00:d3:d9:c4:21";
        String generatedMac = generateRandomMAC(baseMac);

        // Verificar formato XX:XX:XX:XX:XX:XX
        String[] parts = generatedMac.split(":");
        assertEquals("MAC deve ter 6 octetos", 6, parts.length);

        for (String part : parts) {
            assertEquals("Cada octeto deve ter 2 caracteres", 2, part.length());
            assertTrue("Cada octeto deve ser hexadecimal válido", isValidHex(part));
        }
    }

    /**
     * Verifica se uma string é um número hexadecimal válido
     */
    private boolean isValidHex(String hex) {
        try {
            Integer.parseInt(hex, 16);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Gera um MAC aleatório mantendo os 2 primeiros octetos
     */
    private String generateRandomMAC(String baseMac) {
        String[] parts = baseMac.split(":");
        if (parts.length < 6) {
            return baseMac;
        }

        StringBuilder newMac = new StringBuilder();
        newMac.append(parts[0]).append(":").append(parts[1]).append(":");

        for (int i = 0; i < 4; i++) {
            int random = (int) (Math.random() * 256);
            newMac.append(String.format("%02x", random));
            if (i < 3) {
                newMac.append(":");
            }
        }

        return newMac.toString();
    }
}

