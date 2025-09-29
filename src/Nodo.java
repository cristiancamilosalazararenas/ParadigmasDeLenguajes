// Creamos la clase génerica para la clase "Nodo"
public class Nodo<T> {
    private Nodo<T> nodoSiguiente;

    public Nodo<T> getNodoSiguiente() {
        return nodoSiguiente;
    }

    public void setNodoSiguiente(Nodo<T> nodoSiguiente) {
        this.nodoSiguiente = nodoSiguiente;
    }
}