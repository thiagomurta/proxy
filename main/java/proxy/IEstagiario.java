package proxy;

import java.util.List;

public interface IEstagiario {
    List<String> obterInfo();
    List<String> obterEspecialidade(Funcionario funcionario);
}
