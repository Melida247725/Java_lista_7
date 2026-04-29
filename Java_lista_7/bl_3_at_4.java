package Java_lista_7;

import java.util.Scanner;

public class bl_3_at_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double tl;
        double tp;
        int cont=0;
        do {
            tl= sc.nextDouble();
            tp= sc.nextDouble();
            System.out.println("A disponibilidade é: "+tl/tp);
            cont++;
        }while (cont<3);
        sc.close();
    }
}
