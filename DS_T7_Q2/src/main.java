class main {

    //  Node class 
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head = null;
    private Node tail = null;

    // Add a node to the end =====
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) { // first node
            head = newNode;
            tail = newNode;
            newNode.next = head; // circular
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;    // keep circular
        }
    }

    //  Delete a node 
    public void delete(int value) {
        if (head == null) return;

        Node current = head;
        Node previous = tail;

        do {
            if (current.data == value) {
                if (current == head) {          // remove head
                    head = head.next;
                    tail.next = head;
                } else if (current == tail) {   // remove tail
                    tail = previous;
                    tail.next = head;
                } else {                        // remove middle
                    previous.next = current.next;
                }
                return;
            }
            previous = current;
            current = current.next;
        } while (current != head);

        System.out.println("Value not found.");
    }

    //  Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);

        System.out.println();
    }

    // Test 
    public static void main(String[] args) {
    	
    	
        main list = new main();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.print("List: ");
        list.display();

        list.delete(20);
        System.out.print("After delete 20: ");
        list.display();
    }
}
