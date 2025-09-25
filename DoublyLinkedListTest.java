
package lab.dll.test;

import lab.dll.DoublyLinkedList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class DoublyLinkedListTest {
    
   


    @Test
    public void testAddFirstAndGet() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addFirst(10);
        list.addFirst(20);
        assertEquals(2, list.size());
        assertEquals(20, list.get(0));
        assertEquals(10, list.get(1));
    }

    @Test
    public void testAddLastAndGet() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
    }

    @Test
    public void testRemoveFirstAndLast() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        assertEquals(1, list.removeFirst());
        assertEquals(3, list.removeLast());
        assertEquals(1, list.size());
        assertEquals(2, list.get(0));
    }

    @Test
    public void testInsertAndDeleteAtIndex() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addLast(10);
        list.addLast(30);
        list.insertAtIndex(1, 20);
        assertEquals(3, list.size());
        assertEquals(20, list.get(1));
        list.deleteAtIndex(1);
        assertEquals(2, list.size());
        assertEquals(30, list.get(1));
    }

    @Test
    public void testContains() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("Hello");
        assertTrue(list.contains("Hello"));
        assertFalse(list.contains("World"));
    }

    @Test
    public void testReverse() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.reverse();
        assertEquals(3, list.get(0));
        assertEquals(1, list.get(2));
    }

    @Test
    public void testSwapNodes() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.swapNodes(0, 3);
        assertEquals(4, list.get(0));
        assertEquals(1, list.get(3));
    }

    @Test
    public void testGetInvalidIndex() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }
}

    
    
    
    
