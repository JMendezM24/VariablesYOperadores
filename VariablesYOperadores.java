import java.util.InputMismatchException;
import java.util.Scanner;

public class VariablesYOperadores {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion = 0;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    declaracionVariables();
                    break;
                case 2:
                    operacionesMatematicas();
                    break;
                case 3:
                    operacionesLogicas();
                    break;
                case 4:
                    clasificacionEdad();
                    break;
                case 5:
                    diaSemana();
                    break;
                case 6:
                    verificacionAcceso();
                    break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println(" Opción inválida.");
            }

        } while (opcion != 7);

        scanner.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n=========== MENU PRINCIPAL ===========");
        System.out.println("1. Declaración y uso de variables");
        System.out.println("2. Operaciones matemáticas");
        System.out.println("3. Operaciones lógicas");
        System.out.println("4. Clasificación de edad");
        System.out.println("5. Día de la semana");
        System.out.println("6. Verificación de acceso");
        System.out.println("7. Salir");
        System.out.println("======================================");
    }

    /* ===============================
       MÉTODOS CON VALIDACIÓN
    =============================== */

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("⚠ Error: Debe ingresar un número entero.");
                scanner.nextLine();
            }
        }
    }

    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println(" Error: Debe ingresar un número decimal.");
                scanner.nextLine();
            }
        }
    }

    /* ===============================
       1️⃣ DECLARACIÓN VARIABLES
    =============================== */

    public static void declaracionVariables() {

        int numeroEntero = leerEntero("Ingrese un número entero: ");
        double numeroDouble = leerDouble("Ingrese un número decimal: ");

        scanner.nextLine();
        System.out.print("Ingrese un texto: ");
        String texto = scanner.nextLine();

        System.out.print("Ingrese true o false: ");
        boolean valorBooleano = scanner.nextBoolean();

        System.out.println("\nValores ingresados:");
        System.out.println("Entero: " + numeroEntero);
        System.out.println("Double: " + numeroDouble);
        System.out.println("Texto: " + texto);
        System.out.println("Booleano: " + valorBooleano);
    }

    /* ===============================
       2️⃣ OPERACIONES MATEMÁTICAS
    =============================== */

public static void operacionesMatematicas() {

    System.out.println("\n=== OPERACIONES MATEMATICAS ===");

    /* ==============================
       1️⃣ INT
    ============================== */
    int num1 = leerEntero("Ingrese el primer número (int): ");
    int num2 = leerEntero("Ingrese el segundo número (int): ");

    System.out.println("\n--- Resultados con int ---");
    System.out.println("Suma: " + (num1 + num2));
    System.out.println("Resta: " + (num1 - num2));
    System.out.println("Multiplicación: " + (num1 * num2));

    if (num2 != 0) {
        System.out.println("División: " + (num1 / num2));
    } else {
        System.out.println("No se puede dividir entre 0.");
    }

    /* ==============================
       2️⃣ DOUBLE
    ============================== */
    double d1 = (double) num1;
    double d2 = (double) num2;

    System.out.println("\n--- Resultados con double ---");
    System.out.println("Suma: " + (d1 + d2));
    System.out.println("Resta: " + (d1 - d2));
    System.out.println("Multiplicación: " + (d1 * d2));
    System.out.println("División: " + (d1 / d2));

    /* ==============================
       3️⃣ FLOAT
    ============================== */
    float f1 = (float) num1;
    float f2 = (float) num2;

    System.out.println("\n--- Resultados con float ---");
    System.out.println("Suma: " + (f1 + f2));
    System.out.println("Resta: " + (f1 - f2));
    System.out.println("Multiplicación: " + (f1 * f2));
    System.out.println("División: " + (f1 / f2));

    /* ==============================
       4️⃣ SHORT
    ============================== */
    short s1 = (short) num1;
    short s2 = (short) num2;

    System.out.println("\n--- Resultados con short ---");
    System.out.println("Suma: " + (short)(s1 + s2));
    System.out.println("Resta: " + (short)(s1 - s2));
    System.out.println("Multiplicación: " + (short)(s1 * s2));

    if (s2 != 0) {
        System.out.println("División: " + (short)(s1 / s2));
    } else {
        System.out.println("No se puede dividir entre 0.");
    }

    /* ==============================
       5️⃣ BYTE
    ============================== */
    byte b1 = (byte) num1;
    byte b2 = (byte) num2;

    System.out.println("\n--- Resultados con byte ---");
    System.out.println("Suma: " + (byte)(b1 + b2));
    System.out.println("Resta: " + (byte)(b1 - b2));
    System.out.println("Multiplicación: " + (byte)(b1 * b2));

    if (b2 != 0) {
        System.out.println("División: " + (byte)(b1 / b2));
    } else {
        System.out.println("No se puede dividir entre 0.");
    }

    /* ==============================
       🔎 ANÁLISIS
    ============================== */
    System.out.println("\n=== ANÁLISIS DE DIVISIÓN ENTERA ===");
    System.out.println("Cuando se dividen dos valores int, Java realiza división entera.");
    System.out.println("Esto significa que elimina la parte decimal.");
    System.out.println("Ejemplo: 5 / 2 = 2");
    System.out.println("En cambio, con double o float el resultado conserva decimales.");
}
    /* ===============================
       3️⃣ OPERACIONES LÓGICAS
    =============================== */

    public static void operacionesLogicas() {

        int a = leerEntero("Ingrese primer número: ");
        int b = leerEntero("Ingrese segundo número: ");

        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a > 0 && b > 0: " + (a > 0 && b > 0));
        System.out.println("a > 0 || b > 0: " + (a > 0 || b > 0));
    }

    /* ===============================
       4️⃣ CLASIFICACIÓN EDAD
    =============================== */

    public static void clasificacionEdad() {

        int edad = leerEntero("Ingrese su edad: ");

        if (edad < 12) {
            System.out.println("Usted es: Niño");
        } else if (edad <= 17) {
            System.out.println("Usted es: Adolescente");
        } else if (edad <= 59) {
            System.out.println("Usted es: Adulto");
        } else {
            System.out.println("Usted es: Adulto mayor");
        }
    }

    /* ===============================
       5️⃣ DÍA DE LA SEMANA
    =============================== */

    public static void diaSemana() {

        int dia = leerEntero("Ingrese un número del 1 al 7: ");

        switch (dia) {
            case 1: System.out.println("Lunes"); break;
            case 2: System.out.println("Martes"); break;
            case 3: System.out.println("Miércoles"); break;
            case 4: System.out.println("Jueves"); break;
            case 5: System.out.println("Viernes"); break;
            case 6: System.out.println("Sábado"); break;
            case 7: System.out.println("Domingo"); break;
            default: System.out.println("Número inválido.");
        }
    }

    /* ===============================
       6️⃣ VERIFICACIÓN ACCESO
    =============================== */

    public static void verificacionAcceso() {

        scanner.nextLine();

        String usuarioCorrecto = "admin";
        String passwordCorrecto = "1234";

        System.out.print("Ingrese usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Ingrese contraseña: ");
        String password = scanner.nextLine();

        if (!usuario.equals(usuarioCorrecto)) {
            System.out.println("Usuario no registrado");
        } else if (!password.equals(passwordCorrecto)) {
            System.out.println("Contraseña incorrecta");
        } else {
            System.out.println("Acceso concedido");
        }
    }
}