package utilitiesImpl.binaryTree.heaps;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.binaryTree.ArrayBinaryTree;
import utilitiesImpl.binaryTree.adt.HeapADT;

/**
 * Implementação de uma Min Heap (árvore binária completa onde cada pai é menor que os filhos).
 * Usa um array interno para armazenar os elementos.
 */
public class MinHeap<T extends Comparable<T>> extends ArrayBinaryTree<T> implements HeapADT<T> {
    // Fator de multiplicação quando o array precisa crescer
    private static final int FACTOR = 2;


    /**
     * Adiciona um novo elemento à heap.
     * Coloca o elemento no final e depois reorganiza para manter a propriedade da min heap.
     */
    @Override
    public void addElement(T element) {
        // Se o array estiver cheio, duplica a capacidade
        if (size == tree.length) {
            this.expandCapacity();
        }

        // Coloca o novo elemento na primeira posição livre (no final)
        tree[size] = element;
        size++;

        // Se houver mais de um elemento, reorganiza a heap de baixo para cima
        if (size > 1) {
            this.heapifyAdd();
        }
    }


    /**
     * Reorganiza a heap após adicionar um elemento (sobe o elemento até a posição correta).
     * O elemento adicionado "sobe" enquanto for menor que o pai.
     */
    public void heapifyAdd() {
        T element;
        int next = size - 1; // Índice do último elemento (recém-adicionado)
        element = tree[next]; // Guarda o elemento a ser inserido

        // Enquanto não chegar à raiz (índice 0) E o elemento for MENOR que o pai
        while (next != 0 && element.compareTo(tree[(next - 1) / 2]) < 0) {
            // Move o pai para baixo (para a posição do filho)
            tree[next] = tree[(next - 1) / 2];
            // Atualiza o índice para a posição do pai
            next = (next - 1) / 2;
        }

        // Coloca o elemento na posição correta encontrada
        tree[next] = element;
    }

    /**
     * Expande a capacidade do array interno quando está cheio.
     * Cria um novo array com o dobro do tamanho e copia os elementos.
     */
    public void expandCapacity() {
        T[] tmp = (T[]) new Comparable[super.tree.length * FACTOR];

        for (int i = 0; i < super.tree.length; i++) {
            tmp[i] = super.tree[i];
        }

        super.tree = tmp;
    }

    /**
     * Remove e retorna o elemento mínimo (sempre na raiz - índice 0).
     * Depois reorganiza a heap de cima para baixo.
     */
    public T removeMin() throws EmptyCollectionException {
        // Verifica se a heap está vazia
        if (this.size == 0) {
            throw new EmptyCollectionException("MinHeap");
        }

        T minElement = tree[0];
        tree[0] = tree[size - 1];

        tree[size - 1] = null;
        size--;

        if (size > 1) {
            heapifyRemove();
        }

        return minElement;
    }

    /**
     * Reorganiza a heap após remover o mínimo (desce o elemento até a posição correta).
     * O elemento na raiz "desce" trocando com o menor filho até estar na posição correta.
     */
    private void heapifyRemove() {
        int node = 0;
        T element = tree[node]; // Retiramos o elemento para "encaixar" depois

        while ((2 * node + 1) < size) { // Enquanto houver pelo menos o filho esquerdo
            int left = 2 * node + 1;
            int right = 2 * node + 2;
            int next = left;

            // Se o direito existir e for menor que o esquerdo
            if (right < size && tree[right].compareTo(tree[left]) < 0) {
                next = right;
            }

            // Se o nosso elemento for menor ou igual ao menor filho, paramos
            if (element.compareTo(tree[next]) <= 0) {
                break;
            }

            // Caso contrário, subimos o filho
            tree[node] = tree[next];
            node = next;
        }
        // Colocamos o elemento na sua posição final de descanso
        tree[node] = element;
    }

    /**
     * Retorna o elemento mínimo sem remover (sempre está na raiz).
     */
    @Override
    public T findMin() throws EmptyCollectionException {
        // Verifica se a heap está vazia
        if (isEmpty()) {
            throw new EmptyCollectionException("");
        }

        // Retorna o elemento na raiz (índice 0)
        return tree[0];
    }




}