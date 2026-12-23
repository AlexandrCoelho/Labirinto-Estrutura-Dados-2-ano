package dataio.importer;

public interface IDataFiles {
    /**
     * Lê o ficheiro na fonte especificada (disco, rede, etc)
     * e devolve o conteúdo bruto em String.
     *
     * @param caminho Caminho ou URL do ficheiro
     * @return Conteúdo completo do ficheiro
     */
    String getData(String caminho);
}
