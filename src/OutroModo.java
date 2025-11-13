import java.util.Scanner;

public class OutroModo {
    public static void main(String[] args) {
        String nome = "Clark Kent";
        String tipoConta = "Corrente";
        double saldo = 1599.99;
        int opcao = 0;

        System.out.println("****************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo conta: " + tipoConta);
        System.out.println("Saldo atual: R$ " + saldo);
        System.out.println("\n****************************");

        String menu = """
                \n**Digite sua opção**
                1 - Consultar saldo
                2 - Transferir valores
                3 - Receber valor
                4 - Sair
                """;

        Scanner scanner = new Scanner(System.in);

        while(opcao != 4){
            System.out.println(menu);
            opcao = scanner.nextInt();

            if(opcao == 1){
                System.out.println("O saldo atualizado é: " + saldo);
            } else if(opcao == 2){
                System.out.println("Qual o valor que deseja transferir: ");
                double valor = scanner.nextDouble();
                if(valor > saldo){
                    System.out.println("\nNão a saldo para realizar a transferencia!");
                } else{
                    saldo -= valor;
                    System.out.println("\nSaldo atualizado: R$" + saldo);
                }
            } else if (opcao == 3){
                System.out.println("Valor recebido: ");
                double valor = scanner.nextDouble();
                saldo += valor;
                System.out.println("\nSaldo atualizado: R$" + saldo);
            } else if(opcao != 4) {
                System.out.println("Opção invalida!");
            }

        }

    }
}
