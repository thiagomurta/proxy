package proxy;

public class Funcionario {
    private String nome;
    private boolean supervisor;

    public Funcionario(String nome, boolean supervisor){
        this.nome = nome;
        this.supervisor = supervisor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isSupervisor() {
        return supervisor;
    }

    public void setSupervisor(boolean supervisor) {
        this.supervisor = supervisor;
    }
}
