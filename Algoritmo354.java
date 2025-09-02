import java.util.Scanner;

public class Algoritmo354 {
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in); 
        int L;
        int[] num = new int[15];

        for (L = 0; L <= 14; L ++){
            System.out.println("Digite " + (L + 1) + " número: ");
            num[L] = leitura.nextInt();
        }

        System.out.println("\nRELACAO DOS NUMEROS\n");

        for (L = 0; L <= 14; L ++){
            System.out.println((L + 1) + " - " + num[L]);
            if (num[L] % 2 == 0){
                System.out.println(" é PAR\n");
            }
            else {
                System.out.println(" é IMPAR\n");
            }
        }
        
        System.out.println();
        leitura.close();
        

    }
}
