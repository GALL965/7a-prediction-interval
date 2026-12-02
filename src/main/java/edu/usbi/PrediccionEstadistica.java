package edu.usbi;

public class PrediccionEstadistica {
    private double[] x;
    private double[] y;
    private double xk;

    private double r;
    private double r2;
    private double tailArea;
    private double beta0;
    private double beta1;
    private double yk;
    private double range;
    private double upi;
    private double lpi;

    public PrediccionEstadistica(double[] x, double[] y, double xk) {
        if (x.length != y.length || x.length < 3) {
            throw new IllegalArgumentException("Los arreglos deben tener el mismo tamaño y al menos 3 puntos.");
        }
        this.x = x;
        this.y = y;
        this.xk = xk;
        calcularTodo();
    }

    private void calcularTodo() {
        int n = x.length;
        int dof = n - 2;

        double sumX = 0.0, sumY = 0.0, sumXY = 0.0, sumX2 = 0.0, sumY2 = 0.0;
        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
            sumXY += x[i] * y[i];
            sumX2 += x[i] * x[i];
            sumY2 += y[i] * y[i];
        }

        double xAvg = sumX / n;
        double yAvg = sumY / n;

        // Parámetros de regresión lineal
        beta1 = (sumXY - n * xAvg * yAvg) / (sumX2 - n * xAvg * xAvg);
        beta0 = yAvg - beta1 * xAvg;
        yk = beta0 + beta1 * xk;

        // Correlación r y r^2
        double numR = n * sumXY - sumX * sumY;
        double denR = Math.sqrt((n * sumX2 - sumX * sumX) * (n * sumY2 - sumY * sumY));
        r = numR / denR;
        r2 = r * r;

        // Significancia de la correlación (tail area = 1 - 2 * p)
        double tStat = (Math.abs(r) * Math.sqrt(dof)) / Math.sqrt(1.0 - r2);
        SimpsonIntegration simpson = new SimpsonIntegration(5000, 1e-9, dof, tStat);
        double p = simpson.computeFinalValue();
        tailArea = 1.0 - 2.0 * p;

        // Intervalo de predicción del 70%
        double sumSqRes = 0.0;
        double sumSqDiffX = 0.0;
        for (int i = 0; i < n; i++) {
            double res = y[i] - beta0 - beta1 * x[i];
            sumSqRes += res * res;
            double diffX = x[i] - xAvg;
            sumSqDiffX += diffX * diffX;
        }
        double sigma = Math.sqrt(sumSqRes / dof);

        // Buscamos t(0.35, dof) usando SimpsonSearch
        SimpsonSearch search = new SimpsonSearch(0.35, dof, 1e-7);
        double tCrit = search.computeX();

        range = tCrit * sigma * Math.sqrt(1.0 + (1.0 / n) + (Math.pow(xk - xAvg, 2) / sumSqDiffX));
        upi = yk + range;
        lpi = yk - range;
    }

    public double getR() { return r; }
    public double getR2() { return r2; }
    public double getTailArea() { return tailArea; }
    public double getBeta0() { return beta0; }
    public double getBeta1() { return beta1; }
    public double getYk() { return yk; }
    public double getRange() { return range; }
    public double getUpi() { return upi; }
    public double getLpi() { return lpi; }
}
