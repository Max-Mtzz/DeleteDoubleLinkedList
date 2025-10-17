//Código elaborado por Max Martínez
public class App {
    public static void main(String[] args) throws Exception {
        DoubleLinkedList list = new DoubleLinkedList();

        System.out.println("Lista hacia adelante");
        list.printForward();
        
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(5);

        System.out.println("Lista hacia adelante");
        list.printForward();
        list.delete(3);
        System.out.println("Nueva lista");
        list.printForward();
    }
}
