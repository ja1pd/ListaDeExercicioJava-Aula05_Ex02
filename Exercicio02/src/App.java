//Nome: João Pedro Bastos Neves
// Matrícula: 1261948367
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);

        double A;
        double B;
        double C;

        System.out.print("Digite o lado A: ");
        A = entrada.nextDouble();

        System.out.print("Digite o lado B: ");
        B = entrada.nextDouble();
        
        System.out.print("Digite o lado C: ");
        C = entrada.nextDouble();

        if (A == B && B == C) {
            System.out.print("O Trinângulo é Equilátero!");
        } else if (A == B || A == C || B == C) {
            System.out.print("O Trinângulo é Isósceles!");
        } else {
            System.out.print("O Trinângulo é Escaleno!");
        }

        entrada.close();
    }
}
