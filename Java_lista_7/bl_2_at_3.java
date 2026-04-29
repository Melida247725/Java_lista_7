package Java_lista_7;

import java.util.Scanner;

public class bl_2_at_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor digite 0 se tiver tudo bem caso ao contrario digite 1 ");
        int num;
        do {
            num= sc.nextInt();
            if (num==0){
                System.out.println("OK");
            }

        }while (num!=1);
        System.out.println("EMERGENCIA");
        sc.close();
    }
}
