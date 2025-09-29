import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Expresion expresion = new Expresion();

        System.out.print("Ingrese una expresión: ");
        String expresionUsuario = scanner.nextLine();

        expresion.evaluar(expresionUsuario);

        scanner.close();
    }
}
