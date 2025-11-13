
package com.mycompany.validardpi;

import java.util.Scanner;

public class ValidarDPI {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el número de DPI completo (13 dígitos): ");
        String dpi = scanner.nextLine().trim();

        if (dpi.length() != 13 || !dpi.matches("\\d+")) {
            System.out.println("❌ El DPI debe tener exactamente 13 dígitos numéricos.");
            return;
        }

        boolean esValido = validarDPI(dpi);

        if (esValido) {
            System.out.println("✅ El DPI ingresado es VÁLIDO.");
        } else {
            System.out.println("❌ El DPI ingresado es INVÁLIDO.");
        }
    }

    public static boolean validarDPI(String dpi) {
        int[] pesos = {2, 3, 4, 5, 6, 7, 8, 9}; // de derecha a izquierda

        int suma = 0;
        for (int i = 0; i < 8; i++) {
            int digito = Character.getNumericValue(dpi.charAt(7 - i)); // invertimos la posición
            suma += digito * pesos[i];
        }

        int residuo = suma % 11;
        int verificadorEsperado = 11 - residuo;

        if (verificadorEsperado == 10) return false; // no hay verificador 10 válido
        if (verificadorEsperado == 11) verificadorEsperado = 0;

        int verificadorReal = Character.getNumericValue(dpi.charAt(8)); // noveno dígito

        return verificadorEsperado == verificadorReal;
    }
}
