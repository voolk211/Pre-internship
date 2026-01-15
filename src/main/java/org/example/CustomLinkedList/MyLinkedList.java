package org.example.CustomLinkedList;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class MyLinkedList<T> {

    private Node<T> head;
    private Node<T> tail;
    private int size = 0;

    public MyLinkedList(){
    }

    public int size(){
        return size;
    }

    public void addFirst(T value){
        final Node<T> h = head;
        final Node<T> newNode = new Node<>(value, h, null);
        head = newNode;
        if(h==null)
            tail = newNode;
        else
            h.previous = newNode;
        size++;
    }

    public void addLast(T value){
        final Node<T> t = tail;
        final Node<T> newNode = new Node<>(value, null, t);
        tail = newNode;
        if(t==null)
            head = newNode;
        else
            t.next = newNode;
        size++;
    }

    public void add(int index,T value){
        if(index == size){
            addLast(value);
            return;
        }
        final Node<T> nextNode = node(index);
        final Node<T> prevNode = nextNode.previous;
        final Node<T> newNode = new Node<>(value, nextNode,prevNode);
        nextNode.previous = newNode;
        if(prevNode!=null){
            prevNode.next = newNode;
        }
        else{
            head = newNode;
        }
        size++;
    }

    public T getFirst(){
        final Node<T> first = head;
        if (first == null)
            throw new NoSuchElementException();
        return first.value;
    }

    public T getLast(){
        final Node<T> last = tail;
        if (last == null){
            throw new NoSuchElementException();
        }
        return last.value;
    }

    public T get(int index){
        if (index>=size || index<0)
            throw new IndexOutOfBoundsException("Index is out of range, size:" + size);
        return node(index).value;
    }

    public T removeFirst(){
        Node<T> pointer = head;
        if (pointer==null)
            throw new NoSuchElementException();
        T value = pointer.value;
        head = pointer.next;
        if(head!=null)
            head.previous = null;
        pointer.value = null;
        pointer.next = null;
        size--;
        return value;
    }

    public T removeLast(){
        Node<T> pointer = tail;
        if (pointer==null)
            throw new NoSuchElementException();
        T value = pointer.value;
        tail = pointer.previous;
        if(tail!=null)
            tail.next = null;
        pointer.value = null;
        pointer.previous = null;
        size--;
        return value;
    }

    public T remove(int index){
        if (index>=size || index<0)
            throw new IndexOutOfBoundsException("Index is out of range, size:" + size);
        if(index == size-1){
            return removeLast();
        }
        if(index == 0){
            return removeFirst();
        }
        Node<T> pointer = node(index);
        if (pointer==null)
            throw new NoSuchElementException();
        Node<T> previous = pointer.previous;
        Node<T> next = pointer.next;
        T value = pointer.value;

        if(previous!=null)
            previous.next = next;
       if(next!=null)
           next.previous = previous;

        pointer.value = null;
        pointer.previous = null;
        pointer.next = null;
        size--;
        return value;
    }

    public ArrayList<T> toArray(){
        int length = 0;
        ArrayList<T> arrayList = new ArrayList<>();
        Node<T> pointer = head;
        while(length!=size){
            arrayList.add(pointer.value);
            pointer=pointer.next;
            length++;
        }
        return arrayList;
    }

    private Node<T> node(int index){
        if (index<0 || index>=size){
            throw new IndexOutOfBoundsException("Index is out of range, size:" + size);
        }
        Node<T> pointer = head;
        if (index>size/2){
            pointer = tail;
            index = size-index-1;
        }

        if (pointer==null)
            throw new NoSuchElementException();

        while(index!=0 && pointer.next!=null){
            pointer = pointer.next;
            index--;
        }

        while(index!=0 && pointer.previous!=null){
            pointer = pointer.previous;
            index--;
        }

        return pointer;
    }

    private static class Node<T>{
        private T value;
        private Node<T> next;
        private Node<T> previous;

        private Node(T value, Node<T> next, Node<T> previous){
            this.value = value;
            this.next = next;
            this.previous = previous;
        }
    }

}