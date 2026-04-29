package Java_lista_7;

import java.util.Scanner;

public class bl_1_at_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe a temperatura da extrusora");
        int num1;
        do {
            num1=sc.nextInt();
            if (num1<180){
                System.out.println("Digite a temperatura novamente");
            }
        }while (num1<180);
        System.out.println("Temperatura superior a 180");
        sc.close();
    }
}
