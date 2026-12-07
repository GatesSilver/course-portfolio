// Name: Steve Gray

import static java.lang.System.out;
import java.util.Iterator;

public class ImplementingLinkedList {

	public static void main(String[] args) throws Exception {

		// Create a new MyLinkedList
		MyLinkedList<String> names = new MyLinkedList<>();
		// Add elements with the add method
		names.add("Peter");
		names.add("Mary");
		names.add("Heather");
		names.add("Henry");
		names.add("Elizabeth");
		names.add("Mary");
		// Iterate through MLL with an enhanced for loop
		for (String name : names) {
			// Print given element
			System.out.println("Enhanced for loop iteration (" + name + ")");
		}
		// Create another MLL of a different type
		MyLinkedList<Double> numbers = new MyLinkedList<>();
		// Add elements with the add method
		numbers.add(Math.random());
		numbers.add(Math.random());
		numbers.add(Math.random());
		numbers.add(Math.random());
		numbers.add(Math.random());
		// Iterate through with an enhanced for loop
		for (Double d : numbers) {
			// Print each element
			System.out.println("Enhanced for loop iteration (" + d + ")");
		}
	}
}

interface MyList<E> {

	public void insert (int index, E object) throws Exception;
	public void add (E object);
	public E get (int index) throws Exception;
	public int indexOf (E object);
	public int lastIndexOf (E object);
	public E remove (int index) throws Exception;
	public E set (int index, E object) throws Exception;
	public int size();
}

class MyLinkedListIterator<E> implements Iterator<E> {
	MyLinkedList<E> list;
	Node<E> currentNode;
	
	public MyLinkedListIterator(MyLinkedList<E> list) {
		this.list = list; // Set iterator's list to the passed list
		currentNode = list.head; // Set the current node to the iterator/passed list's head
	}
	
	@Override
	public boolean hasNext() {
		return currentNode != null;
	}
	
	@Override
	public E next() {
		E result = currentNode.element;
		currentNode = currentNode.next;
		return result;
	}
	
}

class Node<E> {
	E element;
	Node<E> next;

	public Node (E element) {
		this.element = element;
	}
}

class MyLinkedList<E> implements MyList<E>, Iterable<E> {
	Node<E> head = null;
	Node<E> tail = null;
	int size = 0;

	public void add (E object) {
		Node<E> newNode = new Node<E>(object);
		size++;
		if (head == null) head = newNode;
		else tail.next = newNode;
		tail = newNode;
	}

	@Override
	public String toString() {
		String result = "[";
		Node<E> current = head;
		while (current != null) {
			result += current.element;
			if (current.next!= null)
				result += ", ";
			current = current.next;
		}
		return result + "]";
	}
	public E get (int index) throws Exception { 
		if (index < 0 || index > size - 1)
			throw new Exception ("Invalid index");

		Node<E> current = head;
		int counter = 0;
		while (counter< index) {
			current = current.next;
			counter++;
		}
		return current.element;
	}

	public int indexOf (E object)	{
		Node<E> current = head;
		int index = 0;
		while (current != null) {
			if (object.equals(current.element))
				return index;
			current = current.next;
			index++;
		}

		return -1;
	}

	public int lastIndexOf (E object) {
		int result = -1;
		Node<E> current = head;
		int index = 0;
		while (current != null) {
			if (object.equals(current.element))
				result = index;
			current = current.next;
			index ++;
		}
		return result;
	}

	public E set (int index, E object) throws Exception {
		if (index < 0 || index> size - 1)
			throw new Exception ("Invalid index");
		Node<E> current = head;
		int counter = 0;
		while (counter< index) {
			current = current.next;
			counter++;
		}
		E result = current.element; 
		current.element = object;
		return result;
	}

	public void insert (int index, E object) throws Exception {
		if (index < 0 || index > size)
			throw new Exception ("Invalid index");
		Node<E> newNode = new Node<>(object);
		Node<E> current = head;
		int counter = 0;
		Node<E> previous = null;
		while (counter < index) {
			previous = current;
			current = current.next;
			counter++;
		}
		if (previous != null)
			previous.next = newNode;
		newNode.next = current;
		size ++;
		if (index == 0)
			head = newNode;
		if (index == size - 1)
			tail = newNode;
	}

