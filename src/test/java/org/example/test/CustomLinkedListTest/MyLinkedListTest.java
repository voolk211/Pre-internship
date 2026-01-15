package org.example.test.CustomLinkedListTest;

import org.example.CustomLinkedList.MyLinkedList;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class MyLinkedListTest {

    @Test
    void size_shouldReturnZeroWhenListIsEmpty() {
        MyLinkedList<String> list = new MyLinkedList<>();
        int actualSize = list.size();
        assertEquals(0, actualSize);
    }

    @Test
    void addLast_shouldAddElementToTheEndOfEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(10);
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
        assertEquals(10, list.get(0));
    }

    @Test
    void addFirst_shouldAddElementToTheBeginningOfEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(10);
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
        assertEquals(10, list.get(0));
    }

    @Test
    void addLast_shouldAddElementToTheEnd(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(8);
        list.addFirst(7);
        list.addLast(9);
        assertEquals(9, list.getLast());
    }

    @Test
    void addFirst_shouldAddElementToTheBeginning(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(8);
        list.addLast(9);
        list.addFirst(7);
        assertEquals(7, list.getFirst());
    }

    @Test
    void add_shouldAddElementInEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(0,8);
        assertEquals(8, list.get(0));
        assertEquals(8,list.getFirst());
        assertEquals(8,list.getLast());
    }

    @Test
    void add_shouldAddElement(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(0,8);
        list.add(1,9);
        list.add(2,10);
        list.add(0,7);
        list.add(1,7);
        assertEquals(8, list.get(2));
        assertEquals(7,list.getFirst());
        assertEquals(10,list.getLast());
    }

    @Test
    void add_shouldThrowExceptionForInvalidIndex(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(0,8);
        list.add(1,9);
        list.add(2,10);
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(4, 0));
    }

    @Test
    void removeLast_shouldThrowExceptionForEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, list::removeLast);
    }

    @Test
    void removeFirst_shouldThrowExceptionForEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, list::removeFirst);
    }

    @Test
    void remove_shouldThrowExceptionForEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(IndexOutOfBoundsException.class, ()->{list.remove(0);});
    }

    @Test
    void removeLast_shouldRemoveElementFromTheEnd(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(8);
        list.addLast(9);
        list.addFirst(7);
        assertEquals(9, list.removeLast());
        assertEquals(8,list.getLast());
    }

    @Test
    void removeFirst_shouldRemoveElementFromTheBeginning(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(8);
        list.addLast(9);
        list.addFirst(7);
        assertEquals(7, list.removeFirst());
        assertEquals(8,list.getFirst());
    }

    @Test
    void remove_shouldRemoveElement(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(0,8);
        list.add(1,9);
        list.add(2,10);
        list.add(3,11);
        assertEquals(8, list.remove(0));
        assertEquals(10,list.remove(1));
        assertEquals(11,list.remove(1));
    }

    @Test
    void remove_shouldThrowExceptionForInvalidIndex() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }


    @Test
    void getLast_shouldThrowExceptionForEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, list::getLast);
    }

    @Test
    void getFirst_shouldThrowExceptionForEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, list::getFirst);
    }

    @Test
    void get_shouldThrowExceptionForEmptyList(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(IndexOutOfBoundsException.class, ()-> list.get(0));
    }

    @Test
    void getLast_shouldGetElementFromTheEnd(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(8);
        list.addLast(9);
        list.addFirst(7);
        assertEquals(9,list.getLast());
    }

    @Test
    void getFirst_shouldGetElementFromTheBeginning(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(8);
        list.addLast(9);
        list.addFirst(7);
        assertEquals(7,list.getFirst());
    }

    @Test
    void get_shouldGetElement(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(0,8);
        list.add(1,9);
        list.add(2,10);
        list.add(3,11);
        assertEquals(8, list.get(0));
        assertEquals(9,list.get(1));
        assertEquals(11,list.get(3));
    }

    @Test
    void get_shouldThrowExceptionForInvalidIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

}