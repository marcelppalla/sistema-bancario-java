import java.util.*;

public class Banco {
    private ArrayList<Conta> contas = new ArrayList<>();

    public void addConta(Conta conta){
        contas.add(conta);
    }

    public Conta buscarConta(int id){
        for (Conta conta:contas){
            if (conta.getId()==id)
                return conta;
        }
        return null;
    }

    public boolean transferir(int origem,int destino,float valor){
        if (origem!=destino){
            Conta contaOrigem=buscarConta(origem);
            Conta contaDestino=buscarConta(destino);
            if ((contaOrigem!=null)  && (contaDestino!=null))
                if(contaOrigem.sacar(valor)){
                    contaDestino.depositar(valor);
                    System.out.printf("Transferência de %.2f reais realizada para %s com sucesso!\n",valor,contaDestino.getTitular());
                    return true;
                }
            }
        return false;
    }
}
