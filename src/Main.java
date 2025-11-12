import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int operacoes = 1;

        System.out.println("Digite o seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Digite o seu saldo: ");
        double saldo = scanner.nextDouble();


        System.out.println("Dados iniciais do cliente: ");
        System.out.println(" ");
        System.out.println("Nome:  " + nome);
        System.out.println("Tipo de conta:  Corrente");
        System.out.println("Saldo inicial:  " + saldo);

        while(operacoes!=4){

            System.out.println("Operações");
            System.out.println(" ");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Receber valor");
            System.out.println("3 - Tranferir valor");
            System.out.println("4 - Sair");

            System.out.println(" ");
            System.out.println("Digite a opção");
            operacoes = scanner.nextInt();
            System.out.println(" ");

            if(operacoes <= 4) {
                switch (operacoes) {
                    case 1:
                        System.out.println("Saldo atual: R$ " + saldo);
                        System.out.println(" ");
                        break;
                    case 2:
                        System.out.println("Informe o valor que quer receber: ");
                        double receber = scanner.nextDouble();
                        saldo += receber;
                        System.out.println("Saldo atualizado: R$ " + saldo);
                        System.out.println(" ");
                        break;

                    case 3:
                        System.out.println("Informe o valor que deseja transferir: ");
                        double transferir = scanner.nextDouble();
                        if (transferir > saldo) {
                            System.out.println("Não a saldo o sulficiente para fazer a trasnferencia");
                            System.out.println(" ");
                        } else {
                            saldo -= transferir;

                            System.out.println("Saldo atualizado R$ " + saldo);
                            System.out.println(" ");
                        }

                        break;
                    case 4:
                        break;

                }
            } else {
                System.out.println("Opção invalida");
                System.out.println(" ");
            }




        }


    }
}