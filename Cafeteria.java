import javax.swing.JOptionPane;


class Cola {

    int datos[] = new int[20];
    int frente = 0;
    

    
    int fin = -1;

    boolean isEmpty() {
        return fin < frente;
    }

    int size() {
        if (isEmpty()) return 0;
        return fin - frente + 1;
    }

    void enqueue(int x) {
        // ensure capacity; if array full at the end, but there is space at front, shift
        if (fin + 1 >= datos.length) {
            if (frente > 0) {
                // shift elements to start
                int j = 0;
                for (int i = frente; i <= fin; i++) {
                    datos[j++] = datos[i];
                }
                fin = j - 1;
                frente = 0;
            } else {
                // expand
                int nuevo[] = new int[datos.length * 2];
                int j = 0;
                for (int i = frente; i <= fin; i++) {
                    nuevo[j++] = datos[i];
                }
                datos = nuevo;
                frente = 0;
                fin = j - 1;
            }
        }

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
        // reset indices when queue becomes empty to avoid unbounded growth
        if (frente > fin) {
            frente = 0;
            fin = -1;
        }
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
    // personal asignado a cada estacion (null = sin personal)
    String asignado[] = new String[estaciones.length];

    // cola de espera de personal cuando no hay estaciones libres
    String colaPersonal[] = new String[50];
    int cpFront = 0;
    int cpRear = -1;

    // índice de asignación rotativa
    int nextAssign = 0;

    void siguiente() {
        System.out.println("estacion actual: " + estaciones[front] + " - personal: " + (asignado[front] == null ? "(vacía)" : asignado[front]));
        front = (front + 1) % estaciones.length;
    }

    void asignarPersonal(String nombre) {
        // buscar la siguiente estación usando nextAssign
        for (int i = 0; i < estaciones.length; i++) {
            int idx = (nextAssign + i) % estaciones.length;
            if (asignado[idx] == null) {
                asignado[idx] = nombre;
                nextAssign = (idx + 1) % estaciones.length;
                System.out.println("Personal " + nombre + " asignado a " + estaciones[idx]);
                return;
            }
        }

        // si no hay estaciones libres, encolar al personal
        enqueuePersonal(nombre);
        System.out.println("Todas las estaciones ocupadas. " + nombre + " en cola de espera.");
    }

    void liberarEstacion(int idx) {
        if (idx < 0 || idx >= estaciones.length) {
            System.out.println("índice de estación inválido");
            return;
        }

        asignado[idx] = null;
        // si hay personal en cola, asignarlo inmediatamente
        if (!isPersonalColaEmpty()) {
            String siguiente = dequeuePersonal();
            asignado[idx] = siguiente;
            System.out.println("Personal " + siguiente + " asignado a " + estaciones[idx] + " desde la cola");
        } else {
            System.out.println("Estación " + estaciones[idx] + " liberada");
        }
    }

    void mostrarAsignaciones() {
        for (int i = 0; i < estaciones.length; i++) {
            System.out.println(estaciones[i] + " -> " + (asignado[i] == null ? "(vacía)" : asignado[i]));
        }
        // mostrar cola de personal
        if (!isPersonalColaEmpty()) {
            System.out.print("Cola de espera de personal: ");
            int i = cpFront;
            while (i <= cpRear) {
                System.out.print(colaPersonal[i] + (i == cpRear ? "" : ", "));
                i++;
            }
            System.out.println();
        }
    }

    String getAsignaciones() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < estaciones.length; i++) {
            sb.append(estaciones[i]).append(" -> ").append(asignado[i] == null ? "(vacía)" : asignado[i]).append("\n");
        }
        if (!isPersonalColaEmpty()) {
            sb.append("Cola de espera de personal: ");
            int i = cpFront;
            while (i <= cpRear) {
                sb.append(colaPersonal[i]);
                if (i != cpRear) sb.append(", ");
                i++;
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    void enqueuePersonal(String nombre) {
        cpRear = cpRear + 1;
        if (cpRear >= colaPersonal.length) {
            // expandir
            String nuevo[] = new String[colaPersonal.length * 2];
            int j = 0;
            for (int i = cpFront; i <= cpRear - 1; i++) nuevo[j++] = colaPersonal[i];
            colaPersonal = nuevo;
            cpFront = 0;
            cpRear = j - 1;
            cpRear = cpRear + 1;
        }
        colaPersonal[cpRear] = nombre;
    }

    String dequeuePersonal() {
        if (isPersonalColaEmpty()) return null;
        String t = colaPersonal[cpFront];
        cpFront = cpFront + 1;
        if (cpFront > cpRear) {
            cpFront = 0;
            cpRear = -1;
        }
        return t;
    }

    boolean isPersonalColaEmpty() {
        return cpRear < cpFront;
    }

}



class Pila {

    String datos[] = new String[20];
    int tope = -1;

    boolean isEmpty() {
        return tope == -1;
    }

    int size() {
        return tope + 1;
    }

    void push(String x) {
        if (tope + 1 >= datos.length) {
            String nuevo[] = new String[datos.length * 2];
            for (int i = 0; i <= tope; i++) nuevo[i] = datos[i];
            datos = nuevo;
        }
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

    String listar() {
        if (isEmpty()) return "(vacío)";
        StringBuilder sb = new StringBuilder();
        for (int i = tope; i >= 0; i--) {
            sb.append(datos[i]).append("\n");
        }
        return sb.toString();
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

    void insertarEn(String x, int pos) {

        Nodo nuevo = new Nodo(x);

        if (pos <= 0 || head == null) {
            // insertar al inicio
            nuevo.sig = head;
            head = nuevo;
            return;
        }

        Nodo temp = head;
        int idx = 0;
        while (temp.sig != null && idx < pos - 1) {
            temp = temp.sig;
            idx++;
        }

        // insertar después de temp
        nuevo.sig = temp.sig;
        temp.sig = nuevo;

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
                        + "3 ver siguiente turno y cantidad en espera\n"
                        + "4 rotar estacion\n"
                        + "5 nuevo pedido\n"
                        + "6 deshacer pedido\n"
                        + "7 agregar producto\n"
                        + "8 eliminar producto\n"
                        + "9 mostrar productos\n"
                        + "10 insertar producto en posicion\n"
                        + "11 asignar personal a estacion\n"
                        + "12 liberar estacion\n"
                        + "13 mostrar asignaciones de estaciones\n"
                        + "14 ver ultimo pedido\n"
                        + "15 mostrar historial de pedidos\n"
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
                    JOptionPane.showMessageDialog(null, "siguiente: " + cola.peek() + "\n en espera: " + cola.size());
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
                case 11:
                    String nombre = JOptionPane.showInputDialog(null, "Nombre del personal:", "Asignar personal", JOptionPane.PLAIN_MESSAGE);
                    if (nombre != null && nombre.trim().length() > 0) {
                        estaciones.asignarPersonal(nombre.trim());
                        JOptionPane.showMessageDialog(null, "Asignación solicitada.", "Asignar", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;
                case 12:
                    String idxStr = JOptionPane.showInputDialog(null, "Índice de estación a liberar (0=bebidas,1=comida,2=snacks):", "Liberar estación", JOptionPane.PLAIN_MESSAGE);
                    if (idxStr != null) {
                        try {
                            int idx = Integer.parseInt(idxStr.trim());
                            estaciones.liberarEstacion(idx);
                            JOptionPane.showMessageDialog(null, "Operación realizada.", "Liberar", JOptionPane.INFORMATION_MESSAGE);
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Índice inválido", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    break;
                case 13:
                    JOptionPane.showMessageDialog(null, estaciones.getAsignaciones(), "Asignaciones", JOptionPane.PLAIN_MESSAGE);
                    break;
                case 14:
                    JOptionPane.showMessageDialog(null, "Último pedido: " + pila.peek(), "Último pedido", JOptionPane.PLAIN_MESSAGE);
                    break;
                case 15:
                    JOptionPane.showMessageDialog(null, pila.listar(), "Historial de pedidos (tope->base)", JOptionPane.PLAIN_MESSAGE);
                    break;
                case 10:
                    String prPos = JOptionPane.showInputDialog(null, "producto:", "Insertar producto", JOptionPane.PLAIN_MESSAGE);
                    if (prPos != null) {
                        String posStr = JOptionPane.showInputDialog(null, "posición (0=inicio):", "Posición", JOptionPane.PLAIN_MESSAGE);
                        if (posStr != null) {
                            try {
                                int position = Integer.parseInt(posStr.trim());
                                lista.insertarEn(prPos, position);
                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null, "Posición inválida", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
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