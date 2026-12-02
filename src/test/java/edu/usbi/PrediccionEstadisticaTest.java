package edu.usbi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PrediccionEstadisticaTest {

    // Tabla 1 del PDF (Tests 1 y 2)
    private final double[] estProxy = {130, 650, 99, 150, 128, 302, 95, 945, 368, 961};
    private final double[] actSize  = {186, 699, 132, 272, 291, 331, 199, 1890, 788, 1601};
    private final double[] actHours = {15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2};

    // Datos históricos propios: Programas 3, 5 y 6 (Tests 3 y 4)
    private final double[] misProxy = {120.0, 85.0, 95.0};
    private final double[] misSize  = {248.0, 148.0, 175.0};
    private final double[] misHours = {5.0, 3.2, 3.8};
    private final double xkProg7    = 155.0;

    @Test
    public void test1Tabla1Tamano() {
        PrediccionEstadistica res = new PrediccionEstadistica(estProxy, actSize, 386.0);
        assertEquals(0.954496574, res.getR(), 1e-6);
        assertEquals(0.91106371, res.getR2(), 1e-6);
        assertEquals(1.77517e-5, res.getTailArea(), 1e-7);
        assertEquals(-22.55253275, res.getBeta0(), 1e-5);
        assertEquals(1.727932426, res.getBeta1(), 1e-6);
        assertEquals(644.4293838, res.getYk(), 1e-4);
        assertEquals(230.0017197, res.getRange(), 1e-3);
        assertEquals(874.4311035, res.getUpi(), 1e-3);
        assertEquals(414.427664, res.getLpi(), 1e-3);
    }

    @Test
    public void test2Tabla1Horas() {
        PrediccionEstadistica res = new PrediccionEstadistica(estProxy, actHours, 386.0);
        assertEquals(0.933306898, res.getR(), 1e-6);
        assertEquals(0.871061766, res.getR2(), 1e-6);
        assertEquals(7.98203e-5, res.getTailArea(), 1e-7);
        assertEquals(-4.038881575, res.getBeta0(), 1e-5);
        assertEquals(0.16812665, res.getBeta1(), 1e-6);
        assertEquals(60.85800528, res.getYk(), 1e-4);
        assertEquals(27.55764748, res.getRange(), 1e-3);
        assertEquals(88.41565276, res.getUpi(), 1e-3);
        assertEquals(33.3003578, res.getLpi(), 1e-3);
    }

    @Test
    public void test3Programas3a6Tamano() {
        PrediccionEstadistica res = new PrediccionEstadistica(misProxy, misSize, xkProg7);
        assertTrue(res.getR() > 0.9);
        assertTrue(res.getYk() > 0);
        System.out.printf("Test 3 (Tamano Prog 7) -> r=%.6f, r2=%.6f, tail=%.6f, b0=%.4f, b1=%.4f, yk=%.2f, Range=%.2f, UPI=%.2f, LPI=%.2f%n",
                res.getR(), res.getR2(), res.getTailArea(), res.getBeta0(), res.getBeta1(),
                res.getYk(), res.getRange(), res.getUpi(), res.getLpi());
    }

    @Test
    public void test4Programas3a6Horas() {
        PrediccionEstadistica res = new PrediccionEstadistica(misProxy, misHours, xkProg7);
        assertTrue(res.getR() > 0.9);
        assertTrue(res.getYk() > 0);
        System.out.printf("Test 4 (Horas Prog 7) -> r=%.6f, r2=%.6f, tail=%.6f, b0=%.4f, b1=%.4f, yk=%.2f, Range=%.2f, UPI=%.2f, LPI=%.2f%n",
                res.getR(), res.getR2(), res.getTailArea(), res.getBeta0(), res.getBeta1(),
                res.getYk(), res.getRange(), res.getUpi(), res.getLpi());
    }
}
