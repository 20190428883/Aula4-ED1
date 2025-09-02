import java.util.Scanner;

public class Algoritmo360 {
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);
        int[] ultDia = new int[12];
        int data, i, dia, mes;
        String[] signo = new String[12];

        for ( i = 0; i < 12; i++){
            System.out.println("\ndigite signo: ");
            signo[i] = leitura.nextLine();
            System.out.println("\ndigite ultimo dia: ");
            ultDia[i] = leitura.nextInt();
            leitura.nextLine();
        }

        System.out.println( "\ndigite data no formato ddmm ou 9999 para terminar: ");
        data = leitura.nextInt();

        while (data != 9999) {
            dia = data / 100;
            mes = data % 100;
            mes --;
            if (dia > ultDia[mes]){
                mes = (mes + 1) % 12;
            }

            System.out.println("\nsigno: " + signo[mes] + "\n");
            System.out.println("\ndigite data no formato ddmm ou 9999 para terminar: ");
            data = leitura.nextInt();

        }

        System.out.println();
        leitura.close();

    }
}
