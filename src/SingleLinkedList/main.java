package SingleLinkedList;

public class main {
     public static  void main(String[] args){
          SinglyLinkedList<String> slist= new  SinglyLinkedList<String>();
          slist.addFirst("Malak");
          slist.addFirst("Nermeen");
          slist.addFirst("Tasneem");
          slist.addFirst("zainab");
          slist.addFirst("Raghad");
          slist.removeFirst();
          slist.removeFirst();
          slist.display();
          System.out.println(slist.getFirst());
          System.out.println(slist.getLast());

     }

}
