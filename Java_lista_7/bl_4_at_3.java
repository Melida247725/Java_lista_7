package Java_lista_7;

import java.util.Scanner;

public class bl_4_at_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int estoque=100;
        int unidade;
        do {
            System.out.println("Informe quantas unidades foram usadas");
            unidade = sc.nextInt();
            estoque = estoque - unidade;
        }while (estoque>10);
        System.out.println("Falta de estoque reponha!");
        sc.close();
    }
}
