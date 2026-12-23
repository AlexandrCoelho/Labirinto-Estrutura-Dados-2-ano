package utilitiesImpl.queues;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.nodes.ListNode;

/**
 * Implementation of a queue using a singly linked list.
 * Uses a linked structure with nodes to provide efficient queue operations.
 * Maintains references to both front and rear for O(1) enqueue and dequeue operations.
 *
 * @param <T> the type of elements stored in the queue
 */
public class LinkedQueue<T> implements QueueADT<T> {

    /** Reference to the first node in the queue (front). */
    protected ListNode<T> front;

    /** Reference to the last node in the queue (rear). */
    protected ListNode<T> rear;

    /** Counter for the number of elements in the queue. */
    private int size;

    /**
     * Default constructor. Initializes an empty queue.
     */
    public LinkedQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /**
     * Adds an element to the rear of the queue.
     * Time complexity: O(1).
     *
     * @param element the element to be added
     */
    @Override
    public void enqueue(T element) {
        ListNode<T> novoNode = new ListNode<>(element);

        if (this.isEmpty()) {
            this.front = novoNode;
        } else {
            this.rear.setNext(novoNode);
        }

        this.rear = novoNode;
        this.size++;
    }

    /**
     * Removes and returns the element at the front of the queue.
     * Time complexity: O(1).
     *
     * @return the removed element
     * @throws EmptyCollectionException if the queue is empty
     */
    @Override
    public T dequeue() throws EmptyCollectionException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("Nada p/remover.");
        }

        T result = front.getElement();
        this.front = front.getNext();

        if (this.front == null) {
            this.rear = null;
        }

        this.size--;
        return result;
    }

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * @return the first element in the queue
     * @throws EmptyCollectionException if the queue is empty
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Não existem elementos");
        }

        return this.front.getElement();
    }

    /**
     * Checks if the queue is empty.
     *
     * @return true if the queue is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Returns the number of elements in the queue.
     *
     * @return the size of the queue
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Returns a string representation of the queue.
     * Elements are displayed in order from front to rear, separated by spaces.
     *
     * @return a string representation of the queue in the format [elem1 elem2 ...]
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        ListNode<T> curr = this.front;

        while (curr != null) {
            sb.append(curr.getElement());

            if (curr.getNext() != null) {
                sb.append(" ");
            }

            curr = curr.getNext();
        }

        sb.append("]");
        return sb.toString();
    }
}