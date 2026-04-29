package Java_lista_7;

import java.util.Scanner;

public class bl_2_at_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite sua senha");
        int num;
        do {
            num= sc.nextInt();
            if (num!=1234){
                System.out.println("senha incorreta digite novamente");
            }
        }while (num!=1234);
        System.out.println("senha correta acesso liberado");
        sc.close();
    }
}
