class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;

    // Add element at the beginning
    public void add_first(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Add element at the end
    public void add_last(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    // Remove the first element
    public void remove_first() {
        if (head != null) head = head.next;
    }

    // Remove the last element
    public void remove_last() {
        if (head == null) return;
        if (head.next == null) { head = null; return; }
        Node temp = head;
        while (temp.next.next != null) temp = temp.next;
        temp.next = null;
    }

    // Search for a value
    public boolean search(int data) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == data) return true;
            temp = temp.next;
        }
        return false;
    }

    // Return the size of the list
    public int size() {
        int count = 0;
        Node temp = head;
        while (temp != null) { count++; temp = temp.next; }
        return count;
    }

    // Clear the list
    public void clear() { head = null; }

    // Reverse the list (non-recursive)
    public void reverse_non_recursive() {
        Node prev = null, curr = head, next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // Reverse the list (recursive)
    public void reverse_recursive() { head = reverse_recursive_util(head); }
    private Node reverse_recursive_util(Node node) {
        if (node == null || node.next == null) return node;
        Node rest = reverse_recursive_util(node.next);
        node.next.next = node;
        node.next = null;
        return rest;
    }

    // Print list forward
    public void print_forward() {
        Node temp = head;
        while (temp != null) { System.out.print(temp.data + " -> "); temp = temp.next; }
        System.out.println("null");
    }

    // Print list backward (recursive)
    public void print_backward() { print_backward_util(head); System.out.println(); }
    private void print_backward_util(Node node) {
        if (node == null) return;
        print_backward_util(node.next);
        System.out.print(node.data + " -> ");
    }

    // Merge two lists (original lists remain intact)
    public static SinglyLinkedList merge(SinglyLinkedList l1, SinglyLinkedList l2) {
        SinglyLinkedList merged = new SinglyLinkedList();
        Node temp = l1.head;
        while (temp != null) { merged.add_last(temp.data); temp = temp.next; }
        temp = l2.head;
        while (temp != null) { merged.add_last(temp.data); temp = temp.next; }
        return merged;
    }
}
