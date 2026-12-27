import java.util.*;

public class Main {

    static public Conta validacaoID(Banco b,Scanner scanner){
        int id=(int)lerNumero(scanner,"ID da conta: ","inteiro");
        return b.buscarConta(id);
    }

    static public float lerNumero(Scanner scanner,String msg,String tipo){
        while(true){
            System.out.print(msg);
            String entrada=scanner.nextLine().trim().replace(",",".");
            try{
                return Float.parseFloat(entrada);
            }
            catch(NumberFormatException e){
                System.out.printf("Entrada deve ser um %s.\n",tipo);
            }
        }
    }

    static public void main(String args[]){
        Banco b = new Banco();
        Scanner scanner=new Scanner(System.in);
        String menu="\n1 - Abrir Conta\n2 - Depositar\n3 - Sacar\n4 - Transferir\n5 - Consultar conta\n0 - Sair\nDigite sua opção: ";
        boolean x=true;
        Conta conta=null;
        float valor;
        //int op=0;

        while(x){
            int op=(int)lerNumero(scanner,menu,"inteiro");
                //cases 2-5 necessitam do requerimento do ID e verificação se existe conta
            if ((op>1 && op<6) ){
                conta=validacaoID(b,scanner);
                if (conta==null){
                    System.out.println("\nConta não encontrada.");
                    continue;
                }
            }
            switch(op){
                case 1:
                    int tipo=(int)lerNumero(scanner,"Tipo da conta (1 - Corrente, 2 - Poupança): ","inteiro");
                    while(tipo!=1 && tipo!=2){
                        System.out.println("Opção inválida");
                        tipo=(int)lerNumero(scanner,"Tipo da conta (1 - Corrente, 2 - Poupança): ","inteiro");
                    }
                    System.out.print("Nome do titular: ");
                    String titular=scanner.nextLine();
                    if (tipo==1)
                        conta=new ContaCorrente(titular);
                    else
                        conta=new ContaPoupanca(titular);
                    //add endereço do objeto criado na heap ao ArrayList
                    b.addConta(conta);
                    System.out.printf("\nConta número %d criada com sucesso, %s!\n",conta.getId(),conta.getTitular());
                    break;
                case 2:
                    valor=lerNumero(scanner,"Valor a ser depositado: ","float"); 
                    if(conta.depositar(valor))
                        System.out.printf("\n%.2f reais depositados com sucesso, %s!\n",valor,conta.getTitular());
                    else 
                        System.out.println("\nNão foi possível realizar o depósito.");                    
                    break;
                case 3:
                    valor=lerNumero(scanner,"Valor a ser sacado: ","float");
                    if (conta.sacar(valor))
                        System.out.printf("\n%.2f reais sacados com sucesso, %s!\n",valor,conta.getTitular());
                    else 
                        System.out.println("\nNão foi possível realizar o saque.");
                    break;
                case 4:
                    int destino=(int)lerNumero(scanner,"ID de destino: ","inteiro");
                    valor=lerNumero(scanner,"Valor a ser transferido: ","float");
                    if(b.transferir(conta.getId(),destino,valor))
                        System.out.printf("\nTransferência de %.2f reais realizada para %s com sucesso, %s!\n",valor,b.buscarConta(destino).getTitular(),conta.getTitular());
                    else 
                        System.out.println("\nNão foi possível realizar a transferência.");
                    break;
                case 5:
                    System.out.println("\n"+conta);
                    break;
                case 0:
                    x=false;
                    System.out.println("\nFim do programa.");
                    continue;
                default:
                    System.out.println("\nOpção deve estar entre 0 e 5");
            }
        }
        scanner.close();
    }
}
