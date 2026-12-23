package utilitiesImpl.nodes;

/**
 * Represents a node in a doubly linked list.
 * Each node contains an element and references to both the next and previous nodes.
 *
 * @param <T> the type of element stored in the node
 */
public class DoublyListNode<T> {

    /**
     * Reference to the next node in the list.
     */
    private DoublyListNode<T> next;

    /**
     * Reference to the previous node in the list.
     */
    private DoublyListNode<T> previous;

    /**
     * The element stored in the node.
     */
    private T element;

    /**
     * Constructs an empty node with null references.
     */
    public DoublyListNode() {
        this.next = null;
        this.previous = null;
        this.element = null;
    }

    /**
     * Constructs a node with the specified element and null references.
     *
     * @param element the element to be stored in the node
     */
    public DoublyListNode(T element) {
        this.element = element;
        this.next = null;
        this.previous = null;
    }

    /**
     * Constructs a node with the specified references and element.
     *
     * @param next the reference to the next node
     * @param previous the reference to the previous node
     * @param element the element to be stored in the node
     */
    public DoublyListNode(DoublyListNode<T> next, DoublyListNode<T> previous, T element) {
        this.next = next;
        this.previous = previous;
        this.element = element;
    }

    /**
     * Returns the reference to the next node.
     *
     * @return the next node
     */
    public DoublyListNode<T> getNext() {
        return next;
    }

    /**
     * Sets the reference to the next node.
     *
     * @param next the new next node
     */
    public void setNext(DoublyListNode<T> next) {
        this.next = next;
    }

    /**
     * Returns the reference to the previous node.
     *
     * @return the previous node
     */
    public DoublyListNode<T> getPrevious() {
        return previous;
    }

    /**
     * Sets the reference to the previous node.
     *
     * @param previous the new previous node
     */
    public void setPrevious(DoublyListNode<T> previous) {
        this.previous = previous;
    }

    /**
     * Returns the element stored in the node.
     *
     * @return the element stored in the node
     */
    public T getElement() {
        return element;
    }

    /**
     * Sets the element stored in the node.
     *
     * @param element the new element to be stored
     */
    public void setElement(T element) {
        this.element = element;
    }
}