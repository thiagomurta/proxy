package proxy;

import java.util.List;

public class EstagiarioProxy implements IEstagiario{

    private Estagiario estagiario;

    private Integer id;

    public EstagiarioProxy(Integer id){
        this.id = id;
    }

    @Override
    public List<String> obterInfo() {
        if(this.estagiario == null){
            this.estagiario = new Estagiario(this.id);
        }
        return this.estagiario.obterInfo();
    }

    @Override
    public List<String> obterEspecialidade(Funcionario funcionario) {
        if(!funcionario.isSupervisor()){
            throw new IllegalArgumentException("Funcionário não autorizado.");
        }
        if(this.estagiario == null){
            this.estagiario = new Estagiario(this.id);
        }
        return this.estagiario.obterEspecialidade(funcionario);
    }
}
