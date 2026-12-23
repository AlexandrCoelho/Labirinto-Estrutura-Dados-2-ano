package utilitiesImpl.lists;

import customexceptions.EmptyCollectionException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utilitiesImpl.adt.listas.ListADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.nodes.ListNode;

import static org.junit.jupiter.api.Assertions.*;

class UnorderedLinkedListTest {
    UnorderedListADT<Integer> inteiros = new UnorderedLinkedList<>();

    @BeforeEach
    void beforeAll() {

        inteiros.addToRear(1);
        inteiros.addToRear(2);
        inteiros.addToRear(3);
    }

    @Test
    void shouldHaveInteiros() {
        assertEquals(3, inteiros.size());
    }

    void shouldContainInteiro() throws EmptyCollectionException {
        assertEquals(2, inteiros.contains(2));
    }

    @Test
    void shouldClearLinkedList() {
        inteiros.clear();

        assertEquals(0,inteiros.size());
    }
}