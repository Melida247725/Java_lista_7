package Java_lista_7;

import java.util.Scanner;

public class bl_1_at_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a pressão da caldeira");
        int num1;
        do {
            num1=sc.nextInt();
            if (num1<10){
                System.out.println("Insira a pressão novamente");
            }
        }while (num1<10);
        System.out.println("Pressão no nivel ideal");
        sc.close();
    }
}
