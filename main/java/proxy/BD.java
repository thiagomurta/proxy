package proxy;

import java.util.HashMap;
import java.util.Map;

public class BD {
    private static Map<Integer, Estagiario> estagiarios = new HashMap<>();

    public static Estagiario getEstagiario(Integer id){
        return estagiarios.get(id);
    }

    public static void addEstagiario(Estagiario estagiario){
        estagiarios.put(estagiario.getId(), estagiario);
    }
}
