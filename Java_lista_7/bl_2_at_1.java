package Java_lista_7;

import javax.swing.*;
import java.util.Scanner;

public class bl_2_at_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor escreva seu nome");
        String num;
        do {
            System.out.println("digite seu nome novamente");
            num= sc.nextLine();
        }while (!num.equals("ADMIN"));
        sc.close();
    }
}
