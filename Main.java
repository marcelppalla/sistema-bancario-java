public class Main {
    static public void main(String args[]){
    ContaCorrente cc = new ContaCorrente("marcel");
        ContaPoupanca cp = new ContaPoupanca("ana");
        cp.depositar(100);
        cp.renderJuros(-0.5f);
        System.out.printf("saldo cc: %.2f\n",cc.getSaldo());

        Banco b = new Banco();
        b.addConta(cc);
        b.addConta(cp);
        b.buscarConta(0);
        b.transferir(0,9,100);
        System.out.printf("saldo cc: %.2f\n",cc.getSaldo());
    }
}

