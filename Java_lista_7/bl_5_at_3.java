package Java_lista_7;

import java.util.Scanner;

public class bl_5_at_3 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Escreva se o produto está ok ou com defeito");
    String D;
    int PB=50;
    int R=0;
    double PC=0;

    int cont=0;
        do {
        D= sc.nextLine();
        if (D.equals("defeito")) {
            R++;
            PC=PC+2;
            PB=PB-R;
        }
            cont++;
    }while (cont<50);
        System.out.println("Peças boas: "+PB);
        System.out.println("Peça com defeitos: "+R);
        System.out.println("Porcetagem de perda: "+PC+"%");
        sc.close();
}
}
