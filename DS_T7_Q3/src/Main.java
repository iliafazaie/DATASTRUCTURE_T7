class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Search function
    public int search(int target) {
        Node current = head;
        int index = 0;
        int firstIndex = -1;
        int count = 0;

        while (current != null) {
            if (current.data == target) {
                count++;
                if (firstIndex == -1) {
                    firstIndex = index;
                }
            }
            current = current.next;
            index++;
        }

        // Return according to number of occurrences
        if (count == 0) {
            return -1;
        } else if (count == 1) {
            return firstIndex;
        } else {
            return count;
        }
    }

    // Add element to the list
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }
}

public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.add(3);
        list.add(5);
        list.add(3);
        list.add(7);
        list.add(3);

        System.out.println(list.search(5));  // Output: 1 (index of first occurrence)
        System.out.println(list.search(3));  // Output: 3 (appears 3 times)
        System.out.println(list.search(10)); // Output: -1 (not found)
    }
}
