package utilitiesImpl.arraylists;


import utilitiesImpl.adt.listas.OrderedListADT;

/**
 * This class represents an ordered list implemented using an array.
 * It extends the ArrayList class and implements the OrderedListADT interface.
 * Elements are stored in a sorted order based on their natural ordering.
 *
 * @param <T> the type of elements stored in the list, which must be comparable
 */
public class ArrayOrderedList<T extends Comparable<? super T>> extends ArrayList<T> implements OrderedListADT<T> {

    /**
     * Constructs an empty ArrayOrderedList with the default capacity.
     * Initializes the internal array and other attributes.
     */
    @SuppressWarnings("unchecked")
    public ArrayOrderedList() {
        super.elements = (T[]) new Comparable[DEFAULT_CAPACITY];
        super.modCount = 0;
        super.size = 0;
    }

    /**
     * Adds the specified element to the list while maintaining the order.
     * The element is inserted at the correct position based on its natural ordering.
     *
     * @param element the element to be added to the list
     * @throws IllegalArgumentException if the element is null
     */
    @Override
    public void add(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Elemento não pode ser null");
        }
        if (super.size >= super.elements.length) {
            this.expandCapacity();
        }

        if (super.isEmpty()) {
            super.elements[0] = element;

            super.modCount++;
            super.size++;

            return;
        }

        int insert = 0;
        while (insert < super.size && element.compareTo(super.elements[insert]) > 0) {
            insert++;
        }

        for (int j = super.size; j > insert; j--) {
            super.elements[j] = super.elements[j - 1];
        }

        super.elements[insert] = element;

        super.modCount++;
        super.size++;
    }

    /**
     * Expands the capacity of the internal array when it is full.
     * Creates a new array with a larger size and copies the elements to it.
     */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] temp = (T[]) new Comparable[elements.length * EXPAND_FACTOR];

        for (int i = 0; i < this.size; i++) {
            temp[i] = elements[i];
        }

        this.elements = temp;
    }

    @Override
    @SuppressWarnings("")
    public void clear() {
        this.elements = (T[]) new Comparable[DEFAULT_CAPACITY];
    }
}