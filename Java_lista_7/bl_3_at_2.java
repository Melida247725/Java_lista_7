package Java_lista_7;

import java.util.Scanner;

public class bl_3_at_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite o consumo em kwh");
        int num;
        int soma=0;
        do {
            System.out.println("digite novamente");
            num= sc.nextInt();
            soma=num+soma;

        }while (soma<500);
        System.out.println("limite atingido");
        sc.close();
    }
}
