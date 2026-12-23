package utilitiesImpl.binaryTree;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;
import utilitiesImpl.binaryTree.adt.BinaryTreeADT;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayBinaryTree<T extends Comparable<T>> implements BinaryTreeADT<T> {
    private final int DEF_CAPACITY = 10;
    private final int EXPANSION_FACTOR = 2;

    protected T[] tree;
    protected int size;

    @SuppressWarnings("unchecked")
    public ArrayBinaryTree() {
        this.tree = (T[]) new Comparable[DEF_CAPACITY];
        this.size = 0;
    }

    @Override
    public T getRoot() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Vaiza");
        }

        return this.tree[0];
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
        return this.find(targetElement) != null;
    }

    @Override
    public T find(T targetElement) {
        if (targetElement == null) {
            throw new NoSuchElementException();
        }

        for (int i = 0; i < this.size; i++) {
            if (targetElement.equals(tree[i])) {

                return tree[i];
            }
        }

        return null;
    }

    /**
     * mesma logica só adaptar os indices
     * ver desenho para entender + simples
     */
    private void inorder(int curr, UnorderedListADT<T> list) {
        if (curr < this.size()) {
            // Esquerda é (2 * curr + 1)
            inorder(curr * 2 + 1, list);

            list.addToRear(tree[curr]);

            // Direita (2 * curr +2)
            inorder(curr * 2 + 2, list);
        }
    }

    @Override
    public Iterator<T> iteratorInOrder() {
        UnorderedListADT<T> unorderedList = new ArrayUnorderedList<>();

        this.inorder(0, unorderedList);

        return unorderedList.iterator();
    }

    private void preOrder(int curr, UnorderedListADT<T> list) {
        if (curr < this.size()) {

            list.addToRear(tree[curr]);

            preOrder(curr * 2 + 1, list);
            preOrder(curr * 2 + 2, list);
        }
    }

    @Override
    public Iterator<T> iteratorPreOrder() {
        UnorderedListADT<T> unorderedList = new ArrayUnorderedList<>();

        this.preOrder(0, unorderedList);

        return unorderedList.iterator();
    }

    /**
     * Stacka a esquerda e direita para garantir que é sempre a folha no topo
     * adiciona conforme
     */
    private void postOrder(int curr, UnorderedListADT<T> list) {
        if (curr < this.size()) {
            inorder(curr * 2 + 1, list);
            inorder(curr * 2 + 2, list);

            list.addToRear(tree[curr]);
        }
    }

    @Override
    public Iterator<T> iteratorPostOrder() {
        UnorderedListADT<T> unorderedList = new ArrayUnorderedList<>();

        this.postOrder(0, unorderedList);

        return unorderedList.iterator();
    }

    @Override
    public Iterator<T> iteratorLevelOrder() throws EmptyCollectionException {
        UnorderedListADT<T> listADT = new ArrayUnorderedList<>();

        if (isEmpty()) {
            throw new EmptyCollectionException("Árvore vazia");
        }
        /**
         * sendo n = size()
         * a ordem dos índices 0 ... n - 1
         * então basta percorrer o array até n.
         */
        for (int i = 0; i < this.size(); i++) {
            listADT.addToRear(tree[i]);
        }

        return listADT.iterator();
    }

    @Override
    public Iterator<T> iterator() {
        return iteratorInOrder();
    }

}
