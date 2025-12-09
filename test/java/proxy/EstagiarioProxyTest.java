package proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class EstagiarioProxyTest {

    @BeforeEach
    void setUp(){
        BD.addEstagiario(new Estagiario("Thiago", "Engenheiro de Software", 123, "Coronel Murta"));
        BD.addEstagiario(new Estagiario("Maria", "Analista de Dados", 456, "Juiz de Fora"));
    }

    @Test
    void deveRetornarInfo(){
        EstagiarioProxy estagiario = new EstagiarioProxy(123);

        assertEquals(Arrays.asList("Thiago", "Coronel Murta"), estagiario.obterInfo());
    }

    @Test
    void deveRetornarErroFuncionarioNaoAutorizado(){
        try{
            Funcionario funcionario = new Funcionario("Ana", false);
            EstagiarioProxy estagiario = new EstagiarioProxy(123);

            estagiario.obterEspecialidade(funcionario);
            fail();
        }catch (IllegalArgumentException e){
            assertEquals("Funcionário não autorizado.", e.getMessage());
        }
    }

    @Test
    void deveRetornarEspecialidades(){
        Funcionario funcionario = new Funcionario("Ana", true);
        EstagiarioProxy estagiario = new EstagiarioProxy(123);

        assertEquals(Arrays.asList("Thiago", "Engenheiro de Software"), estagiario.obterEspecialidade(funcionario));
    }

}