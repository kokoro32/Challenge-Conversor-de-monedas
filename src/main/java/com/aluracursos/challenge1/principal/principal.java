package com.aluracursos.challenge1.principal;
import com.aluracursos.challenge1.calculos.Conversion;
import com.aluracursos.challenge1.modelos.MostrarMenu;

import java.util.List;
import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Conversion conversion = new Conversion();
        List<String> monedas = List.of("USD", "ARS", "BRL", "COP");
        var opcion = 0;
        double valorDeConversion = 0;
        double valorAConvertir = 0;
        int i = 0,j = 0;
        while (opcion != 7){
            MostrarMenu.mostrarMenu();
            try{
                opcion = teclado.nextInt();
                teclado.nextLine();
                if (opcion < 1 || opcion > 7) {
                    System.out.println("Debes ingresar un número válido.");
                    opcion = 0; // para que siga el ciclo
                    continue;
                }else if (opcion == 7){
                    System.out.println("Muchas gracias por haber utilizado nuestro sistema de conversión");
                    break;
                }

                System.out.println("Ingrese el valor que deseas convertir: ");
                valorAConvertir = teclado.nextInt();
                teclado.nextLine();

                switch (opcion){
                    case 1 -> {
                        valorDeConversion = conversion.convertirMonedas(monedas.get(0), monedas.get(1));
                        i = 0;
                        j = 1;
                    }
                    case 2 -> {
                        valorDeConversion = conversion.convertirMonedas(monedas.get(1), monedas.get(0));
                        i = 1;
                        j = 0;
                    }
                    case 3 -> {
                        valorDeConversion = conversion.convertirMonedas(monedas.get(0), monedas.get(2));
                        i = 0;
                        j = 2;
                    }
                    case 4 -> {
                        valorDeConversion = conversion.convertirMonedas(monedas.get(2), monedas.get(0));
                        i = 2;
                        j = 0;
                    }
                    case 5 -> {
                        valorDeConversion = conversion.convertirMonedas(monedas.get(0), monedas.get(3));
                        i = 0;
                        j = 3;
                    }
                    case 6 -> {
                        valorDeConversion = conversion.convertirMonedas(monedas.get(3), monedas.get(0));
                        i = 3;
                        j = 0;
                    }
                }
                if (valorDeConversion != 0) {
                    System.out.println("El valor de " + valorAConvertir + " " + monedas.get(i) + " corresponde al valor final de =>>>> " + valorAConvertir*valorDeConversion +" " + monedas.get(j));
                } else {
                    continue;
                }
            }catch (RuntimeException e){
                System.out.println("Opción no válida. Intenta nuevamente.");
                teclado.nextLine();
                opcion = 0;
            }
        }
    }
}
