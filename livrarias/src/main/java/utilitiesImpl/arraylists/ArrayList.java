package utilitiesImpl.arraylists;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.listas.ListADT;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Abstract array-backed implementation of a resizable list.
 * Provides common operations (add/remove/query) and a fail-fast iterator.
 *
 * @param <T> element type stored in the list
 */
public abstract class ArrayList<T> implements ListADT<T> {
    /**
     * Default initial capacity used when no capacity is provided.
     */
    protected static final int DEFAULT_CAPACITY = 10;
    /**
     * Expansion multiplier used when growing the internal array.
     */
    protected static final int EXPAND_FACTOR = 2;

    /**
     * Internal array that stores list elements. Elements beyond `size` are null.
     */
    protected T[] elements;
    /**
     * Current number of elements stored in the list.
     */
    protected int size;
    /**
     * Modification count used to detect concurrent modifications for the iterator.
     */
    protected int modCount;

    /**
     * Construct an ArrayList with the default capacity.
     */
    @SuppressWarnings("unchecked")
    public ArrayList() {
        this.elements = (T[]) new Object[DEFAULT_CAPACITY];
        this.modCount = 0;
        this.size = 0;
    }

    /**
     * Construct an ArrayList with a given initial capacity.
     *
     * @param capacity initial capacity for the internal array
     */
    @SuppressWarnings("unchecked")
    public ArrayList(int capacity) {
        this.elements = (T[]) new Object[capacity];
        this.modCount = 0;
        this.size = 0;
    }

    /**
     * Expand the internal array when capacity is exceeded.
     * Copies existing elements into a new larger array.
     */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] temp = (T[]) new Object[elements.length * EXPAND_FACTOR];

        for (int i = 0; i < this.size; i++) {
            temp[i] = elements[i];
        }

        this.elements = temp;
    }

    /**
     * Remove and return the first element.
     *
     * @return the removed first element
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public T removeFirst() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("A list está vazia");
        }

        T element = this.elements[0];

        for (int i = 0; i < this.size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[this.size - 1] = null;

        this.modCount++;
        this.size--;

        return element;
    }

    /**
     * Remove and return the last element.
     *
     * @return the removed last element
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public T removeLast() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Coleção vazia");
        }

        T element = this.last();

        this.elements[size - 1] = null;

        this.modCount++;
        this.size--;

        return element;
    }

    /**
     * Remove and return the first occurrence of the specified element.
     *
     * @param element element to remove (must not be null)
     * @return removed element
     * @throws EmptyCollectionException if the list is empty
     * @throws IllegalArgumentException if element is null
     * @throws NoSuchElementException   if element is not found
     */
    @Override
    public T remove(T element) throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Coleção vazia");
        }

        if (element == null) {
            throw new IllegalArgumentException("Elemento não pode ser null");
        }

        int indice = this.find(element);

        if (indice == -1) {
            throw new NoSuchElementException("Elemento não existe na lista");
        }

        T toRemove = elements[indice];

        for (int i = indice; i < this.size - 1; i++) {
            this.elements[i] = this.elements[i + 1];
        }

        this.elements[this.size - 1] = null;

        this.modCount++;
        this.size--;

        return toRemove;
    }

    /**
     * Return (without removing) the first element.
     *
     * @return first element
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Coleção vazia");
        }

        return this.elements[0];
    }

    /**
     * Return (without removing) the last element.
     *
     * @return last element
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public T last() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Coleção vazia");
        }

        return this.elements[size - 1];
    }

    /**
     * Check whether the list contains the target element.
     *
     * @param target element to search for
     * @return true if found, false otherwise
     */
    @Override
    public boolean contains(T target) {
        return this.find(target) != -1;
    }

    /**
     * Find the index of the target element or return -1 if not found.
     * Null targets return -1.
     *
     * @param target element to locate
     * @return index of target or -1
     */
    protected int find(T target) {
        if (target == null) {
            return -1;
        }

        for (int i = 0; i < this.size; i++) {
            if (this.elements[i] != null && this.elements[i].equals(target)) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Check if the list is empty.
     *
     * @return true when size == 0
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Return the number of elements currently in the list.
     *
     * @return current size
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Return a fail-fast iterator over the list elements in order.
     *
     * @return iterator instance
     */
    @Override
    public Iterator<T> iterator() {
        return new BasicIterator();
    }

    /**
     * Basic fail-fast iterator implementation.
     * - Uses expectedModCount to detect structural modifications.
     * - Supports remove() once per next() call.
     */
    private class BasicIterator implements Iterator<T> {

        private int curr;
        private boolean okRemove;
        private int expectedModCount;

        public BasicIterator() {
            this.curr = 0;
            this.okRemove = false;
            this.expectedModCount = modCount;
        }

        @Override
        public boolean hasNext() {
            return curr < size();
        }

        @Override
        public T next() {
            if (this.expectedModCount != modCount) {
                throw new ConcurrentModificationException("Inconsitencia de dados");
            }

            if (!hasNext()) {
                throw new NoSuchElementException("Não existe próximo");
            }

            this.okRemove = true;
            return elements[curr++];
        }

        @Override
        public void remove() {
            if (this.expectedModCount != modCount) {
                throw new ConcurrentModificationException("Inconsistencia de dados");
            }

            if (!okRemove) {
                throw new IllegalStateException("Elemento não pode ser removido da ArrayList");
            }

            try {
                ArrayList.this.remove(elements[curr - 1]);
            } catch (EmptyCollectionException exception) {
                throw new RuntimeException(exception);
            }

            this.curr--;
            this.expectedModCount = modCount;

            this.okRemove = false;
        }
    }
}