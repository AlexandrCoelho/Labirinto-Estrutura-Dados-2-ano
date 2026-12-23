package domain.enigma;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;
import utilitiesImpl.queues.CircularArrayQueue;

import java.util.Iterator;

/**
 * Manages the collection and distribution of {@link EnigmaChallenge} objects.
 */
public class EnigmaManager {

    private UnorderedListADT<EnigmaChallenge> enigmas;
    private QueueADT<EnigmaChallenge> randomQueue;

    /**
     * Constructs a new EnigmaManager.
     * Initializes the storage structures but does not populate the random queue
     * until initialize or resetAndShuffle is called.
     */
    public EnigmaManager() {
        this.enigmas = new ArrayUnorderedList<>();
        this.randomQueue = new CircularArrayQueue<>();
    }

    /**
     * Adds a new enigma to the manager's master list.
     *
     * @param challenge The {@link EnigmaChallenge} to be added.
     * @throws IllegalArgumentException If the provided challenge is {@code null}.
     */
    public void add(EnigmaChallenge challenge) {
        if (challenge == null) {
            throw new IllegalArgumentException("EnigmaChallenge cant be null.");
        }

        this.enigmas.addToRear(challenge);
    }

    /**
     * Retrieves the next available enigma from the randomized queue.
     *
     * @return A {@link EnigmaChallenge} object. Null if the master list of enigmas is completely empty.
     * @throws EmptyCollectionException If an error occurs while accessing the queue operations.
     */
    public EnigmaChallenge getNextEnigma() throws EmptyCollectionException {
        if (enigmas.isEmpty()) {
            return null;
        }

        if (randomQueue.isEmpty()) {
            this.resetAndShuffle();
        }

        return randomQueue.dequeue();
    }

    /**
     * Resets the random queue and refills it with the enigmas in a random order.
     *  * Resets the internal random queue of enigmas and refills it using
     *  * a uniformly random permutation generated through the
     *  Fisher–Yates shuffle (also known as the Knuth shuffle).
     *
     */
    public void resetAndShuffle() {

        EnigmaChallenge[] tmp = new EnigmaChallenge[this.enigmas.size()];
        Iterator<EnigmaChallenge> iterator = this.enigmas.iterator();

        for (int i = 0; i < this.enigmas.size(); i++) {
            tmp[i] = iterator.next();
        }

        for (int i = enigmas.size() - 1; i > 0; i--) {
            int randomIndex = (int) (Math.random() * (i + 1));

            EnigmaChallenge tmpEnigma = tmp[i];
            tmp[i] = tmp[randomIndex];
            tmp[randomIndex] = tmpEnigma;
        }

        this.randomQueue = new CircularArrayQueue<>(enigmas.size());

        for (int i = 0; i < tmp.length; i++) {
            this.randomQueue.enqueue(tmp[i]);
        }
    }

    /**
     * Returns the total number of enigmas managed by this class.
     *
     * @return The size of the master list.
     */
    public int size() {
        return this.enigmas.size();
    }
}