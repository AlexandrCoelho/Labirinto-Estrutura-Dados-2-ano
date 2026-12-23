package utilitiesImpl.binaryTree;

import customexceptions.EmptyCollectionException;
import customexceptions.NotFoundException;
import customexceptions.NullElementException;
import utilitiesImpl.binaryTree.adt.BinarySearchTreeADT;
import utilitiesImpl.nodes.BinaryTreeNode;

public class LinkedBinarySearchTree<T extends Comparable<? super T>> extends LinkedBinaryTree<T> implements BinarySearchTreeADT<T> {
    public LinkedBinarySearchTree() {
        super();
    }

    public LinkedBinarySearchTree(T element) {
        super(element);
    }

    @Override
    public void addElement(T element) throws NullElementException {
        if (element == null) {
            throw new NullElementException("Elemento nulo");
        }

        BinaryTreeNode<T> novoNode = new BinaryTreeNode<>(element);

        if (super.isEmpty()) {
            super.root = novoNode;

        } else {
            BinaryTreeNode<T> curr = super.root;
            boolean added = false;

            while (!added) {
                if (element.compareTo(curr.getElement()) < 0) {
                    if (curr.getLeft() == null) {
                        curr.setLeft(novoNode);
                        added = true;
                    } else {
                        curr = curr.getLeft();
                    }

                } else {
                    if (curr.getRight() == null) {
                        curr.setRight(novoNode);
                        added = true;

                    } else {
                        curr = curr.getRight();
                    }
                }
            }
        }

        super.size++;
    }

    public T removeElement(T targetElement) throws EmptyCollectionException, NotFoundException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Árvore vazia");
        }

        if (targetElement == null) {
            throw new IllegalArgumentException("Elemento não pode ser null");
        }

        T removed = null;

        if (targetElement.equals(root.getElement())) {
            removed = root.getElement();
            root = replacement(root);
            super.size--;

        } else {

            BinaryTreeNode<T> current = root;
            BinaryTreeNode<T> parent = root;

            boolean found = false;

            if ((targetElement).compareTo(root.getElement()) < 0) {
                current = root.getLeft();
            } else {
                current = root.getRight();
            }

            while (current != null && !found) {
                if (targetElement.equals(current.getElement())) {
                    found = true;
                    super.size--;
                    removed = current.getElement();

                    if (current == parent.getLeft()) {
                        parent.setLeft(replacement(current));
                    } else {
                        parent.setRight(replacement(current));
                    }

                } else {
                    parent = current;

                    if ((targetElement).compareTo(current.getElement()) < 0) {
                        current = current.getLeft();
                    } else {
                        current = current.getRight();
                    }
                }
            }

            if (!found) {
                throw new NotFoundException("Elemento não encontrado");
            }
        }

        return removed;
    }



    @Override
    public void removeAllOccurrences(T targetElement) throws EmptyCollectionException, NotFoundException {
        if (!contains(targetElement)) {
            throw new NotFoundException("Elemento não encontrado");
        }

        while (super.contains(targetElement)) {
            removeElement(targetElement);
        }
    }

    @Override
    public T removeMin() throws EmptyCollectionException {
        return removeElement(findMin());
    }

    @Override
    public T removeMax() throws EmptyCollectionException {
        return removeElement(findMax());
    }

    @Override
    public T findMin() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("");
        }

        BinaryTreeNode<T> curr = super.root;
        while (curr.getLeft() != null) {
            curr = curr.getLeft();
        }

        return curr.getElement();
    }

    @Override
    public T findMax() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("");
        }

        BinaryTreeNode<T> curr = super.root;

        while (curr.getRight() != null) {
            curr = curr.getRight();
        }

        return curr.getElement();
    }

    protected BinaryTreeNode<T> replacement(BinaryTreeNode<T> node) {
        BinaryTreeNode<T> replaced; // O nó que irá substituir 'node'

        // ---
        // CASO 1: O nó a remover ('node') é uma FOLHA (não tem filhos).
        // ---
        if (node.getLeft() == null && node.getRight() == null) {
            // O substituto é... nada. O pai de 'node' vai passar a apontar para null.
            replaced = null;

            // ---
            // CASO 2a: O nó a remover tem SÓ UM FILHO (à esquerda).
            // ---
        } else if (node.getLeft() != null && node.getRight() == null) {
            // O substituto é esse filho da esquerda.
            // O pai de 'node' vai "adotar" o seu neto da esquerda.
            replaced = node.getLeft();

            // ---
            // CASO 2b: O nó a remover tem SÓ UM FILHO (à direita).
            // ---
        } else if (node.getLeft() == null && node.getRight() != null) {
            // O substituto é esse filho da direita.
            replaced = node.getRight();

            // ---
            // CASO 3: O nó a remover tem DOIS FILHOS (é o caso complexo).
            // ---
        } else {
            // ESTRATÉGIA: Encontrar o "sucessor in-order" de 'node'.
            // Ou seja, o nó mais pequeno da sub-árvore DIREITA.
            // Este nó 'curr' é o que vai ser promovido para o lugar de 'node'.

            // 5. Começa 'curr' no início da sub-árvore direita.
            BinaryTreeNode<T> curr = node.getRight();
            // 'parent' guarda o pai de 'curr'
            BinaryTreeNode<T> parent = node;

            // 6. Procura o nó mais à esquerda na sub-árvore direita.
            while (curr.getLeft() != null) {
                parent = curr;
                curr = curr.getLeft();
            }

            // 7. 'curr' é agora o sucessor (o nó mais pequeno à direita de 'node').
            //    Temos de "promover" 'curr' para o lugar de 'node'.
            //    Isto tem dois sub-casos:

            // 7a. O sucessor ('curr') é o filho imediato à direita de 'node'.
            if (node.getRight() == curr) {
                // A 'curr' só precisa de adotar a sub-árvore esquerda de 'node'.
                // A sua própria sub-árvore direita (curr.getRight()) mantém-se.
                curr.setLeft(node.getLeft());

                // 7b. O sucessor ('curr') está "fundo" na sub-árvore (não é filho imediato).
            } else {
                // 7b.1. "Tapar o buraco": O pai de 'curr' ('parent') tem de
                //        adotar o filho DIREITO de 'curr'. (O filho esquerdo de 'curr' é
                //        garantidamente null por causa do 'while' loop).
                parent.setLeft(curr.getRight());

                // 7b.2. "Promover": 'curr' adota as *duas* sub-árvores de 'node'.
                curr.setRight(node.getRight());
                curr.setLeft(node.getLeft());
            }

            // 8. O nó que vai substituir 'node' é o sucessor 'curr'.
            replaced = curr;
        }

        // 9. Retorna o nó que foi preparado para a substituição.
        return replaced;
    }



}
