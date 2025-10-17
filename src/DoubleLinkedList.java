public class DoubleLinkedList {
    Node head;

    //Método para añadir
    public void add(int data){
        //Creamos un nuevo nodo
        Node newNode = new Node(data);

        //Verificamos si la cabeza esta vacía
        if(head == null){
            head = newNode;
            return;
        }
        //Creamos la variable actual para recorrer
        Node current = head;
        while (current.next!=null) {
            //Si no esta vacio nos pasamos al siguiente nodo para llegar al final
            current = current.next;
        }
        //Creamos el nuevo nodo
        current.next = newNode;
        //En el nuevo nodo guarda la referencia del anterior
        newNode.prev = current;
    }

    public void delete(int data) {
    if (head == null) {
        System.out.println("La lista está vacía");
        return;
    }

    Node current = head;

    // buscar el nodo con ese valor
    while (current != null && current.data != data) {
        current = current.next;
    }

    // si no se encontró
    if (current == null) {
        System.out.println("No se encontró el valor " + data);
        return;
    }

    // si el nodo es la cabeza
    if (current == head) {
        head = current.next;
        if (head != null)
            head.prev = null;
    } 
    // si el nodo está en medio o al final
    else {
        //Si el nodo actual no es el último el siguiente nodo debe apuntar hacia atras
        if (current.next != null)
            current.next.prev = current.prev;
        if (current.prev != null)
            current.prev.next = current.next;
    }

    System.out.println("Se eliminó el valor " + data);
    }

    //Imprimir lista hacia adelante
    public void printForward(){
        if(head == null){
            System.out.println("Lista vacía");
            return;
        }

        Node current = head;
        while (current!=null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("null");
    }
}
