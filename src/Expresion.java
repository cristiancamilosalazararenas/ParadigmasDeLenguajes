// Creamos la clase génerica para la clase "Pila"
public class Expresion<T> {
    private Pila<T> pila;

    public Expresion() {
        pila = new Pila<>();
    }

    public void evaluar(String expresion) {
        for (char c : expresion.toCharArray()) {
            if (c == '(') {
                pila.almacenar(); // Agregamos un nodo a la pila
            } else if (c == ')') {
                if (pila.estaVacio()) {
                    System.out.println("Expresión desbalanceada.");
                    return;
                }
                pila.eliminar(); // Eliminamos un nodo de la pila
            }
        }

        if (pila.tamanio() == 0) {
            System.out.println("Expresión balanceada");
        } else {
            System.out.println("Expresión desbalanceada.");
        }
    }
}

