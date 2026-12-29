import Entidades.Moto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Moto minhaMoto = new Moto();

        System.out.print("Insira a marca da moto: ");
        minhaMoto.marca = sc.nextLine();
        System.out.print("Insira o modelo da moto: ");
        minhaMoto.modelo = sc.nextLine();
        System.out.print("Insira o ano da moto: ");
        minhaMoto.ano = sc.nextInt();
        System.out.print("Insira a cilindrada da moto: ");
        minhaMoto.cilindrada = sc.nextInt();
        System.out.print("Insira os quilometros atuais da moto: ");
        minhaMoto.quilometrosAtuais = sc.nextInt();

        minhaMoto.infoMoto();

        sc.close();
    }
}