package utilitiesImpl.stack;

import customexceptions.EmptyCollectionException;
import customexceptions.NullElementException;
import utilitiesImpl.adt.StackADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import java.util.Iterator;

/**
 * Behavior of a stack implemented using an array.
 *
 * @param <T> the type of element stored in the stack
 */
public class ArrayStack<T> implements StackADT<T> {
    /**
     * Default initial capacity of the array.
     */
    private static final int BY_DEFAULT_CONSTRUCTOR = 10;

    /**
     * Expansion factor of the array when reaching maximum capacity.
     */
    private static final int EXPANSION_FACTOR = 2;

    /**
     * The array that stores the elements of the stack.
     */
    protected T[] stack;

    /**
     * The index of the top of the stack.
     */
    protected int top;

    /**
     * Creates a new empty stack with default initial capacity.
     */
    @SuppressWarnings("unchecked")
    public ArrayStack() {
        this.stack = (T[]) new Object[BY_DEFAULT_CONSTRUCTOR];
        this.top = 0;
    }


    /**
     * Creates a new empty stack with the specified capacity.
     *
     * @param capacidade the initial capacity of the stack
     */
    @SuppressWarnings("unchecked")
    public ArrayStack(int capacidade) {
        this.stack = (T[]) new Object[capacidade];
        this.top = 0;
    }

    /**
     * Adds the specified element to the top of this stack.
     *
     * @param element the element to be added to this stack
     * @throws NullElementException if the element is null
     */
    @Override
    public void push(T element) throws NullElementException {
        if (element == null) {
            throw new NullElementException("Element cannot be null");
        }

        if (this.top == this.stack.length) {
            expandCapacity();
        }

        this.stack[this.top++] = element;
    }


    /**
     * Expands the capacity of the internal array.
     */
    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        T[] arrayRedimensionado = (T[]) new Object[this.stack.length * EXPANSION_FACTOR];

        for (int i = 0; i < this.stack.length; i++) {
            arrayRedimensionado[i] = this.stack[i];
        }

        this.stack = arrayRedimensionado;
    }

    /**
     * Removes and returns the element at the top of this stack.
     *
     * @return the element removed from the top of this stack
     * @throws EmptyCollectionException if this stack is empty
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Array Stack Vazio");
        }

        this.top--;
        T element = this.stack[this.top];
        //problema dos toString
        this.stack[this.top] = null;

        return element;
    }

    /**
     * Returns the element at the top of this stack without removing it.
     *
     * @return the element at the top of this stack
     * @throws EmptyCollectionException if this stack is empty
     */
    @Override
    public T peek() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Array Stack Vazio");
        }

        return this.stack[this.top - 1];
    }

    /**
     * Returns true if this stack contains no elements.
     *
     * @return true if this stack is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return this.top == 0;
    }

    /**
     * Returns the number of elements in this stack.
     *
     * @return the number of elements in this stack
     */
    @Override
    public int size() {
        return this.top;
    }

    /**
     * Returns a string representation of this stack.
     *
     * @return a string representing this stack
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ArrayStack [");
        int counter = this.top - 1;

        for (int i = counter; i >= 0; i--) {
            sb.append(this.stack[i]);

            if (i > 0) {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }

}
