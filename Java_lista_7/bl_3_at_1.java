package Java_lista_7;

import java.util.Scanner;

public class bl_3_at_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite a quantidade de peças produzida no turno");
        int num;
        int soma=0;
        int cont=0;
        do {
            System.out.println("por favor digite novamente");
            num= sc.nextInt();
            soma=num+soma;
            cont=cont+1;
            if (cont==5){
                soma=soma/cont;
            }
        }while (cont!=5);
        System.out.println(" A media de peças ultilizadas são: " +soma);
        sc.close();


    }
}
