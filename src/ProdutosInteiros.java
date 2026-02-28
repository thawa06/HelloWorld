import java.util.Scanner;

public class ProdutosInteiros {
public static void main(String[] args) {
    Scanner leia = new Scanner(System.in);

    int n1, n2, n3, multi;

    System.out.print("Bem vindo a calculadora do Thawã!!");

    System.out.println("\nDigite o primeiro numero");
    n1 = leia.nextInt();
    System.out.println("\nDigite o primeiro numero");
    n2 = leia.nextInt();
    System.out.println("\nDigite o primeiro numero");
    n3 = leia.nextInt();

    multi = (n1*n2*n3);

    System.out.print("\nA multiplicação desses numeros é " + multi);
   


}
}
