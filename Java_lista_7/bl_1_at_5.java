package Java_lista_7;

import java.util.Scanner;

public class bl_1_at_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double umi;
        System.out.println("Informe a umidade do ambiente atual");
        do {
            umi= sc.nextDouble();
            if (umi<40&&umi>60){
                System.out.println("Ambiente inadequado");
            }
        }while (umi>40&&umi<60);
        sc.close();
    }
}
