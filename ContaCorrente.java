class ContaCorrente extends Conta{
    private int limite;

    public ContaCorrente(String titular,float saldo){
        //chama construtor da super
        super(titular,saldo);
        limite=500;
    }

    public ContaCorrente(String titular){
        this(titular,0);
    }

    @Override
    public int getLimite(){
        return limite;
    }
}