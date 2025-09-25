
package lab.dll;


import java.util.NoSuchElementException;

public class DoublyLinkedList<T> {

    private class Node {
        T data;
        Node prev, next;
        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void addFirst(T data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void addLast(T data) {
        Node newNode = new Node(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("List is empty");
        T data = head.data;
        head = head.next;
        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        size--;
        return data;
    }

    public T removeLast() {
        if (tail == null) throw new NoSuchElementException("List is empty");
        T data = tail.data;
        tail = tail.prev;
        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }
        size--;
        return data;
    }

    public void insertAtIndex(int index, T data) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        if (index == 0) {
            addFirst(data);
            return;
        }
        if (index == size) {
            addLast(data);
            return;
        }
        Node newNode = new Node(data);
        Node current = getNode(index);
        Node previous = current.prev;
        previous.next = newNode;
        newNode.prev = previous;
        newNode.next = current;
        current.prev = newNode;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index == 0) {
            removeFirst();
            return;
        }
        if (index == size - 1) {
            removeLast();
            return;
        }
        Node toDelete = getNode(index);
        Node previous = toDelete.prev;
        Node next = toDelete.next;
        previous.next = next;
        next.prev = previous;
        size--;
    }

    public T get(int index) {
        return getNode(index).data;
    }

    public boolean contains(T data) {
        Node current = head;
        while (current != null) {
            if ((current.data == null && data == null) || 
                (current.data != null && current.data.equals(data))) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public void reverse() {
        Node current = head;
        Node temp = null;
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        if (temp != null) {
            head = temp.prev;
        }
        // swap head and tail references
        Node tmp = head;
        head = tail;
        tail = tmp;
    }

    public void swapNodes(int index1, int index2) {
        if (index1 < 0 || index1 >= size || index2 < 0 || index2 >= size)
            throw new IndexOutOfBoundsException();

        if (index1 == index2) return;

        if (index1 > index2) { // ensure index1 < index2 for simplicity
            int temp = index1;
            index1 = index2;
            index2 = temp;
        }

        Node node1 = getNode(index1);
        Node node2 = getNode(index2);

        if (node1.next == node2) {
            // Adjacent nodes
            Node prev = node1.prev;
            Node next = node2.next;

            if (prev != null) prev.next = node2;
            node2.prev = prev;

            node2.next = node1;
            node1.prev = node2;

            node1.next = next;
            if (next != null) next.prev = node1;
        } else {
            // Non-adjacent nodes
            Node prev1 = node1.prev, next1 = node1.next;
            Node prev2 = node2.prev, next2 = node2.next;

            if (prev1 != null) prev1.next = node2;
            if (next1 != null) next1.prev = node2;
            node2.prev = prev1;
            node2.next = next1;

            if (prev2 != null) prev2.next = node1;
            if (next2 != null) next2.prev = node1;
            node1.prev = prev2;
            node1.next = next2;
        }

        if (index1 == 0) head = node2;
        if (index2 == size - 1) tail = node1;
    }

    private Node getNode(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node current;
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) current = current.next;
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) current = current.prev;
        }
        return current;
    }
}

