// Esta exceção é usada para sinalizar falhas na comunicação ou processamento da API
public class ConversaoException extends RuntimeException {
    public ConversaoException(String mensagem) {
        super(mensagem);
    }

    public ConversaoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}