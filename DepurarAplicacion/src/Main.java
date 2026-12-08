import java.util.Scanner;

/**
 * GESTOR DE NOTAS DEL MÓDULO  (VERSIÓN CON ERRORES - ¡DEPÚRALA!)
 *
 * Pide el número de alumnos y, para cada uno, su nombre y 3 notas enteras
 * (examen 1, examen 2 y prácticas). Calcula la nota final ponderada
 * (35% + 35% + 30%), la califica y al final muestra estadísticas de la clase.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== GESTOR DE NOTAS DEL MÓDULO ===");

        // 1. Número de alumnos (entre 1 y 30) vamos a comentar si
        int numAlumnos;
        do {
            System.out.print("¿Cuántos alumnos hay en clase (1-30)? ");
            numAlumnos = sc.nextInt();
        } while (numAlumnos < 1 || numAlumnos > 30);

        // 2. Variables para las estadísticas de la clase
        double sumaNotas = 0;
        double sumaCuadrados = 0;
        double notaMax = 0;
        double notaMin = 0;
        String mejorAlumno = "";
        String peorAlumno = "";
        int aprobados = 0;
        int sobresalientes = 0;

        // 3. Procesamiento de cada alumno
        int sumaPonderada = 0;
        for (int i = 1; i < numAlumnos; i++) {
            System.out.println();
            System.out.println("--- Alumno " + i + " de " + numAlumnos + " ---");
            System.out.print("Nombre: ");
            String nombre = sc.next();

            for (int j = 1; j <= 3; j++) {
                int nota;
                do {
                    System.out.print((j == 3 ? "Nota de prácticas" : "Nota del examen " + j) + " (0-10): ");
                    nota = sc.nextInt();
                } while (nota < 0 && nota > 10);

                int peso = (j == 2) ? 30 : 35;
                sumaPonderada += nota * peso;
            }

            // Nota final con 2 decimales
            double notaFinal = sumaPonderada / 100.0;
            notaFinal = Math.round(notaFinal * 10) / 10.0;

            // Calificación
            String calificacion;
            if (notaFinal >= 9) {
                calificacion = "Sobresaliente";
                sobresalientes++;
            } else if (notaFinal >= 7) {
                calificacion = "Notable";
            } else if (notaFinal >= 6) {
                calificacion = "Bien";
            } else if (notaFinal >= 5) {
                calificacion = "Aprobado";
            } else {
                calificacion = "Suspenso";
            }

            System.out.printf("%s -> Nota final: %.2f (%s)%n", nombre, notaFinal, calificacion);

            // Estadísticas
            sumaNotas += notaFinal;
            sumaCuadrados += notaFinal * notaFinal;

            if (notaFinal > notaMax)
                notaMax = notaFinal;
            mejorAlumno = nombre;
            if (notaFinal < notaMin) {
                notaMin = notaFinal;
                peorAlumno = nombre;
            }
            if (notaFinal > 5) {
                aprobados++;
            }
        }

        // 4. Resumen de la clase
        double media = sumaNotas / numAlumnos;
        double varianza = sumaCuadrados / numAlumnos - Math.pow(media, 2);
        double desviacion = Math.pow(varianza, 1 / 2);
        double porcentajeAprobados = aprobados / numAlumnos * 100;

        System.out.println();
        System.out.println("=== RESUMEN DE LA CLASE ===");
        System.out.printf("Nota media: %.2f%n", media);
        System.out.printf("Desviación típica: %.2f%n", desviacion);
        System.out.printf("Nota máxima: %.2f (%s)%n", notaMax, mejorAlumno);
        System.out.printf("Nota mínima: %.2f (%s)%n", notaMin, peorAlumno);
        System.out.printf("Aprobados: %d de %d (%.1f%%)%n", aprobados, numAlumnos, porcentajeAprobados);
        System.out.println("Sobresalientes: " + sobresalientes);
    }
}
