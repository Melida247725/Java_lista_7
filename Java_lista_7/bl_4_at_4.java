package Java_lista_7;

import java.util.Scanner;

public class bl_4_at_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe a data da última manutenção (dia)");
        int dia;
        do {
            dia=sc.nextInt();
            if (dia<1&&dia>31){
                System.out.println("Repita a digitação");
            }
        }while (dia<1&&dia>31);
        System.out.println("Dia valido");
        sc.close();
    }
}
