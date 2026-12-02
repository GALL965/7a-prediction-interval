package edu.usbi;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Datos de la Tabla 1 (Programas 1 al 10)
        double[] estProxy = {130, 650, 99, 150, 128, 302, 95, 945, 368, 961};
        double[] actSize  = {186, 699, 132, 272, 291, 331, 199, 1890, 788, 1601};
        double[] actHours = {15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2};

        imprimirResultado("Test 1 (Tabla 1: Est. Proxy vs Actual Size, xk=386)",
                new PrediccionEstadistica(estProxy, actSize, 386.0));

        imprimirResultado("Test 2 (Tabla 1: Est. Proxy vs Actual Hours, xk=386)",
                new PrediccionEstadistica(estProxy, actHours, 386.0));

        // Leer datos históricos propios desde datos-historicos.txt
        List<Double> listaProxy = new ArrayList<>();
        List<Double> listaSize  = new ArrayList<>();
        List<Double> listaHours = new ArrayList<>();
        double xkProg7 = 155.0;

        try (BufferedReader br = new BufferedReader(new FileReader("datos-historicos.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) {
                    continue;
                }
                if (linea.startsWith("XK=")) {
                    xkProg7 = Double.parseDouble(linea.substring(3).trim());
                } else {
                    String[] partes = linea.split(",");
                    listaProxy.add(Double.parseDouble(partes[1].trim()));
                    listaSize.add(Double.parseDouble(partes[2].trim()));
                    listaHours.add(Double.parseDouble(partes[3].trim()));
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo leer datos-historicos.txt: " + e.getMessage());
            return;
        }

        double[] histProxy = listaProxy.stream().mapToDouble(Double::doubleValue).toArray();
        double[] histSize  = listaSize.stream().mapToDouble(Double::doubleValue).toArray();
        double[] histHours = listaHours.stream().mapToDouble(Double::doubleValue).toArray();

        imprimirResultado("Test 3 (Programas 3, 5, 6: Est. Proxy vs Actual Size, xk=" + xkProg7 + ")",
                new PrediccionEstadistica(histProxy, histSize, xkProg7));

        imprimirResultado("Test 4 (Programas 3, 5, 6: Est. Proxy vs Actual Hours, xk=" + xkProg7 + ")",
                new PrediccionEstadistica(histProxy, histHours, xkProg7));
    }

    private static void imprimirResultado(String titulo, PrediccionEstadistica res) {
        System.out.println("==================================================");
        System.out.println(titulo);
        System.out.println("--------------------------------------------------");
        System.out.printf("r_x,y     : %.9f%n", res.getR());
        System.out.printf("r^2       : %.9f%n", res.getR2());
        System.out.printf("tail area : %.5E%n", res.getTailArea());
        System.out.printf("beta_0    : %.8f%n", res.getBeta0());
        System.out.printf("beta_1    : %.9f%n", res.getBeta1());
        System.out.printf("y_k       : %.7f%n", res.getYk());
        System.out.printf("Range     : %.7f%n", res.getRange());
        System.out.printf("UPI (70%%) : %.7f%n", res.getUpi());
        System.out.printf("LPI (70%%) : %.7f%n%n", res.getLpi());
    }
}