	public E remove (int index) throws Exception {
		if (index < 0 || index > size - 1)
			throw new Exception ("Invalid index");
		Node<E> current = head;
		int counter = 0;
		Node<E> previous = null;
		while (counter < index) {
			previous = current; current = current.next; counter++;
		}
		if (previous != null)
			previous.next = current.next;
		E result = current.element;
		size --;
		if (index == 0)
			head = current.next;
		if (index == size - 1)
			tail = previous;
		return result;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public Iterator<E> iterator() {
		return new MyLinkedListIterator<E>(this); // Create an iterator. Its constructor takes a list, pass this one.
	}
}

class MyArrayList<E> implements MyList<E>, Iterable<E> {

	private E[] array = null;
	private int size = 0;
	private int capacity = 0;

	public MyArrayList() {
		capacity = 10;
		array = (E[]) new Object[capacity];
	}

	private void expandIfNeeded() {
		if (size == capacity) {

			int oldCapacity = capacity;
			capacity *= 2;

			E[] newArray = (E[]) new Object[capacity];

			for (int i = 0; i < oldCapacity; i++)
				newArray[i] = array[i];

			array = newArray;
		}
	}

	@Override
	public void insert(int index, E object) throws Exception {

		if (index < 0 || index > size - 1)
			throw new Exception("Invalid index in MyArrayList.insert()");

		expandIfNeeded();

		for (int i = size - 1; i >= index; i--)
			array [i+1] = array[i];

		array[index] = object;

		size++;
	}

	@Override
	public void add(E object) {
		expandIfNeeded();
		array[size++] = object;
	}

	@Override
	public E get(int index) throws Exception {
		if (index < 0 || index > size - 1)
			throw new Exception("Invalid index in MyArrayList.get()");

		return array[index];
	}

	@Override
	public int indexOf(E object) {
		for (int i = 0; i < size; i++)
			if (array[i].equals(object))
				return i;
		return -1;
	}

	@Override
	public int lastIndexOf(E object) {
		for (int i = size - 1; i >= 0; i--)
			if (array[i].equals(object))
				return i;
		return -1;
	}

	@Override
	public E remove(int index) throws Exception {

		if (index < 0 || index > size - 1)
			throw new Exception("Invalid index in MyArrayList.get()");

		E result = array[index];

		for (int i = index; i < size -1; i++)
			array[i] = array[i+1];

		size--;

		return result;
	}

	@Override
	public E set(int index, E object) throws Exception {

		if (index < 0 || index > size - 1)
			throw new Exception("Invalid index in MyArrayList.get()");

		E result = array[index];

		array[index] = object;

		return result;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public String toString() {
		String result = "[";
		for (int i = 0; i < size; i++) { 
			result += array[i];
			if (i < size - 1)
				result += ", ";
		}
		return result + "]";
	}


	@Override
	public Iterator<E> iterator() {
		return new MyArrayListIterator<E>(this); // return an iterator, passing this list to its constructor 
	}
}
// Implement Iterator since this is an Iterator class
class MyArrayListIterator<E> implements Iterator<E> {
	MyArrayList<E> list; // store constructor's passed list
	int currentIndex = 0; // store iterator's index

	MyArrayListIterator(MyArrayList<E> list) { // take a MAL
		this.list = list; // store it
	}

	@Override
	public boolean hasNext() {
		return (currentIndex < list.size()) ? true : false; // next element exists if iterator's index <  MAL size
	}

	@Override
	public E next() {
		try {
			return list.get(currentIndex); //get element at iterator's index
		} catch (Exception e) {
			out.println("Invalid iterator index in MyArrayListIterator.next()");
			e.printStackTrace();
		} finally {
			currentIndex++; // always proceed with next element, even after exceptions
		}
		return null; // return null if exception was thrown
	}

}
