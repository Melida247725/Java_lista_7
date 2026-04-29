package Java_lista_7;

import java.util.Scanner;

public class bl_1_at_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double oleo;
        System.out.println("Informe o nivel do tanque");
        do {
            oleo= sc.nextDouble();
            if (oleo<0&&oleo>100){
                System.out.println("ERRO");
            }
            if (oleo<80){
                System.out.println("Enchendo");
            }
        }while (oleo<80);
        System.out.println("Cheio");
        sc.close();
    }
}
