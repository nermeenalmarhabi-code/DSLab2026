package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularlyLinkedList<Integer> clist=new CircularlyLinkedList<>();
        clist.addFirst(10);
        clist.addFirst(20);
        clist.addLast(30);
        clist.addLast(40);
        clist.removeFirst();
        System.out.println(clist.getFirst());
        clist.rotate();
        System.out.println(clist.getFirst());





    }
}