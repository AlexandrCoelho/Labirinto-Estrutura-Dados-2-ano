package utilitiesImpl.queues;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Implementation of a circular array-based queue.
 * Uses a circular approach to efficiently reuse array space without shifting elements.
 * When the queue reaches capacity, it automatically expands.
 *
 * @param <T> the type of elements stored in the queue
 */
public class CircularArrayQueue<T> implements QueueADT<T> {
    /** Default capacity when creating a queue with the no-args constructor. */
    private static final int BY_DEFAULT_CONSTRUCTOR = 10;

    /** Factor by which the array capacity is multiplied during expansion. */
    private static final int EXPANSION_FACTOR = 2;

    /** Array that stores the queue elements. */
    private T[] elements;

    /** Index of the front of the queue (where dequeue operations occur). */
    private int front;

    /** Index of the rear of the queue (where enqueue operations occur). */
    private int rear;

    /** Number of elements currently stored in the queue. */
    private int counter;

    /**
     * Default constructor. Creates a queue with the default initial capacity.
     */
    @SuppressWarnings("unchecked")
    public CircularArrayQueue() {
        this.elements = (T[]) new Object[BY_DEFAULT_CONSTRUCTOR];
        this.front = 0;
        this.rear = 0;
        this.counter = 0;
    }

    /**
     * Constructor that allows specifying the initial capacity.
     *
     * @param capacity the initial capacity of the array
     */
    @SuppressWarnings("unchecked")
    public CircularArrayQueue(int capacity) {
        this.elements = (T[]) new Object[capacity];
        this.front = 0;
        this.rear = 0;
        this.counter = 0;
    }

    /**
     * Doubles the array capacity when it reaches its limit.
     * Creates a new array and transfers all elements to maintain queue order.
     * Time complexity: O(n).
     */
    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        T[] tmp = (T[]) new Object[elements.length * EXPANSION_FACTOR];

        for (int i = 0; i < counter; i++) {
            tmp[i] = elements[(front + i) % elements.length];
        }

        this.elements = tmp;
        this.front = 0;
        this.rear = counter;
    }


    /**
     * Adds an element to the rear of the queue.
     * If the queue is full, automatically expands the capacity.
     *
     * @param element the element to be added
     */
    @Override
    public void enqueue(T element) {
        if (this.counter == this.elements.length) {
            expandCapacity();
        }

        this.elements[this.rear] = element;
        this.rear = (rear + 1) % elements.length;
        this.counter++;
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the removed element
     * @throws NoSuchElementException if the queue is empty
     */
    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Nada para remover");
        }

        T element = elements[this.front];
        elements[this.front] = null;
        this.front = (this.front + 1) % elements.length;
        this.counter--;

        return element;
    }

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * @return the first element in the queue
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (this.elements[front] == null) {
            throw new EmptyCollectionException("Nao existe elemento na CircularQueue");
        }

        return this.elements[front];
    }


    /**
     * Checks if the queue is empty.
     *
     * @return true if the queue is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return this.counter == 0;
    }

    /**
     * Returns the number of elements in the queue.
     *
     * @return the number of elements
     */
    @Override
    public int size() {
        return this.counter;
    }

    /**
     * Returns a string representation of the queue.
     * Elements are displayed in order from front to rear.
     *
     * @return a string representation of the queue in the format [elem1, elem2, ...]
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");

        for (int i = 0; i < counter; i++) {
            int posiçao = (front + i) % elements.length;
            sb.append(elements[posiçao]);

            if (i < counter - 1) {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }
}