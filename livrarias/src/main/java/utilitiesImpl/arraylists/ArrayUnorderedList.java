package utilitiesImpl.arraylists;


import utilitiesImpl.adt.listas.UnorderedListADT;

import java.util.NoSuchElementException;

/**
 * This class represents an unordered list implemented using an array.
 * It extends the ArrayList class and implements the UnorderedListADT interface.
 * Elements can be added to the front, rear, or after a specific target element.
 *
 * @param <T> the type of elements stored in the list
 */
public class ArrayUnorderedList<T> extends ArrayList<T> implements UnorderedListADT<T> {

    /**
     * Constructs an empty ArrayUnorderedList with the default capacity.
     */
    public ArrayUnorderedList() {
        super();
    }

    /**
     * Constructs an ArrayUnorderedList with the specified initial capacity.
     *
     * @param capacity the initial capacity of the list
     */
    public ArrayUnorderedList(int capacity) {
        super(capacity);
    }

    /**
     * Adds the specified element to the front of the list.
     * Shifts all existing elements one position to the right.
     *
     * @param element the element to be added to the front of the list
     * @throws NullPointerException if the element is null
     */
    @Override
    public void addToFront(T element) {
        if (element == null) {
            throw new NullPointerException("Elemento nulo");
        }

        if (super.size() >= super.elements.length) {
            super.expandCapacity();
        }

        T[] elements = super.elements;
        int currentSize = super.size();

        for (int i = currentSize; i > 0; i--) {
            elements[i] = elements[i - 1];
        }

        elements[0] = element;

        super.modCount++;
        super.size++;
    }

    /**
     * Adds the specified element to the rear of the list.
     *
     * @param element the element to be added to the rear of the list
     * @throws NullPointerException if the element is null
     */
    @Override
    public void addToRear(T element) {
        if (element == null) {
            throw new NullPointerException("Elemento nulo");
        }

        if (super.size() >= super.elements.length) {
            super.expandCapacity();
        }

        super.elements[super.size()] = element;

        super.modCount++;
        super.size++;
    }

    /**
     * Adds the specified element after the given target element in the list.
     * Shifts all elements after the target one position to the right.
     *
     * @param element the element to be added to the list
     * @param target the target element after which the new element will be added
     * @throws NullPointerException if the element or target is null
     */
    @Override
    public void addAfter(T element, T target) {
        if (element == null) {
            throw new NullPointerException("Elemento nulo");
        }
        if (target == null) {
            throw new NullPointerException("Target nulo");
        }

        int insert = super.find(target);
        if (insert == -1) {
            throw new NoSuchElementException("Target não encontrado");
        }

        if (super.size() >= super.elements.length) {
            super.expandCapacity();
        }

        T[] elements = super.elements;
        int currSize = super.size();

        for (int i = currSize; i > insert + 1; i--) {
            elements[i] = elements[i - 1];
        }

        elements[insert + 1] = element;
        super.modCount++;
        super.size++;
    }

    @Override
    public void clear() {
       super.elements = (T[]) new Object();

    }
}