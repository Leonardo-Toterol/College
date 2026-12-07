package Service;

import Model.Clube;
import java.util.ArrayList;

public class ClubeService {

    private ArrayList<Clube> clubes;

    private static final int MIN_CLUBES = 10;
    private static final int MAX_CLUBES = 40;

    public ClubeService() {
        clubes = new ArrayList<>();
    }

    // Cadastra um novo clube
    public void cadastrarClube(
            String nome,
            double valorAquisicao,
            double taxaMandoBase
    ) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome do clube não pode ser vazio."
            );
        }

        if (valorAquisicao <= 0 || taxaMandoBase <= 0) {
            throw new IllegalArgumentException(
                    "Os valores devem ser positivos."
            );
        }

        if (clubes.size() >= MAX_CLUBES) {
            throw new IllegalStateException(
                    "Limite de 40 clubes atingido."
            );
        }

        if (buscarClube(nome) != null) {
            throw new IllegalArgumentException(
                    "Já existe um clube com esse nome."
            );
        }

        Clube novoClube = new Clube(
                nome.trim(),
                valorAquisicao,
                taxaMandoBase
        );

        clubes.add(novoClube);
    }

    // Busca um clube pelo nome
    public Clube buscarClube(String nome) {

        if (nome == null) {
            return null;
        }

        for (Clube clube : clubes) {

            if (clube.getNome().equalsIgnoreCase(nome.trim())) {
                return clube;
            }
        }

        return null;
    }

    // Atualiza os dados de um clube
    public void atualizarClube(
            String nomeAtual,
            String novoNome,
            double novoValor,
            double novaTaxa
    ) {

        Clube clube = buscarClube(nomeAtual);

        if (clube == null) {
            throw new IllegalArgumentException(
                    "Clube não encontrado."
            );
        }

        if (novoNome == null || novoNome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome não pode ser vazio."
            );
        }

        if (novoValor <= 0 || novaTaxa <= 0) {
            throw new IllegalArgumentException(
                    "Os valores devem ser positivos."
            );
        }

        Clube outroClube = buscarClube(novoNome);

        if (outroClube != null && outroClube != clube) {
            throw new IllegalArgumentException(
                    "Já existe outro clube com esse nome."
            );
        }

        clube.setNome(novoNome.trim());
        clube.setValorAquisicao(novoValor);
        clube.setTaxaMandoBase(novaTaxa);
    }

    // Remove um clube pelo nome
    public void removerClube(String nome) {

        Clube clube = buscarClube(nome);

        if (clube == null) {
            throw new IllegalArgumentException(
                    "Clube não encontrado."
            );
        }

        if (clube.temProprietario()) {
            throw new IllegalStateException(
                    "Não é possível remover um clube que possui proprietário."
            );
        }

        clubes.remove(clube);
    }

    // Retorna uma cópia da lista de clubes
    public ArrayList<Clube> listarClubes() {
        return new ArrayList<>(clubes);
    }

    // Verifica se existem clubes suficientes para iniciar
    public boolean quantidadeMinimaAtingida() {
        return clubes.size() >= MIN_CLUBES;
    }

    public int getQuantidadeClubes() {
        return clubes.size();
    }
}

