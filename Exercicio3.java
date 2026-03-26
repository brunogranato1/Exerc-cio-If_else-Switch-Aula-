import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int valor1, valor2, diferenca;

        System.out.print("Digite o primeiro valor inteiro: ");
        valor1 = scanner.nextInt();

        System.out.print("Digite o segundo valor inteiro: ");
        valor2 = scanner.nextInt();

        if (valor1 == valor2) {
            System.out.println("Números iguais");
        } else {
            if (valor1 > valor2) {
                diferenca = valor1 - valor2;
            } else {
                diferenca = valor2 - valor1;
            }

            System.out.println("Diferença do maior pelo menor: " + diferenca);
        }

        scanner.close();
    }
}