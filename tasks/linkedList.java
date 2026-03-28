import java.util.Scanner;

// Node class for linked list
class Node {
    int rollNum;
    String name;
    Node next;

    Node(int rollNum, String name) {
        this.rollNum = rollNum;
        this.name = name;
        next = null;
    }
}

// Linked List operations
class LinkedListOps {
    Node head = null;

    // Function to create a new node
    Node createNode(int rollNum, String name) {
        return new Node(rollNum, name);
    }

    // Function to insert at beginning
    void insertAtBegin(int rollNum, String name) {
        Node newNode = createNode(rollNum, name);
        newNode.next = head;
        head = newNode;
        System.out.println("Inserted at beginning");
    }

    // Function to insert at end
    void insertAtEnd(int rollNum, String name) {
        Node newNode = createNode(rollNum, name);
        
        if(head == null) {
            head = newNode;
        } else {
            Node current = head;
            while(current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        System.out.println("Inserted at end");
    }

    // Function to get list size
    int getSize() {
        int count = 0;
        Node current = head;
        while(current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Function to insert at position
    void insertAtPosition(int rollNum, String name, int position) {
        if(position < 1 || position > getSize() + 1) {
            System.out.println("Invalid position");
            return;
        }
        
        if(position == 1) {
            insertAtBegin(rollNum, name);
            return;
        }
        
        Node newNode = createNode(rollNum, name);
        Node current = head;
        
        for(int i = 1; i < position - 1; i++) {
            current = current.next;
        }
        
        newNode.next = current.next;
        current.next = newNode;
        System.out.println("Inserted at position " + position);
    }

    // Function to delete at beginning
    void deleteAtBegin() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
        System.out.println("Deleted from beginning");
    }

    // Function to delete at end
    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if(head.next == null) {
            head = null;
            System.out.println("Deleted from end");
            return;
        }

        Node current = head;
        while(current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        System.out.println("Deleted from end");
    }

    // Function to delete at position
    void deleteAtPosition(int position) {
        int size = getSize();
        
        if(position < 1 || position > size) {
            System.out.println("Invalid position");
            return;
        }

        if(position == 1) {
            deleteAtBegin();
            return;
        }

        Node current = head;
        for(int i = 1; i < position - 1; i++) {
            current = current.next;
        }
        current.next = current.next.next;
        System.out.println("Deleted at position " + position);
    }
    
    // Function to display list
    void display() {
        if(head == null) {
            System.out.println("List is empty");
            return;
        }
        
        System.out.print("List: ");
        Node current = head;
        while(current != null) {
            System.out.print("(" + current.rollNum + ", " + current.name + ") -> ");
            current = current.next;
        }
        System.out.println("null");
    }
    
    // Function to search
    void search(int rollNum, String name) {
        Node current = head;
        int position = 1;
        
        while(current != null) {
            if(current.rollNum == rollNum && current.name.equals(name)) {
                System.out.println("Found at position: " + position);
                return;
            }
            current = current.next;
            position++;
        }
        
        System.out.println("Not found");
    }
}

public class linkedList {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        LinkedListOps list = new LinkedListOps();

        while(true) {
            System.out.println("\n========== LINKED LIST MENU ==========");
            System.out.println("1. Insert at beginning");
            System.out.println("2. Insert at end");
            System.out.println("3. Insert at position");
            System.out.println("4. Delete at beginning");
            System.out.println("5. Delete at end");
            System.out.println("6. Delete at position");
            System.out.println("7. Display list");
            System.out.println("8. Search");
            System.out.println("9. Exit");
            System.out.println("=====================================");

            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();
            
            scan.nextLine();  // Consume newline

            switch(choice) {
                case 1:
                    System.out.print("Enter roll number: ");
                    int roll1 = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter name: ");
                    String name1 = scan.nextLine();
                    list.insertAtBegin(roll1, name1);
                    break;
                
                case 2:
                    System.out.print("Enter roll number: ");
                    int roll2 = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter name: ");
                    String name2 = scan.nextLine();
                    list.insertAtEnd(roll2, name2);
                    break;
                
                case 3:
                    System.out.print("Enter roll number: ");
                    int roll3 = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter name: ");
                    String name3 = scan.nextLine();
                    System.out.print("Enter position: ");
                    int pos3 = scan.nextInt();
                    list.insertAtPosition(roll3, name3, pos3);
                    break;
                
                case 4:
                    list.deleteAtBegin();
                    break;
                
                case 5:
                    list.deleteAtEnd();
                    break;
                
                case 6:
                    System.out.print("Enter position: ");
                    int pos6 = scan.nextInt();
                    list.deleteAtPosition(pos6);
                    break;
                
                case 7:
                    list.display();
                    break;
                
                case 8:
                    System.out.print("Enter roll number to search: ");
                    int roll8 = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter name to search: ");
                    String name8 = scan.nextLine();
                    list.search(roll8, name8);
                    break;
                
                case 9:
                    System.out.println("Exiting...");
                    scan.close();
                    return;
                
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
