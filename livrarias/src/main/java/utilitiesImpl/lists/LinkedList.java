package utilitiesImpl.lists;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.listas.ListADT;
import utilitiesImpl.nodes.ListNode;

import java.util.Iterator;

/**
 * Abstract implementation of a linked list.
 * Provides common functionality for linked list operations such as adding, removing, and iterating over elements.
 *
 * @param <T> the type of elements stored in the list
 */
public abstract class LinkedList<T> implements ListADT<T> {

    /**
     * Reference to the first node in the list.
     */
    protected ListNode<T> head;

    /**
     * Reference to the last node in the list.
     */
    protected ListNode<T> tail;

    /**
     * Number of elements in the list.
     */
    protected int size;

    /**
     * Modification count for tracking structural changes.
     */
    protected int modCount;

    /**
     * Constructs an empty linked list.
     */
    protected LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.modCount = 0;
    }

    /**
     * Removes and returns the first element in the list.
     *
     * @return the first element in the list
     */
    @Override
    public T removeFirst() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Lista vazia");
        }

        T element = this.head.getElement();

        if (this.head == this.tail) {
            this.head = null;
            this.tail = null;
        } else {
            this.head = head.getNext();
        }

        this.modCount++;
        this.size--;

        return element;
    }

    /**
     * Removes and returns the last element in the list.
     *
     * @return the last element in the list
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public T removeLast() throws EmptyCollectionException {
        T element = this.last();

        if (this.head == this.tail) {
            this.head = null;
            this.tail = null;
        } else {
            ListNode<T> curr = head;

            while (curr.getNext() != this.tail) {
                curr = curr.getNext();
            }

            curr.setNext(null);
            this.tail = curr;
        }

        this.modCount++;
        this.size--;

        return element;
    }

    /**
     * Removes and returns the specified element from the list.
     *
     * @param element the element to be removed
     * @return the removed element
     * @throws EmptyCollectionException if the list is empty
     * @throws IllegalArgumentException if the element is null
     */
    @Override
    public T remove(T element) throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Lista vazia");
        }

        if (element == null) {
            throw new IllegalArgumentException("Elemento não pode ser nulo");
        }

        if (this.head.getElement().equals(element)) {
            return this.removeFirst();
        }

        if (this.tail.getElement().equals(element)) {
            return this.removeLast();
        }

        ListNode<T> curr = head;
        ListNode<T> prev = null;

        while (curr != null && !curr.getElement().equals(element)) {
            prev = curr;
            curr = curr.getNext();
        }

        if (curr == null) {
            throw new EmptyCollectionException("Elemento não encontrado");
        }

        T toReturn = curr.getElement();
        prev.setNext(curr.getNext());

        if (curr == tail) {
            tail = prev;
        }

        this.modCount++;
        this.size--;

        return toReturn;
    }

    /**
     * Returns the first element in the list.
     *
     * @return the first element in the list
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Lista vazia");
        }

        return this.head.getElement();
    }

    /**
     * Returns the last element in the list.
     *
     * @return the last element in the list
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public T last() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Lista vazia");
        }

        return tail.getElement();
    }

    /**
     * Checks if the list contains the specified element.
     *
     * @param target the element to check for
     * @return true if the element is in the list, false otherwise
     */
    @Override
    public boolean contains(T target) {
        if (target == null) {
            return false;
        }

        if (isEmpty()) {
            return false;
        }

        ListNode<T> curr = this.head;

        while (curr != null) {
            if (curr.getElement().equals(target)) {
                return true;
            }
            curr = curr.getNext();
        }

        return false;
    }

    /**
     * Checks if the list is empty.
     *
     * @return true if the list is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the number of elements in the list.
     *
     * @return the size of the list
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Converts the list to an array.
     *
     * @return an array containing all elements in the list
     */
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        ListNode<T> current = head;
        T[] result = (T[]) new Object[size()];

        for (int i = 0; i < size(); i++) {
            result[i] = current.getElement();
            current = current.getNext();
        }

        return result;
    }

    /**
     * Returns a string representation of the list.
     *
     * @return a string representation of the list
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");

        ListNode<T> curr = this.head;
        while (curr != null) {

            sb.append(curr.getElement());

            if (curr.getNext() == null) {
                sb.append(", ");
            }

            curr = curr.getNext();
        }

        sb.append("}");
        return sb.toString();
    }

    /**
     * Returns an iterator over the elements in the list.
     *
     * @return an iterator for the list
     */
    @Override
    public Iterator<T> iterator() {
        return new BasicIterator();
    }

    /**
     * Inner class for the iterator implementation.
     */
    protected class BasicIterator implements Iterator<T> {
        protected ListNode<T> current;
        protected ListNode<T> toRemove;
        protected boolean okToRemove = false;
        protected int expectedModCount;

        /**
         * Constructs a new iterator for the list.
         */
        public BasicIterator() {
            this.current = head;
            this.toRemove = null;
            this.expectedModCount = modCount;
        }

        /**
         * Checks if there are more elements to iterate over.
         *
         * @return true if there are more elements, false otherwise
         */
        public boolean hasNext() {
            return current != null;
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element
         */
        public T next() {
            if (this.expectedModCount != modCount)
                throw new java.util.ConcurrentModificationException();

            if (!hasNext())
                throw new java.util.NoSuchElementException();

            this.toRemove = this.current;
            this.current = this.current.getNext();

            this.okToRemove = true;
            return toRemove.getElement();
        }

        /**
         * Removes the last element returned by the iterator.
         */
        @Override
        public void remove() {
            if (expectedModCount != modCount) {
                throw new java.util.ConcurrentModificationException();
            }

            if (!okToRemove) {
                throw new IllegalStateException("Não há pode remover");
            }

            try {
                LinkedList.this.remove(toRemove.getElement());
            } catch (EmptyCollectionException e) {
                throw new RuntimeException(e);
            }

            this.okToRemove = false;
            this.expectedModCount = modCount;
        }
    }
}