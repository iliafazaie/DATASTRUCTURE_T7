class DNode {
    int data;
    DNode next;
    DNode prev;

    DNode(int data) { this.data = data; next = null; prev = null; }
}

class DoublyLinkedList {
    DNode head;
    DNode tail;

    // Add element at the beginning
    public void add_first(int data) {
        DNode newNode = new DNode(data);
        if (head == null) { head = tail = newNode; return; }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Add element at the end
    public void add_last(int data) {
        DNode newNode = new DNode(data);
        if (tail == null) { head = tail = newNode; return; }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Remove the first element
    public void remove_first() {
        if (head == null) return;
        if (head == tail) { head = tail = null; return; }
        head = head.next;
        head.prev = null;
    }

    // Remove the last element
    public void remove_last() {
        if (tail == null) return;
        if (head == tail) { head = tail = null; return; }
        tail = tail.prev;
        tail.next = null;
    }

    // Search for a value
    public boolean search(int data) {
        DNode temp = head;
        while (temp != null) {
            if (temp.data == data) return true;
            temp = temp.next;
        }
        return false;
    }

    // Return the size of the list
    public int size() {
        int count = 0;
        DNode temp = head;
        while (temp != null) { count++; temp = temp.next; }
        return count;
    }

    // Clear the list
    public void clear() { head = tail = null; }

    // Reverse the list (non-recursive)
    public void reverse_non_recursive() {
        DNode temp = null;
        DNode current = head;
        tail = head;
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        if (temp != null) head = temp.prev;
    }

    // Reverse the list (recursive)
    public void reverse_recursive() { head = reverse_recursive_util(head); }
    private DNode reverse_recursive_util(DNode node) {
        if (node == null) return null;
        DNode temp = node.next;
        node.next = node.prev;
        node.prev = temp;
        if (node.prev == null) return node;
        return reverse_recursive_util(node.prev);
    }

    // Print list forward
    public void print_forward() {
        DNode temp = head;
        while (temp != null) { System.out.print(temp.data + " <-> "); temp = temp.next; }
        System.out.println("null");
    }

    // Print list backward
    public void print_backward() {
        DNode temp = tail;
        while (temp != null) { System.out.print(temp.data + " <-> "); temp = temp.prev; }
        System.out.println("null");
    }

    // Merge two lists
    public static DoublyLinkedList merge(DoublyLinkedList l1, DoublyLinkedList l2) {
        DoublyLinkedList merged = new DoublyLinkedList();
        DNode temp = l1.head;
        while (temp != null) { merged.add_last(temp.data); temp = temp.next; }
        temp = l2.head;
        while (temp != null) { merged.add_last(temp.data); temp = temp.next; }
        return merged;
    }
}
