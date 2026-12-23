package customexceptions;

/**
 * Exceção lançada quando uma estrutura de dados está vazia
 */
public class EmptyCollectionException extends Exception {
    /**
     * Cria uma nova exceção com a mensagem especificada.
     *
     * @param message a mensagem deve detalhar onde ocorreu a exceção
     */
    public EmptyCollectionException(String message) {
        super(message);
    }
}
