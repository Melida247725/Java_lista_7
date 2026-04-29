package Java_lista_7;

import java.util.Scanner;

public class bl_3_at_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva se o produto está ok ou com defeito");
        String D;
        int cont=0;
        do {
            D= sc.nextLine();
            if (D.equals("defeito")) {
                cont++;
            }
        }while (cont<5);
        System.out.println("Defeitos passaram de 5 não continuar a produção");
        sc.close();
    }
}
