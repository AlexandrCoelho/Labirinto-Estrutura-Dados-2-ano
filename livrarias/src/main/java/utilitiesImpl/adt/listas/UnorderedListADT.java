package utilitiesImpl.adt.listas;

import customexceptions.EmptyCollectionException;

/**
 * This interface defines the structure of an unordered list.
 * It extends the ListADT interface and provides additional methods
 * for adding elements to specific positions in the list.
 *
 * @param <T> the type of elements stored in the list
 */
public interface UnorderedListADT<T> extends ListADT<T> {

    /**
     * Adds the specified element to the rear of the list.
     *
     * @param element the element to be added to the rear of the list
     */
    void addToRear(T element);

    /**
     * Adds the specified element to the front of the list.
     *
     * @param element the element to be added to the front of the list
     * @throws EmptyCollectionException if the collection is empty and the operation cannot be performed
     */
    void addToFront(T element) throws EmptyCollectionException;

    /**
     * Adds the specified element after the given target element in the list.
     *
     * @param element the element to be added to the list
     * @param target the target element after which the new element will be added
     * @throws EmptyCollectionException if the collection is empty and the operation cannot be performed
     */
    void addAfter(T element, T target) throws EmptyCollectionException;

}