package utilitiesImpl.lists;


import org.w3c.dom.Node;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.lists.LinkedList;
import utilitiesImpl.nodes.ListNode;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Implementation of an unordered linked list.
 * Extends the `LinkedList` class and implements the `UnorderedListADT` interface.
 * Provides functionality to add elements to the front, rear, or after a specific target element.
 *
 * @param <T> the type of elements stored in the list
 */
public class UnorderedLinkedList<T> extends LinkedList<T> implements UnorderedListADT<T> {

    /**
     * Constructs an empty unordered linked list.
     */
    public UnorderedLinkedList() {
        super();
    }

    /**
     * Adds an element to the rear of the list.
     *
     * @param element the element to be added
     * @throws IllegalStateException if the element is null
     */
    @Override
    public void addToRear(T element) {
        if (element == null) {
            throw new IllegalStateException("Elemento não existe");
        }

        ListNode<T> novoNode = new ListNode<>(element);

        if (super.isEmpty()) {
            super.head = novoNode;
            super.tail = novoNode;

        } else {
            super.tail.setNext(novoNode);
            super.tail = novoNode;
        }

        super.modCount++;
        super.size++;
    }

    /**
     * Adds an element to the front of the list.
     *
     * @param element the element to be added
     * @throws IllegalArgumentException if the element is null
     */
    @Override
    public void addToFront(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Elemento não pode ser null");
        }

        ListNode<T> novoNode = new ListNode<>(element);

        if (super.isEmpty()) {
            // lista vazia head e tail apontam para o novo nó next = null
            super.head = novoNode;
            super.tail = novoNode;
        } else {
            // lista não vazia aponta o novo nó para o antigo head
            novoNode.setNext(super.head);
            super.head = novoNode;
        }

        super.size++;
        super.modCount++;
    }

    /**
     * Adds an element after a specific target element in the list.
     *
     * @param element the element to be added
     * @param target the target element after which the new element will be added
     * @throws IllegalArgumentException if the element or target is null
     * @throws NoSuchElementException if the target element is not found in the list
     */
    @Override
    public void addAfter(T element, T target) {
        if (element == null || target == null) {
            throw new IllegalArgumentException("Elemento ou target nulo");
        }

        ListNode<T> novoNode = new ListNode<>(element);
        ListNode<T> curr = super.head;

        // procura o nó target
        while (curr != null && !curr.getElement().equals(target)) {
            curr = curr.getNext();
        }

        if (curr == null) {
            throw new NoSuchElementException("");
        }

        // insere novoNode depois de curr
        novoNode.setNext(curr.getNext());
        curr.setNext(novoNode);

        // se inseriu no final, atualiza tail
        if (novoNode.getNext() == null) {
            tail = novoNode;
        }

        super.size++;
        super.modCount++;
    }


    @Override
    public void clear() {
        ListNode<T> current = head;

        while (current != null) {
            ListNode<T> next = current.getNext();

            current.setNext(null);
            current = next;
        }

        head = null;
        size = 0;
    }

}
