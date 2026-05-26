package CazaBugs;

public class CazaBug {
    public static void main(String[] args) {
        int[] notasAlumnos = {8, 7, 9, 6}; // La suma da 30. El promedio debería ser 7.5
        
        double promedioCurso = calcularPromedio(notasAlumnos);
        
        System.out.println("El promedio final del curso es: " + promedioCurso);
    }

    public static double calcularPromedio(int[] notas) {
        int sumaTotal = 0;
        int cantidadExamenes = 0;

        for (int i = 0; i < notas.length; i++) {
            sumaTotal += notas[i];
            cantidadExamenes++;
        }

        double resultado = (double) sumaTotal / cantidadExamenes;
        return resultado;
    }

}

