import java.util.*;

public class Main {
    static public void main(String args[]){
        Banco b = new Banco();
        Scanner scanner=new Scanner(System.in);
        String menu="\n1 - Abrir Conta\n2 - Depositar\n3 - Sacar\n4 - Transferir\n5 - Consultar conta\n0 - Sair\n";
        boolean x=true;

        while(x){
            System.out.println(menu);
            System.out.print("Digite sua opção: ");
            int op=scanner.nextInt();
            switch(op){
                case 1:
                    Conta conta;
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
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    System.out.print("Informe o ID da conta: ");
                    int id=scanner.nextInt();
                    System.out.println();
                    Conta c=b.buscarConta(id);
                    if (c!=null){
                       System.out.println(c); 
                    }
                    else 
                        System.out.println("Conta não encontrada.");
                    break;
                case 0:
                    x=false;
                    continue;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }
}

