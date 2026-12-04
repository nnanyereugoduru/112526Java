
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;


public class Assignment24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MyLinkedListExtra<String> a = new MyLinkedListExtra<>(new String[]{"Tom", "Susan", "Kim", "George",
        "Peter", "Jean", "George", "Jane", "Denise", "Jenny", "Susan", "Kathy", "Jane"});
        System.out.println(a.get(1));
        System.out.println(a.contains("Tom"));
        System.out.println(a.indexOf("Jane"));
        System.out.println(a.set(1,"Jane"));
      
    }
    
}
class MyLinkedList<E> extends java.util.AbstractList<E> {
  protected Node<E> head, tail;
  protected int size = 0; // Number of elements in the list
  
  /** Create an empty list */
  public MyLinkedList() {
  }

  /** Create a list from an array of objects */
  public MyLinkedList(E[] objects) {
    for (int i = 0; i < objects.length; i++)
      add(objects[i]); 
  }

  /** Return the head element in the list */
  public E getFirst() {
    if (size == 0) {
      return null;
    }
    else {
      return head.element;
    }
  }

  /** Return the last element in the list */
  public E getLast() {
    if (size == 0) {
      return null;
    }
    else {
      return tail.element;
    }
  }

  /** Add an element to the beginning of the list */
  public void addFirst(E e) {
    Node<E> newNode = new Node<>(e); // Create a new node
    newNode.next = head; // link the new node with the head
    head = newNode; // head points to the new node
    size++; // Increase list size

    if (tail == null) // the new node is the only node in list
      tail = head;
  }

  /** Add an element to the end of the list */
  public void addLast(E e) {
    Node<E> newNode = new Node<>(e); // Create a new for element e

    if (tail == null) {
      head = tail = newNode; // The new node is the only node in list
    }
    else {
      tail.next = newNode; // Link the new with the last node
      tail = newNode; // tail now points to the last node
    }

    size++; // Increase size
  }

  @Override /** Add a new element at the specified index 
   * in this list. The index of the head element is 0 */
  public void add(int index, E e) {
    if (index == 0) {
      addFirst(e);
    }
    else if (index >= size) {
      addLast(e);
    }
    else {
      Node<E> current = head;
      for (int i = 1; i < index; i++) {
        current = current.next;
      }
      Node<E> temp = current.next;
      current.next = new Node<>(e);
      (current.next).next = temp;
      size++;
    }
  }

  /** Remove the head node and
   *  return the object that is contained in the removed node. */
  public E removeFirst() {
    if (size == 0) {
      return null;
    }
    else {
      E temp = head.element;
      head = head.next;
      size--;
      if (head == null) {
        tail = null;
      }
      return temp;
    }
  }

  /** Remove the last node and
   * return the object that is contained in the removed node. */
  public E removeLast() {
    if (size == 0) {
      return null;
    }
    else if (size == 1) {
      E temp = head.element;
      head = tail = null;
      size = 0;
      return temp;
    }
    else {
      Node<E> current = head;

      for (int i = 0; i < size - 2; i++) {
        current = current.next;
      }

      E temp = tail.element;
      tail = current;
      tail.next = null;
      size--;
      return temp;
    }
  }

  @Override /** Remove the element at the specified position in this 
   *  list. Return the element that was removed from the list. */
  public E remove(int index) {   
    if (index < 0 || index >= size) {
      return null;
    }
    else if (index == 0) {
      return removeFirst();
    }
    else if (index == size - 1) {
      return removeLast();
    }
    else {
      Node<E> previous = head;

      for (int i = 1; i < index; i++) {
        previous = previous.next;
      }

      Node<E> current = previous.next;
      previous.next = current.next;
      size--;
      return current.element;
    }
  }

  @Override /** Override toString() to return elements in the list */
  public String toString() {
    StringBuilder result = new StringBuilder("[");

    Node<E> current = head;
    for (int i = 0; i < size; i++) {
      result.append(current.element);
      current = current.next;
      if (current != null) {
        result.append(", "); // Separate two elements with a comma
      }
      else {
        result.append("]"); // Insert the closing ] in the string
      }
    }

    return result.toString();
  }

  @Override /** Clear the list */
  public void clear() {
    size = 0;
    head = tail = null;
  }

 
  public boolean contains(Object e) {
    return false;
  }

 
  public E get(int index) {
     return null;
  }


  public int indexOf(Object e) {
    return -1;
  }


  public int lastIndexOf(Object e) {
    return -1;
  }


  public E set(int index, E e) {
    // Left as an exercise
    return null;
  }

  @Override /** Override iterator() defined in Iterable */
  public java.util.Iterator<E> iterator() {
    return new LinkedListIterator();
  }
  
  private class LinkedListIterator 
      implements java.util.Iterator<E> {
    private Node<E> current = head; // Current index 
    
    @Override
    public boolean hasNext() {
      return (current != null);
    }

    @Override
    public E next() {
      E e = current.element;
      current = current.next;
      return e;
    }

    @Override
    public void remove() {
      // Left as an exercise
    }
  }
  
  protected static class Node<E> {
    E element;
    Node<E> next;

    public Node(E element) {
      this.element = element;
    }
  }
  
  @Override /** Return the number of elements in this list */
  public int size() {
    return size;
  }
}
class MyLinkedListExtra<E> extends MyLinkedList<E> {
    public MyLinkedListExtra() {
        super();
    }
    public MyLinkedListExtra(E[] objects) {
        super(objects);
    }
@Override 
  public int lastIndexOf(Object e) {  
    for (int i = size-1; i >= 0; i--){
        if (get(i).equals(e)){
            return i;
        }
    }
    return -1;
  }
@Override
  public E set(int index, E e) {
    // Left as an exercise
   remove(index);
   add(index,e);
    Node<E> current = head;
    for (int i = 0; i < size; i++) {
        if (i == index){
            return get(i);
        }
      current = current.next;
    }
    return null; 
  }
@Override 
  public int indexOf(Object e) {
   for (int i = 0; i < size; i++){
    if (get(i).equals(e)){
        return i;
    }
   }
    return -1;
  }
@Override 
  public E get(int index) {
    Node<E> previous = head;
      for (int i = 0; i < index; i++) {
        previous = previous.next;
      }
     return previous.element;
  }
@Override
  public boolean contains(Object e) {
    for (int i = 0; i < size; i++){
        if (get(i).equals(e)){
            return true;
        }
    }
    return false;
  }
}
