package CircualrLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularlyLinkedList<Integer> clist=new CircularlyLinkedList<>();
        clist.addFirst(10);
        clist.addFirst(20);
        clist.addLast(30);
        clist.addLast(70);
        clist.addLast(40);  //  10 30 70
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());//10
        System.out.println(clist.getLast());//70
        clist.display(); 
        clist.rotate();
        clist.display(); 





    }
}
