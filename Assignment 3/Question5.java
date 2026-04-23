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

   public void addFirst(int val){
       Node newNode = new Node(val);

       if(head == null){
        head = newNode;
        return;
       }

       Node trav = head;

       while(trav.next != null){
           trav = trav.next;
       }

       trav.next = newNode;
   }

   public void delLast(){

    Node trav = head, temp = null;

    while(trav.next != null){
        temp = trav;
        trav = trav.next;
    }

   temp.next = null;

       
   }

   public void display(){

    Node trav = head;

    while(trav != null){
 System.out.print(trav.data + " -> ");
    trav = trav.next;
    }

    System.out.print("null");
   
   }

}

public class Question5{
    public static void main(String[] args){
        SinglyList list = new SinglyList();
        list.addFirst(10);
         list.addFirst(20);
          list.addFirst(30);
           list.addFirst(40);
           list.display();
 
           System.out.println("");
           list.delLast();
            list.display();

    }
}