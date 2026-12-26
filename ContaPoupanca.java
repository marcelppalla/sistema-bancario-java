class ContaPoupanca extends Conta{

    public ContaPoupanca(String titular,float saldo){
        super(titular,saldo);
    }

    public ContaPoupanca(String titular){
        this(titular,0);
    }

    public void renderJuros(float taxa){
        float juros=getSaldo()*taxa/100;
        depositar(juros);
    }
}