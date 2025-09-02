import java.util.Scanner;

public class Algoritmo348 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int L;
        String[] nomes = new String[5];
        float[] pr1 = new float[5];
        float[] pr2 = new float[5];
        float[] media = new float[5];

        for (L = 0; L <= 4; L++) {
            System.out.println("\nDigite " + (L + 1) + " nome: ");
            nomes[L] = leitura.nextLine(); 
            System.out.print("Digite a 1ª nota: ");
            pr1[L] = leitura.nextFloat();
            System.out.print("Digite a 2ª nota: ");
            pr2[L] = leitura.nextFloat();
            media[L] = (pr1[L] + pr2[L]) / 2;
            leitura.nextLine(); 
        }

        System.out.println("\n\n\t\t\t\tRELACAO FINAL\n");

        for (L = 0; L <= 4; L++) {
            System.out.println((L + 1) + " - " + nomes[L]);
            System.out.println("\n " + pr1[L] + "\t" + pr2[L] + "\tMédia: " + media[L]);
        }

        System.out.println();
        leitura.close();
    }
}
