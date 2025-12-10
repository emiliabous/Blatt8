package h2;

public class H2_main {
    public static void main(String[] args) {
        Node n1 = new Node(5);
        n1.next = new Node(7);
        n1.next.next = new Node(9);
        n1.next.next.next = new Node(12);

        SimpleList list = new SimpleList(n1);

        printList(list);

        list.insertAfter(5, 6);
        printList(list);

        list.delete(9);
        printList(list);
    }

    private static void printList(SimpleList list) {
        Node current = list.getFirst();
        while (current != null) {
            System.out.print(current.value + ", ");
            current = current.next;
        }
        System.out.println();
    }
}
