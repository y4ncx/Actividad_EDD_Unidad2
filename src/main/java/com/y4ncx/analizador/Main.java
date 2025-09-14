package com.y4ncx.analizador;

import org.w3c.dom.ls.LSOutput;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Uso: java -jar target/analizador-1.0.0-shaded.jar src/main/resources/numeros.txt estadisticas.txt ordenado.txt\n");
            System.exit(1);
        }

        Path entrada = Paths.get(args[0]);
        Path salidaEstadisticas = Paths.get(args[1]);
        Path salidaOrdenado = Paths.get(args[2]);

        try {
            List<Double> datos = AnalizadorNumeros.LeerNumerosDesdeArchivo(entrada);
            if (datos.isEmpty()) {
                System.out.println("El archivo no contiene numeros validos");
                System.exit(2);
            }

            String resumen = AnalizadorNumeros.generarResumen(datos);
            Files.writeString(salidaEstadisticas, resumen);

            List<Double> ordenado = AnalizadorNumeros.ordenar(datos, true);
            AnalizadorNumeros.guardarListaEnArchivo(ordenado, salidaOrdenado);

            System.out.println("Analisis completado");
            System.out.println(resumen);
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
            System.exit(3);
        } catch (NumberFormatException e) {
            System.err.println("Formato de numero invalido en el archivo: " + e.getMessage());
            System.exit(4);
        }


    }
}
