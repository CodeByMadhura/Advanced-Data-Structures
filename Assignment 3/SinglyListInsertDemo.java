import java.util.*;

class SinglyList{

   static class Node{
       private int data;
       private Node next;

       public Node(){
           data = 0;
           next = null;
       }

       public Node(int val){
           data = val;
           next = null;
       }
   }

   private Node head;

   public void addLast(int val){

    Node newNode = new Node(val);

      if(head == null){
          head  = newNode;
          return;
      }

      Node trav = head;

     while(trav.next != null){
        trav = trav.next;
     }

      trav.next = newNode;

   }


   public void display(){
       Node trav = head;

       while(trav != null){
        System.out.print(trav.data + " -> ");
        trav = trav.next;
       }

       System.out.println("null");
   }

}

public class SinglyListInsertDemo{
    public static void main(String args[]){

        SinglyList list = new SinglyList();

        list.addLast(5);
        list.addLast(10);
        list.addLast(15);
        list.addLast(20);
        list.addLast(25);

        list.display();

    }
}