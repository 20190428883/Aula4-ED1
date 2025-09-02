import java.util.Scanner;

public class Algoritmo358 {
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);
        double[] precoCompra = new double[100];
        double[] precoVenda = new double[100];
        double lucro = 0;
        int totLucroMenor10, totLucroMenor20, totLucroMaior20, A;
        totLucroMenor10 = 0;
        totLucroMenor20 = 0;
        totLucroMaior20 = 0;

        for (A = 0; A < 100; A++){
            System.out.println("\nPreco de compra: ");
            precoCompra [A] = leitura.nextDouble();
            System.out.println("\nPreco de venda: ");
            precoVenda [A] = leitura.nextDouble();
        }

        for (A = 0; A < 100; A++){
            lucro = precoVenda[A] - precoCompra[A];
            if (lucro < 10.0){
                totLucroMenor10 ++;
            }
            else {
                if (lucro <= 20.0){
                    totLucroMenor20 ++;
                }
                else {
                    totLucroMaior20 ++;
                }
            }

        }

        System.out.println("\ntotal de mercadorias com lucro < 10%: " + totLucroMenor10);
        System.out.println("\ntotal de mercadorias com 10% <= lucro <= 20%: " + totLucroMenor20);
        System.out.println("\ntotal de mercadorias com lucro > 20%: " + totLucroMaior20);
        System.out.println();
        leitura.close();
    
    }
}
