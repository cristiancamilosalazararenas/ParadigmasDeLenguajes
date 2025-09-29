// Creamos la clase génerica para la clase "Pila"
public class Pila<T> {
    private Nodo<T> cabezaPila;
    private int tamanio; // Atributo para saber la cantidad de nodos que hay en la pila

    public boolean estaVacio() {
        return cabezaPila == null; // Aquí retornamos el típico verdadero o falso
    }

    public void almacenar() {
        Nodo<T> nuevo = new Nodo<>();
        nuevo.setNodoSiguiente(cabezaPila);
        cabezaPila = nuevo;
        tamanio++;
    }

    public void eliminar() {
        if (!estaVacio()) {
            cabezaPila = cabezaPila.getNodoSiguiente();
            tamanio--;
        }
    }

    public Nodo<T> mirar() {
        return cabezaPila;
    }

    public int tamanio() {
        return tamanio;
    }
}
