import javax.swing.JOptionPane;


class Cola {

    int datos[] = new int[20];
    int frente = 0;
    int fin = -1;

    boolean isEmpty() {
        return fin < frente;
    }

    void enqueue(int x) {
        fin = fin + 1;
        datos[fin] = x;
    }

    int dequeue() {

        if (isEmpty()) {
            System.out.println("cola vacia");
            return -1;
        }

        int temp = datos[frente];
        frente = frente + 1;
        return temp;
    }

    int peek() {

        if (isEmpty()) {
            return -1;
        }

        return datos[frente];
    }
}



class ColaCircular {

    String estaciones[] = {"bebidas", "comida", "snacks"};
    int front = 0;

    void siguiente() {

        System.out.println("estacion actual: " + estaciones[front]);
        front = (front + 1) % estaciones.length;

    }

}



class Pila {

    String datos[] = new String[20];
    int tope = -1;

    boolean isEmpty() {
        return tope == -1;
    }

    void push(String x) {
        tope = tope + 1;
        datos[tope] = x;
    }

    String pop() {

        if (isEmpty()) {
            return "pila vacia";
        }

        String temp = datos[tope];
        tope = tope - 1;
        return temp;
    }

    String peek() {

        if (isEmpty()) {
            return "vacia";
        }

        return datos[tope];
    }

}



class Nodo {

    String dato;
    Nodo sig;

    Nodo(String d) {
        dato = d;
        sig = null;
    }

}



class Lista {

    Nodo head = null;

    void agregar(String x) {

        Nodo nuevo = new Nodo(x);

        if (head == null) {
            head = nuevo;
        } else {

            Nodo temp = head;

            while (temp.sig != null) {
                temp = temp.sig;
            }

            temp.sig = nuevo;

        }
    }

    void eliminar(String x) {

        if (head == null) {
            return;
        }

        if (head.dato.equals(x)) {
            head = head.sig;
            return;
        }

        Nodo temp = head;

        while (temp.sig != null) {

            if (temp.sig.dato.equals(x)) {
                temp.sig = temp.sig.sig;
                return;
            }

            temp = temp.sig;
        }

        System.out.println("no existe");
    }

    void mostrar() {

        Nodo temp = head;

        while (temp != null) {
            System.out.println(temp.dato);
            temp = temp.sig;
        }

    }

}




public class Cafeteria {

    public static void main(String[] args) {

        Cola cola = new Cola();
        ColaCircular estaciones = new ColaCircular();
        Pila pila = new Pila();
        Lista lista = new Lista();

        int op = -1;

        while (op != 0) {
            String menu = "MENU\n"
                        + "1 agregar turno\n"
                        + "2 atender cliente\n"
                        + "3 ver siguiente turno\n"
                        + "4 rotar estacion\n"
                        + "5 nuevo pedido\n"
                        + "6 deshacer pedido\n"
                        + "7 agregar producto\n"
                        + "8 eliminar producto\n"
                        + "9 mostrar productos\n"
                        + "0 salir";

            String input = JOptionPane.showInputDialog(null, menu, "Cafeteria", JOptionPane.PLAIN_MESSAGE);
            if (input == null) {
                break;
            }
            try {
                op = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opción no válida", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (op) {
                case 1:
                    String turnoStr = JOptionPane.showInputDialog(null, "turno:", "Agregar turno", JOptionPane.PLAIN_MESSAGE);
                    if (turnoStr != null) {
                        try {
                            int t = Integer.parseInt(turnoStr.trim());
                            cola.enqueue(t);
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Turno debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "atendiendo: " + cola.dequeue());
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "siguiente: " + cola.peek());
                    break;
                case 4:
                    estaciones.siguiente();
                    break;
                case 5:
                    String p = JOptionPane.showInputDialog(null, "pedido:", "Nuevo pedido", JOptionPane.PLAIN_MESSAGE);
                    if (p != null) {
                        pila.push(p);
                    }
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "pedido eliminado: " + pila.pop());
                    break;
                case 7:
                    String pr = JOptionPane.showInputDialog(null, "producto:", "Agregar producto", JOptionPane.PLAIN_MESSAGE);
                    if (pr != null) {
                        lista.agregar(pr);
                    }
                    break;
                case 8:
                    String pe = JOptionPane.showInputDialog(null, "producto a eliminar:", "Eliminar producto", JOptionPane.PLAIN_MESSAGE);
                    if (pe != null) {
                        lista.eliminar(pe);
                    }
                    break;
                case 9:

                    StringBuilder sb = new StringBuilder();
                    Nodo temp = lista.head;
                    while (temp != null) {
                        sb.append(temp.dato).append("\n");
                        temp = temp.sig;
                    }
                    JOptionPane.showMessageDialog(null, sb.length() > 0 ? sb.toString() : "(vacío)", "Productos", JOptionPane.PLAIN_MESSAGE);
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "fin del programa");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "opcion no valida", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

    }
}