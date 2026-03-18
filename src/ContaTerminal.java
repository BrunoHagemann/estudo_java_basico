import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int Numero;
        String Agencia,NomeCliente;
        float Saldo;

        System.out.println("Por favor , digite o Numero da conta");
        Numero = scanner.nextInt();

        System.out.println("Por favor , digite a Agencia");
        Agencia = scanner.next();

        scanner.nextLine();
        System.out.println("Por favor , digite o Nome do Cliente");
        NomeCliente = scanner.nextLine();

        System.out.println("Por favor , digite o Slado(ex: 100,30)");
        Saldo =scanner.nextFloat();

        System.out.printf("Olá %s obrigado por cirar uma conta em nosso banco , sua agencia é %s ," +
                " conta %d e o seu saldo %.2f já está disponivel para saque.",
                NomeCliente , Agencia , Numero , Saldo);

        scanner.close();
    }
}