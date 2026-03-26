import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double altura, pesoIdeal;
        char sexo;

        System.out.print("Digite a altura (ex: 1.75): ");
        altura = scanner.nextDouble();

        System.out.print("Digite o sexo (M/F): ");
        sexo = scanner.next().toUpperCase().charAt(0);

        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura) - 58;
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura) - 44.7;
        } else {
            System.out.println("Sexo inválido!");
            scanner.close();
            return;
        }

        System.out.println("Peso ideal: " + pesoIdeal + " kg");

        scanner.close();
    }
}