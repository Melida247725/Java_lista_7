package Java_lista_7;

import java.util.Scanner;

public class bl_4_at_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double horas;
        double limite=0;
        System.out.println("Informe quanto tempo durou a missão em horas");
        do {
            horas=sc.nextDouble();
            limite=horas+limite;
        }while (limite<20);
        System.out.println("Limite de horas atingido faça a manutenção ");
        sc.close();
    }
}
