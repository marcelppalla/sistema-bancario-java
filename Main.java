//import java.util.function.*;
import java.util.*;

public class Main {

    static public Conta validacaoID(Banco b,Scanner scanner){
        System.out.print("ID da conta: ");
        int id=scanner.nextInt();
        Conta c = b.buscarConta(id);
        return c;
    }

    //implementar método que aproveita mesmo parecido molde entre depositar, sacar e trasnferir
    // static public void movimentar(Conta conta,Scanner scanner,String acao,String acaoPassadoPlural,BiConsumer<Conta,Float> operacao){
    //     if(conta!=null){    
    //         System.out.printf("Informe o valor a ser %s: ",acao);
    //         float valor=scanner.nextFloat();
    //         operacao.accept(conta,valor);
    //         System.out.printf("%.2f reais %s com sucesso!\n",valor,acaoPassadoPlural);
    //     }
    // }

    static public void main(String args[]){
        Banco b = new Banco();
        Scanner scanner=new Scanner(System.in);
        String menu="\n1 - Abrir Conta\n2 - Depositar\n3 - Sacar\n4 - Transferir\n5 - Consultar conta\n0 - Sair\n";
        boolean x=true;
        Conta conta=null;

        while(x){
            System.out.println(menu);
            System.out.print("Digite sua opção: ");
            int op=scanner.nextInt();
            //cases 2-5 necessitam do requerimento do ID e verificação se existe conta
            if ((op>1 && op<6) ){
                conta=validacaoID(b,scanner);            
            }
            switch(op){
                case 1:
                    System.out.print("Tipo da conta (1 - Corrente, 2 - Poupança): ");
                    int n=scanner.nextInt();
                    while(n!=1 && n!=2){
                        System.out.println("Opção inválida");
                        System.out.print("Tipo da conta (1 - Corrente, 2 - Poupança): ");
                        n=scanner.nextInt();
                    }
                    //retirar o \n sobrando do .nextInt()
                    scanner.nextLine();
                    System.out.print("Nome do titular: ");
                    String titular=scanner.nextLine();
                    if (n==1)
                        conta=new ContaCorrente(titular);
                    else
                        conta=new ContaPoupanca(titular);
                    //add endereço do objeto criado na heap ao ArrayList
                    b.addConta(conta);
                    System.out.printf("Conta número %d criada com sucesso!\n",conta.getId());
                    break;
                case 2:
                    if (conta!=null){
                        System.out.print("Valor a ser depositado: ");
                        float valor=scanner.nextFloat();
                        if(conta.depositar(valor))
                            System.out.printf("%.2f reais depositados com sucesso!\n",valor);
                    }
                    else
                        System.out.printf("Conta não encontrada.");
                    break;
                case 3:
                    if(conta!=null){    
                        System.out.print("Valor a ser sacado: ");
                        float valor=scanner.nextFloat();
                        if (conta.sacar(valor))
                            System.out.printf("%.2f reais sacados com sucesso!\n",valor);
                    }
                    else
                        System.out.println("Conta não encontrada.");
                    break;
                case 4:
                    if (conta!=null){
                        System.out.print("ID de destino: ");
                        int destino=scanner.nextInt();
                        System.out.print("Valor a ser transferido: ");
                        float valor=scanner.nextFloat();
                        if(b.transferir(conta.getId(),destino,valor))
                            System.out.printf("Transferência de %.2f reais realizada para %s com sucesso!\n",valor,b.buscarConta(destino).getTitular());
                        else System.out.println("Não foi posssível realizar a trasnferência.");
                    }
                     else
                        System.out.println("Conta não encontrada.");
                    break;
                case 5:
                    if (conta!=null)
                        System.out.println(conta);
                    else
                        System.out.println("Conta não encontrada.");
                    break;
                case 0:
                    x=false;
                    System.out.println("Fim do programa.");
                    continue;
                default:
                    System.out.println("Opção inválida");
            }
        }
        scanner.close();
    }
}

