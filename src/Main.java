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


        System.out.println("\nDados iniciais do cliente: ");
        System.out.println("\nNome:  " + nome);
        System.out.println("Tipo de conta:  Corrente");
        System.out.println("Saldo inicial:  " + saldo);

        while(operacoes!=4){

            System.out.println("\nOperações");
            System.out.println("\n1 - Consultar saldo");
            System.out.println("2 - Receber valores");
            System.out.println("3 - Tranferir valores");
            System.out.println("4 - Sair");

            System.out.println("\nDigite a opção");
            operacoes = scanner.nextInt();

            if(operacoes <= 4) {
                switch (operacoes) {
                    case 1:
                        System.out.println("\nSaldo atual: R$ " + saldo);
                        break;
                    case 2:
                        System.out.println("Informe o valor que quer receber: ");
                        double receber = scanner.nextDouble();
                        saldo += receber;
                        System.out.println("\nSaldo atualizado: R$ " + saldo);
                        break;

                    case 3:
                        System.out.println("Informe o valor que deseja transferir: ");
                        double transferir = scanner.nextDouble();
                        if (transferir > saldo) {
                            System.out.println("\nNão a saldo o suficiente para fazer a trasnferencia!");
                        } else {
                            saldo -= transferir;

                            System.out.println("\nSaldo atualizado R$ " + saldo);
                        }

                        break;
                    case 4:
                        break;

                }
            } else {
                System.out.println("\nOpção invalida!");
            }




        }


    }
}