package proxy;

import java.util.Arrays;
import java.util.List;

public class Estagiario implements  IEstagiario{
    private String nome;
    private String formacao;
    private int id;
    private String cidade;

    public Estagiario(String nome, String formacao, int id, String cidade){
        this.nome = nome;
        this.formacao = formacao;
        this.id = id;
        this.cidade = cidade;
    }

    public Estagiario(int id){
        this.id = id;
        Estagiario objeto = BD.getEstagiario(id);
        this.nome = objeto.nome;
        this.formacao = objeto.formacao;
        this.cidade = objeto.cidade;
    }

    public int getId() {
        return id;
    }

    @Override
    public List<String> obterInfo() {
        return Arrays.asList(this.nome, this.cidade);
    }

    @Override
    public List<String> obterEspecialidade(Funcionario funcionario) {
        return Arrays.asList(this.nome, this.formacao);
    }
}
