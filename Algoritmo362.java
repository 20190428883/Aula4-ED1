import java.util.Scanner;

public class Algoritmo362 {
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);
        int[] vet1 = new int[10];
        int[] vet2 = new int[20];
        int[] vetc = new int[10];
        int i, c, d, L = 0;
        System.out.println("\nentrada de dados do vetor 1 (10 elementos)");

        for (i = 0; i <= 9; i++){
            System.out.println("\nentre com " + (i + 1) + " elemento: ");
            vet1[i] = leitura.nextInt();
        }

        System.out.println("\nentrada de dados do vetor 2 (20 elementos)");

        for (i = 0; i <= 19; i++){
            System.out.println("\nentre com " + (i + 1) + " elemento: ");
            vet2[i] = leitura.nextInt();
        }

        for (i = 0; i <= 19; i++){
            vetc[i] = -99999999;
        }

        for (i = 0; i <= 9; i++){
            c = 0;
            while (vet1[i] != vet2[c] && c < 19) {
                c ++;
            }
            if (vet1[i] == vet2[c]){
                d = 0;
                while (vet1[i] != vetc[d] && d < L){
                    d++;
                }
                if (d == L){
                    vetc[d] = vet1[i];
                    L ++;
                }
            }
        }

        if (L != 0){
            System.out.println("\n\nElementos comuns\n\n");
            for (i = 0; i <= L - 1; i++){
            System.out.println("\n" + vetc[i]);
        }

        }
        else {
            System.out.println("\n\nNao existem elementos comuns");
        }

        System.out.println();
        leitura.close();

        
    }
}
