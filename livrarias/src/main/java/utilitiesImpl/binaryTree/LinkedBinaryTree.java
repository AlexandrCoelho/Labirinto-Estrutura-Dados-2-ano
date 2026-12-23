package utilitiesImpl.binaryTree;

import customexceptions.EmptyCollectionException;
import customexceptions.NotFoundException;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.binaryTree.adt.BinaryTreeADT;
import utilitiesImpl.lists.UnorderedLinkedList;
import utilitiesImpl.nodes.BinaryTreeNode;
import utilitiesImpl.queues.LinkedQueue;

import java.util.Iterator;

public abstract class LinkedBinaryTree<T> implements BinaryTreeADT<T> {
    protected BinaryTreeNode<T> root;
    protected int size;

    public LinkedBinaryTree() {
        this.root = null;
        this.size = 0;
    }

    public LinkedBinaryTree(T element) {
        this.root = new BinaryTreeNode<>(element);
        this.size = 1;
    }

    @Override
    public T getRoot() throws EmptyCollectionException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("Árvore vazia");
        }

        return this.root.getElement();
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean contains(T targetElement) throws EmptyCollectionException {
        if (targetElement == null) {
            return false;
        }

        if (isEmpty()) {
            return false;
        }

        try {
            return this.find(targetElement) != null;

        } catch (NotFoundException e) {
            return false;
        }
    }

    @Override
    public T find(T targetElement) throws EmptyCollectionException, NotFoundException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Está vazio");
        }

        BinaryTreeNode<T> curr = this.findRecursive(targetElement, this.root);

        if (curr == null) {
            throw new NotFoundException("Elemento não encontrado");
        }

        return curr.getElement();
    }

    private BinaryTreeNode<T> findRecursive(T targetElement, BinaryTreeNode<T> next) {
        // Caso base: nó é null (não encontrado neste ramo)
        if (next == null) {
            return null;
        }


        // Caso base: elemento encontrado
        if (next.getElement().equals(targetElement)) {
            return next;
        }

        // Procura na subárvore esquerda
        BinaryTreeNode<T> curr = this.findRecursive(targetElement, next.getLeft());

        // Se não encontrou à esquerda, procura à direita
        if (curr == null) {
            curr = this.findRecursive(targetElement, next.getRight());
        }

        return curr;
    }


    //Variações DFS

    /**
     * Quando curr é null, a condição if (curr != null) falha, logo
     * o metodo simplesmente termina (faz return implícito).
     * Ou seja, não faz nada e volta para quem o chamou, passo atrás callStack.
     * Lógica principal de toda recursão em diante.
     */
    private void inOrder(BinaryTreeNode<T> curr, UnorderedListADT<T> list) {
        if (curr != null) {

            inOrder(curr.getLeft(), list);

            list.addToRear(curr.getElement());

            inOrder(curr.getRight(), list);
        }
    }

    @Override
    public Iterator<T> iteratorInOrder() {
        UnorderedListADT<T> unorderedList = new UnorderedLinkedList<>();

        this.inOrder(this.root, unorderedList);

        return unorderedList.iterator();
    }

    private void preOrder(BinaryTreeNode<T> curr, UnorderedListADT<T> list) {
        if (curr != null) {

            list.addToRear(curr.getElement());

            preOrder(curr.getLeft(), list);
            preOrder(curr.getRight(), list);
        }
    }

    @Override
    public Iterator<T> iteratorPreOrder() {
        UnorderedListADT<T> unorderedList = new UnorderedLinkedList<>();

        this.preOrder(this.root, unorderedList);

        return unorderedList.iterator();
    }

    private void postOrder(BinaryTreeNode<T> curr, UnorderedListADT<T> list) {
        if (curr != null) {
            postOrder(curr.getLeft(), list);
            postOrder(curr.getRight(), list);

            list.addToRear(curr.getElement());
        }
    }

    @Override
    public Iterator<T> iteratorPostOrder() {
        UnorderedListADT<T> unorderedList = new UnorderedLinkedList<>();

        postOrder(this.root, unorderedList);

        return unorderedList.iterator();
    }

    //BFS

    /**
     * como árvore não tem ponteiros para os pais (normalmente), só para os filhos.
     * ou seja, não há caminho “de baixo para cima”.
     * então, não conseguimos começar pelas folhas naturalmente,
     * porque não há forma de chegar a elas sem antes passar pelos pais.
     */
    @Override
    public Iterator<T> iteratorLevelOrder() throws EmptyCollectionException {
        UnorderedListADT<T> unorderedList = new UnorderedLinkedList<>();
        QueueADT<BinaryTreeNode<T>> nodeQueue = new LinkedQueue<>();

        if (!isEmpty()) {
            nodeQueue.enqueue(this.root);

            while (!nodeQueue.isEmpty()) {
                BinaryTreeNode<T> curr = nodeQueue.dequeue();


                if (curr.getLeft() != null) {
                    nodeQueue.enqueue(curr.getLeft());
                }

                if (curr.getRight() != null) {
                    nodeQueue.enqueue(curr.getRight());
                }

                unorderedList.addToRear(curr.getElement());
            }
        }

        return unorderedList.iterator();
    }

    @Override
    public Iterator<T> iterator() {
        // by default, iterador da árvore retornará a travessia em-ordem
        return this.iteratorInOrder();
    }
}
