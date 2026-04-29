package Java_lista_7;

import java.util.Scanner;

public class bl_5_at_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double preço;
        do {
            preço=sc.nextInt();
            if (preço<50){
                System.out.println("De um novo lance");
            }
        }while (preço<50);
        sc.close();
    }
}
