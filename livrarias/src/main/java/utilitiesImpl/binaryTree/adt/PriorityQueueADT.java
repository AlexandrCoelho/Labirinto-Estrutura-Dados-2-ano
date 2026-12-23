package utilitiesImpl.binaryTree.adt;

import customexceptions.EmptyCollectionException;

public interface PriorityQueueADT<T> {
    void enqueue(T element);

    T dequeue() throws EmptyCollectionException; // remove o de maior prioridade

    T peek() throws EmptyCollectionException;    // vê o de maior prioridade

    boolean isEmpty();

    int size();
}
