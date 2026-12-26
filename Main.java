public class Main {
    static public void main(String args[]){
        ContaCorrente cc = new ContaCorrente("marcel");
        ContaPoupanca cp = new ContaPoupanca("ana");
        cp.depositar(100);
        cp.renderJuros(-0.5f);
        System.out.printf("saldo poupanca: %.2f\n",cp.getSaldo());
    }
}
