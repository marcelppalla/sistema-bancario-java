import java.util.*;

public class Banco {
    ArrayList<Conta> contas = new ArrayList<>();

    public void addConta(Conta conta){
        contas.add(conta);
    }

    public boolean buscarConta(int id){
        if((id-1)<=contas.size()){
            contas.get(id-1).toString();
            return true;
        }
        return false;
    }
}
