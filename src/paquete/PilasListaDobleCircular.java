
package paquete;
import javax.swing.JOptionPane;
public class PilasListaDobleCircular {
    public static void main(String[] args) {
        NodoDobleCircular tope = null;
        NodoDobleCircular base = null;
        byte op = 0;

        while (op != 6) {
            op = Byte.parseByte(JOptionPane.showInputDialog("""
                    Digite una opción:
                    1. Insertar (Push)
                    2. Eliminar (Pop)
                    3. Mostrar pila (hacia atrás)
                    4. Mostrar desde la base (hacia adelante)
                    5. Mostrar circularmente
                    6. Salir
                    """));

            switch (op) {
                case 1 -> {
                    String valor = JOptionPane.showInputDialog("Digite el valor (String):");
                    NodoDobleCircular nuevo = new NodoDobleCircular(valor);

                    if (tope == null) { // primera inserción
                        tope = nuevo;
                        base = nuevo;
                    } else {
                        nuevo.ant = tope;
                        nuevo.sig = base;
                        tope.sig = nuevo;
                        base.ant = nuevo;
                        tope = nuevo;
                    }
                }

                case 2 -> {
                    if (tope != null) {
                        JOptionPane.showMessageDialog(null, "Se eliminó: " + tope.dato);
                        if (tope == base) { // solo un nodo
                            tope = null;
                            base = null;
                        } else {
                            tope = tope.ant;
                            tope.sig = base;
                            base.ant = tope;
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Underflow - pila vacía");
                    }
                }

                case 3 -> {
                    if (tope != null) {
                        NodoDobleCircular aux = tope;
                        String salida = "Recorriendo de arriba hacia abajo:\n";
                        do {
                            salida += aux.dato + "\n";
                            aux = aux.ant;
                        } while (aux != tope);
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Pila vacía");
                    }
                }

                case 4 -> {
                    if (base != null) {
                        NodoDobleCircular aux = base;
                        String salida = "Recorriendo desde la base hacia arriba:\n";
                        do {
                            salida += aux.dato + "\n";
                            aux = aux.sig;
                        } while (aux != base);
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Pila vacía");
                    }
                }

                case 5 -> {
                    if (base != null) {
                        NodoDobleCircular aux = base;
                        String salida = "Recorrido circular (mostrando una vuelta completa):\n";
                        do {
                            salida += aux.dato + " → ";
                            aux = aux.sig;
                        } while (aux != base);
                        salida += "(vuelve a " + base.dato + ")";
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Pila vacía");
                    }
                }

                case 6 -> JOptionPane.showMessageDialog(null, "Gracias, programa finalizado");

                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        }
    }
}