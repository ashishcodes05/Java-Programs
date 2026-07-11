import java.util.*;
public class LinkedlistB {
    static class Node {
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;

    public static boolean isEmpty(){
        return head==null;
    }

    public static void add(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            newNode.next = head;
            head = newNode;
            return;
        }

        Node p = head;
        while(p.next != null){
            p = p.next;
        }

        p.next = newNode;
    }

    public static int remove(){
        if(isEmpty()){
            System.out.println("The LL is empty");
            return Integer.MIN_VALUE;
        }

        int a = head.data;
        head = head.next;
        return a;
    }

    public static void traversal(){
        Node p = head;
        while(p!=null){
            System.out.print(p.data + " ");
            p = p.next;
        }
        System.out.println();
    }

    public static void reversal(){
        Node prev = null;
        Node curr = head;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    public static Node reverse(Node temp){
        if(temp == null){
            return null;
        }

        if(temp.next == null){
            head = temp;
            return head;
        }

        Node dummy = reverse(temp);
        dummy.next = temp;
        temp.next = null;
        return temp;
    }

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(24);
        list.add(78);
        System.out.println(list.remove());
    }
}
