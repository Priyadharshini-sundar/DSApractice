import java.util.Scanner;

// Simple List ADT using Array
class ArrayListADT {
    private int[] list;
    private int size;
    private int capacity;

    // Constructor
    ArrayListADT(int capacity) {
        this.capacity = capacity;
        list = new int[capacity];
        size = 0;
    }

    // Function to create list from array
    void createList(int arr[]) {
        if (arr.length > capacity) {
            System.out.println("Maximum capacity is " + capacity);
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            list[i] = arr[i];
        }
        size = arr.length;  
    }

    // Function to display list
    void displayList() {
        if (size == 0) {
            System.out.println("List is empty");
            return;
        }

        System.out.print("List: ");
        for (int i = 0; i < size; i++) {
            System.out.print(list[i] + " ");
        }
        System.out.println();
    }

    // Function to insert at beginning
    void insertBegin(int value) {
        if (size == capacity) {
            System.out.println("List is full");
            return;
        }

        for (int i = size; i > 0; i--) {
            list[i] = list[i - 1];
        }

        list[0] = value;
        size++;
        System.out.println("Inserted " + value + " at beginning");
    }    

    // Function to insert at end
    void insertEnd(int value) {
        if (size == capacity) {
            System.out.println("List is full");
            return;
        }
        
        list[size] = value;
        size++;
        System.out.println("Inserted " + value + " at end");
    }

    // Function to insert at position
    void insertAtPosition(int position, int value) {
        if (size == capacity) {
            System.out.println("List is full");
            return;
        }
        if (position < 0 || position > size) {
            System.out.println("Invalid position");
            return;
        }
        
        for(int i = size; i > position; i--) {
            list[i] = list[i - 1];
        }
        list[position] = value;
        size++;
        System.out.println("Inserted " + value + " at position " + position);
    }
    
    // Function to delete at beginning
    void deleteBegin() {
        if (size == 0) {
            System.out.println("List is empty");
            return;
        }
        
        for (int i = 0; i < size - 1; i++) {
            list[i] = list[i + 1];
        }
        size--;
        System.out.println("Deleted from beginning");
    }
    
    // Function to delete at end
    void deleteEnd() {
        if (size == 0) {
            System.out.println("List is empty");
            return;
        }
        size--;
        System.out.println("Deleted from end");
    }
    
    // Function to delete at position
    void deleteAtPosition(int position) {
        if (position < 0 || position >= size) {
            System.out.println("Invalid position");
            return;
        }
        
        for (int i = position; i < size - 1; i++) {
            list[i] = list[i + 1];
        }
        size--;
        System.out.println("Deleted at position " + position);
    }

    // Function to check if empty
    boolean isEmpty() {
        return size == 0;
    }
}

public class listADT {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the capacity: ");
        int capacity = scan.nextInt();

        ArrayListADT list = new ArrayListADT(capacity);

        while (true) {
            System.out.println("\n========== LIST MENU ==========");
            System.out.println("1. Create List");
            System.out.println("2. Display List");
            System.out.println("3. Insert at beginning");
            System.out.println("4. Insert at end");
            System.out.println("5. Insert at position");
            System.out.println("6. Delete at beginning");
            System.out.println("7. Delete at end");
            System.out.println("8. Delete at position");
            System.out.println("9. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the size: ");
                    int size = scan.nextInt();

                    int arr[] = new int[size];
                    System.out.println("Enter the elements:");
                    for (int i = 0; i < size; i++) {
                        arr[i] = scan.nextInt();
                    }
                    list.createList(arr);
                    System.out.println("List created successfully");
                    break;

                case 2:
                    list.displayList();
                    break;

                case 3:
                    System.out.print("Enter the value: ");
                    int beginValue = scan.nextInt();
                    list.insertBegin(beginValue);
                    break;
                    
                case 4:
                    System.out.print("Enter the value: ");
                    int endValue = scan.nextInt();
                    list.insertEnd(endValue);
                    break;
                    
                case 5:
                    System.out.print("Enter the value: ");
                    int value = scan.nextInt();
                    System.out.print("Enter the position: ");
                    int position = scan.nextInt();
                    list.insertAtPosition(position, value);
                    break;
                
                case 6:
                    list.deleteBegin();
                    break;
                
                case 7:
                    list.deleteEnd();
                    break;
                
                case 8:
                    System.out.print("Enter the position: ");
                    int delPosition = scan.nextInt();
                    list.deleteAtPosition(delPosition);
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
