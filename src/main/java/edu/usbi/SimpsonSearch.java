package edu.usbi;

public class SimpsonSearch {
    private double p;
    private int dof;
    private double tolerance;

    public SimpsonSearch(double p, int dof, double tolerance) {
        this.p = p;
        this.dof = dof;
        this.tolerance = tolerance;
    }

    public double computeX() {
        double low = 0.0;
        double high = 10.0;
        double x = 1.0;
        
        // Ejecutamos 50 iteraciones de bisección para acotar x con máxima precisión,
        // utilizando 5000 intervalos en la integración de Simpson.
        for (int i = 0; i < 50; i++) {
            x = (low + high) / 2.0;
            
            SimpsonIntegration simpson = new SimpsonIntegration(5000, 1e-9, dof, x);
            double currentP = simpson.computeFinalValue();
            
            if (currentP < p) {
                low = x;
            } else {
                high = x;
            }
        }
        return x;
    }
}
