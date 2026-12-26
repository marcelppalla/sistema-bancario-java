class ContaPoupanca extends Conta{

    public ContaPoupanca(String titular,int saldo){
        super(titular,saldo);
    }

    public ContaPoupanca(String titular){
        this(titular,0);
    }

    public void renderJuros(float taxa){
        if (valorValido(taxa)){
            float saldo=(float)getSaldo();
            saldo*=1+(taxa/100);
            setSaldo(saldo);
        }
    }
}