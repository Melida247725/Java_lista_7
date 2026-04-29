package Java_lista_7;

import java.util.Scanner;

public class bl_2_at_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor digite seu acesso do senai.");
        String num;
        do {
            num=sc.nextLine();
            if (!num.equals("SENAI")){
                System.out.println("voce digitou errado faltou o SENAI no inicio.");
            }

        }while (!num.equals("SENAI"));
        System.out.println("acesso liberado.");
        sc.close();
    }
}
