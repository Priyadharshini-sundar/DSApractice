package demo;
import java.util.Scanner;

class Node {
    int data; Node next;
    Node(int d) { data = d; next = null; }}

public class RemoveDuplicates {
    public static Node deleteDuplicates(Node head) {
        Node current = head;
        while (current != null && current.next != null) {
            if (current.data == current.next.data) current.next = current.next.next;
            else {current = current.next;}} return head;}

    public static void display(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
            	System.out.print(" -> ");}
            temp = temp.next;}
        System.out.println();}

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the n value: ");
        int n = scan.nextInt();
        Node head = null, last = null;
        
        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            int value = scan.nextInt();
            Node newNode = new Node(value);
            
            if (head == null) {head = newNode;last = newNode;} 
            else {last.next = newNode;last = newNode;}}
        
        head = deleteDuplicates(head);
        display(head);
        scan.close();
    }
}






