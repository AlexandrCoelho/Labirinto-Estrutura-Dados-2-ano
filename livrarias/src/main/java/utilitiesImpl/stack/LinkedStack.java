package utilitiesImpl.stack;


import customexceptions.EmptyCollectionException;
import customexceptions.NullElementException;
import utilitiesImpl.adt.StackADT;
import utilitiesImpl.nodes.ListNode;

/**
 * Behavior of a stack implemented using nodes.
 *
 * @param <T> the type of element stored in the stack
 */
public class LinkedStack<T> implements StackADT<T> {

    /**
     * Reference to the top node of the stack.
     */
    protected ListNode<T> top;

    /**
     * The number of elements in the stack.
     */
    protected int size;

    /**
     * Creates a new empty stack.
     */
    public LinkedStack() {
        this.top = null;
        this.size = 0;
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
        ListNode<T> novoNode = new ListNode<>(element);

        novoNode.setNext(this.top);
        this.top = novoNode;
        this.size++;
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
            throw new EmptyCollectionException("Empty LinkedStack");
        }

        T elemento = this.top.getElement();
        this.top = this.top.getNext();
        this.size--;

        return elemento;
    }

    /**
     * Returns the element at the top of this stack without removing it.
     *
     * @return the element at the top of this stack
     */
    @Override
    public T peek() {
        return this.top.getElement();
    }

    /**
     * Returns true if this stack contains no elements.
     *
     * @return true if this stack is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Returns the number of elements in this stack.
     *
     * @return the number of elements in this stack
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Returns a string representation of this stack.
     *
     * @return a string representing this stack
     */
    @Override
    public String toString() {
        ListNode<T> curr = this.top;
        StringBuilder sb = new StringBuilder("LinkedStack [");

        while (curr != null) {
            sb.append(curr.getElement());

            if (curr.getNext() != null) {
                sb.append(", ");
            }

            curr = curr.getNext();
        }

        sb.append("]");
        return sb.toString();
    }

}
