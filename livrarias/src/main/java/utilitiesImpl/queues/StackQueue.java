package utilitiesImpl.queues;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.adt.StackADT;
import utilitiesImpl.stack.LinkedStack;

/**
 * Implementation of a queue using two stacks.
 * This implementation uses two stacks to simulate FIFO (First-In-First-Out) behavior:
 * - The 'in' stack receives all enqueue operations
 * - The 'out' stack handles dequeue/first operations
 * Elements are transferred from 'in' to 'out' only when needed, reversing their order.
 *
 * @param <T> the type of elements stored in the queue
 */
public class StackQueue<T> implements QueueADT<T> {

    /** Stack used to insert elements into the queue. */
    private final StackADT<T> in;

    /** Stack used to remove elements from the queue. */
    private final StackADT<T> out;

    /** Number of elements in the queue. */
    private int size;

    /**
     * Default constructor. Initializes an empty queue with two empty stacks.
     */
    public StackQueue() {
        this.in = new LinkedStack<>();
        this.out = new LinkedStack<>();
        this.size = 0;
    }

    /*
     * Adds an element to the rear of the queue.
     * Time complexity: O(1).
     *
     * @param element the element to be added
     * @throws IllegalArgumentException if the element is null
     */
    @Override
    public void enqueue(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Elemento não pode ser null");
        }

        in.push(element);
        this.size++;
    }

    /**
     * Removes and returns the element at the front of the queue.
     * If the 'out' stack is empty, transfers all elements from 'in' to 'out',
     * reversing their order to maintain FIFO behavior.
     * Time complexity: O(1) amortized, O(n) worst case when transfer is needed.
     *
     * @return the removed element
     * @throws EmptyCollectionException if the queue is empty
     */
    @Override
    public T dequeue() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Stack queue vazia");
        }

        if (out.isEmpty()) {
            while (!in.isEmpty()) {
                out.push(in.pop());
            }
        }

        T result = out.pop();
        this.size--;
        return result;
    }

    /**
     * Returns the element at the front of the queue without removing it.
     * If the 'out' stack is empty, transfers all elements from 'in' to 'out'.
     * Time complexity: O(1) amortized, O(n) worst case when transfer is needed.
     *
     * @return the first element in the queue
     * @throws EmptyCollectionException if the queue is empty
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Stack queue vazia");
        }

        if (out.isEmpty()) {
            while (!in.isEmpty()) {
                out.push(in.pop());
            }
        }

        return out.peek();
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

}