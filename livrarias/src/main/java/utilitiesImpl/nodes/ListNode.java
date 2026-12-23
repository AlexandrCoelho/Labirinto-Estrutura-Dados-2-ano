package utilitiesImpl.nodes;

/**
 * Represents a node in a singly linked list.
 * Each node contains an element and a reference to the next node.
 *
 * @param <T> the type of element stored in the node
 */
public class ListNode<T> {
    /**
     * Reference to the next node in the list.
     */
    private ListNode<T> next;

    /**
     * The element stored in the node.
     */
    private T element;

    /**
     * Constructs a node with the specified element and no next reference.
     *
     * @param element the element to be stored in the node
     */
    public ListNode(T element) {
        this.next = null;
        this.element = element;
    }

    /**
     * Returns the reference to the next node.
     *
     * @return the next node
     */
    public ListNode<T> getNext() {
        return next;
    }

    /**
     * Sets the reference to the next node.
     *
     * @param next the new next node
     */
    public void setNext(ListNode<T> next) {
        this.next = next;
    }

    /**
     * Sets the element stored in the node.
     *
     * @param element the new element to be stored
     */
    public void setElement(T element) {
        this.element = element;
    }

    /**
     * Returns the element stored in the node.
     *
     * @return the element stored in the node
     */
    public T getElement() {
        return element;
    }

}