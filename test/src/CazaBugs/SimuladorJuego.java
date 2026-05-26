package CazaBugs;

public class SimuladorJuego {
    public static void main(String[] args) {
        int dañoBase = 50;
        boolean pocionActiva = true;

        int dañoFinal = calcularDaño(dañoBase, pocionActiva);

        System.out.println("El daño final calculado es: " + dañoFinal);
    }

    public static int calcularDaño(int daño, boolean pocionActiva) {
        if (pocionActiva) {
            daño = daño * 2;
        }
        return daño;
    }
}

