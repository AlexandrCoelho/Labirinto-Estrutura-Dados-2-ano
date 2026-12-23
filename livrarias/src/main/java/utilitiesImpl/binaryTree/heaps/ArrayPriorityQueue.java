package utilitiesImpl.binaryTree.heaps;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.binaryTree.adt.PriorityQueueADT;

/**
 * Implementação de uma fila de prioridade usando uma Min Heap.
 * Elementos com menor valor têm maior prioridade (são processados primeiro).
 * Herda toda a funcionalidade da MinHeap e adapta os métodos para a interface de fila.
 */
public class ArrayPriorityQueue<T extends Comparable<T>> extends MinHeap<T> implements PriorityQueueADT<T> {

    /**
     * Adiciona um elemento à fila de prioridade.
     * O elemento é inserido na posição correta baseado na sua prioridade.
     *
     * @param element elemento a ser adicionado
     */
    public void enqueue(T element) {
        super.addElement(element);
    }

    /**
     * Remove e retorna o elemento com maior prioridade (menor valor).
     *
     * @return elemento com maior prioridade
     * @throws EmptyCollectionException se a fila estiver vazia
     */
    public T dequeue() throws EmptyCollectionException {
        return super.removeMin();
    }

    /**
     * Retorna o elemento com maior prioridade sem remover.
     *
     * @return elemento com maior prioridade
     */
    public T peek() throws EmptyCollectionException {
        return super.findMin();
    }

    /**
     * Verifica se a fila está vazia.
     *
     * @return true se vazia, false caso contrário
     */
    @Override
    public boolean isEmpty() {
        return super.isEmpty();
    }

    /**
     * Retorna o número de elementos na fila.
     *
     * @return número de elementos
     */
    @Override
    public int size() {
        return super.size();
    }
}