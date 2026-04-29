package Java_lista_7;

import java.util.Scanner;

public class bl_4_at_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("O carro aguenta 100kg vá adicionando até atingir esse limite");
        double peso;
        double carro=0;
        do {
            System.out.println("Informe o peso da caixa");
            peso=sc.nextDouble();
            carro=peso+carro;
        }while (carro<1000);
        System.out.println("Peso limite atingido");
        sc.close();
    }
}
