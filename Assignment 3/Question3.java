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

   private Node  head;

   public void addAtPos(int val, int position){
       Node newNode = new Node(val);

       if(head == null){
          head = newNode;
          return;
       }

       if(position == 1){
           newNode.next = head;
           head = newNode;
           return;
       }

       Node trav = head;
       for(int i=1; i < position - 1; i++){
             if (trav == null) {
            System.out.println("Position out of bounds");
            return;
        }
        trav = trav.next;
       }


newNode.next = trav.next;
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

public class Question3{
    public static void main(String[] args){

        SinglyList list = new SinglyList();

        list.addAtPos(10,1);
         list.addAtPos(20,2);
          list.addAtPos(30,3);
           list.addAtPos(40,4);

         // list.display();

           list.addAtPos(25,3);
           list.display();

    }
}