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
        head = newNode;   // list is empty
    } else {
        newNode.next = head;
        head = newNode;   // list is not empty
    }
}

    public void display(){

         Node trav = head;


        while(trav != null){
            System.out.print(trav.data + " -> ");
            trav = trav.next;
        }

        System.out.println("null");
    }

    public void search(int key){
        Node trav = head;
        int index = 0;

        while(trav != null){
            if(trav.data == key){
                System.out.println("Key found at index " + index);
                return;
            }

             trav = trav.next;
                index++;
        }

        System.out.println("Value not found.");
    }

}

public class Question7{
    public static void main(String[] args){

        SinglyList list = new SinglyList();

    
      
       
        list.addFirst(40);
         list.addFirst(30);
           list.addFirst(20);
               list.addFirst(10);

        list.display();

        list.search(40);

    }
}