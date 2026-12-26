public abstract class Conta{
    static private int nextId=1;

    private int id;
    private String titular;
    private float saldo;

    public Conta(String titular,int saldo){
        this.titular=titular;
        if (saldo>0)
            this.saldo=saldo;
        id=nextId++;
    }

    public Conta(String titular){
        //chama o 1º construtor
        this(titular,0);
    }

    public String getTitular(){
        return titular;
    }

    public void setSaldo(float valor){
        saldo=valor;
    }

    public float getSaldo(){
        return saldo;
    }

    public int getId(){
        return id;
    }

    public int getLimite(){
        return 0;
    }

    @Override
    public String toString(){
        return "ID: "+id+"\nTitular: "+titular+"\nSaldo: "+saldo;
    }

    public boolean valorValido(float valor){
        if (valor<=0){
            System.err.println("Valor negativo inválido!");
            return false;
        }
        return true;
    }

    public boolean depositar(int valor){
        if (valorValido(valor)){
            saldo+=valor;
            System.out.println("Depósito realizado!");
            return true;
        }
        return false;
    }

    public boolean sacar(int valor){
        if (valorValido(valor)){
            if (valor>saldo+getLimite())
                System.err.println("Saldo insuficiente!");
            else {
                saldo-=valor;
                System.out.println("Saque realizado!");
                return true;
            }
        }
        return false;
    }
}