
package paquete;

import javax.swing.JOptionPane;

class NodoDobleCircular {
    String dato;
    NodoDobleCircular sig;
    NodoDobleCircular ant;

    public NodoDobleCircular(String d) {
        dato = d;
        sig = this; // al inicio se apunta a sí mismo
        ant = this;
    }
}

