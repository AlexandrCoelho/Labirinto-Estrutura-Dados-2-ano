package utilitiesImpl.binaryTree;

import customexceptions.EmptyCollectionException;
import customexceptions.NotFoundException;
import customexceptions.NullElementException;
import utilitiesImpl.nodes.BinaryTreeNode;

/**
 * Implementação de uma AVL Tree (Árvore Binária de Busca Auto-Balanceada).
 * Mantém o balance factor de cada nó entre -1, 0, e +1 através de rotações.
 */
public class AVLTree<T extends Comparable<? super T>> extends LinkedBinarySearchTree<T> {

    @Override
    public void addElement(T element) throws NullElementException {
        if (element == null) {
            throw new NullElementException("Elemento não pode ser null");
        }

        super.root = addRecursive(root, element);
        super.size++;
    }

    /**
     * Adiciona elemento recursivamente e rebalancea a árvore durante o
     * backtracking.
     */
    private BinaryTreeNode<T> addRecursive(BinaryTreeNode<T> node, T element) {
        if (node == null) {
            return new BinaryTreeNode<>(element);
        }

        if (element.compareTo(node.getElement()) < 0) {
            node.setLeft(addRecursive(node.getLeft(), element));

        } else if (element.compareTo(node.getElement()) > 0) {
            node.setRight(addRecursive(node.getRight(), element));

        } else {
            node.setRight(addRecursive(node.getRight(), element));
        }

        return rebalance(node);
    }

    @Override
    public T removeElement(T targetElement) throws EmptyCollectionException, NotFoundException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Árvore vazia");
        }

        if (targetElement == null) {
            throw new IllegalArgumentException("Elemento não pode ser null");
        }

        if (!contains(targetElement)) {
            throw new NotFoundException("Elemento não encontrado");
        }

        T removed = find(targetElement);
        root = removeRecursive(root, targetElement);

        size--;

        return removed;
    }

    /**
     * Remove elemento recursivamente e rebalancea durante o backtracking.
     */
    private BinaryTreeNode<T> removeRecursive(BinaryTreeNode<T> node, T element) {
        if (node == null) {
            return null;
        }

        // Navegação BST
        if (element.compareTo(node.getElement()) < 0) {
            node.setLeft(removeRecursive(node.getLeft(), element));

        } else if (element.compareTo(node.getElement()) > 0) {
            node.setRight(removeRecursive(node.getRight(), element));

        } else {
            // Nó encontrado: aplicar replacement
            node = replacement(node);
        }

        // Rebalancear após remoção
        if (node != null) {
            node = rebalance(node);
        }

        return node;
    }

    /**
     * Rebalanceia um nó verificando o balance factor e aplicando rotações
     * necessárias.
     */
    private BinaryTreeNode<T> rebalance(BinaryTreeNode<T> node) {
    int balance = getBalance(node);

    if (balance > 1 && getBalance(node.getLeft()) >= 0) {
        return rotateRight(node);
    }
    //Caso especial em que node nao segue o desiquilibrio da arvore neste caso p esquerda
        if (balance > 1 && getBalance(node.getLeft()) < 0) {
            node.setLeft(rotateLeft(node.getLeft()));

            return rotateRight(node);
        }

        if (balance < -1 && getBalance(node.getRight()) <= 0) {
            return rotateLeft(node);
        }

        //Caso especial em que node nao segue o desiquilibrio da arvore neste caso p/direita
        if (balance < -1 && getBalance(node.getRight()) > 0) {
            node.setRight(rotateRight(node.getRight()));

            return rotateLeft(node);
        }

        return node;
    }

    /**
     * Rotação à direita (usada em casos LL).
     */
    private BinaryTreeNode<T> rotateRight(BinaryTreeNode<T> y) {
        BinaryTreeNode<T> x = y.getLeft();
        BinaryTreeNode<T> T2 = x.getRight();

        // Executar rotação
        x.setRight(y);
        y.setLeft(T2);

        return x; // Nova raiz da subárvore
    }

    /**
     * Rotação à esquerda (usada em casos RR).
     */
    private BinaryTreeNode<T> rotateLeft(BinaryTreeNode<T> x) {
        BinaryTreeNode<T> y = x.getRight();
        BinaryTreeNode<T> T2 = y.getLeft();

        // Executar rotação
        y.setLeft(x);
        x.setRight(T2);

        return y; // Nova raiz da subárvore
    }

    /**
     * Calcula o balance factor de um nó.
     * Balance = altura(esquerda) - altura(direita)
     */
    private int getBalance(BinaryTreeNode<T> node) {
        if (node == null) {
            return 0;
        }

        return height(node.getLeft()) - height(node.getRight());
    }

    /**
     * Calcula a altura de um nó.
     */
    private int height(BinaryTreeNode<T> node) {
        if (node == null) {
            return 0;
        }

        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }

    /**
     * Retorna a altura da árvore (método público).
     */
    public int getHeight() {
        return height(root);
    }
}
