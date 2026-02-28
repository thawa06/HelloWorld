import java.util.Scanner;

public class PermissaoDirigir {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        
    
        System.out.println("Digite a sua idade: ");
        int idade = entrada.nextInt();

        if (idade > 17) {
            System.out.println("Já pode dirigir");

        }else{
            System.out.println("Peça carona ou vá de ônibus");
        }

    
    }
}
