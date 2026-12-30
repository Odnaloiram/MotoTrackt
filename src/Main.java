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
        System.out.print("Insira a quilometragem da moto: ");
        minhaMoto.quilometragem = sc.nextInt();

        minhaMoto.infoMoto();

        do {
            System.out.printf("Insira os quilometros atuais: ");
            minhaMoto.quilometrosAtuais = sc.nextInt();
            if (minhaMoto.quilometrosAtuais < minhaMoto.quilometragem){
                System.out.println("A quilometragem atual não pode ser menor que a quilometragem registrada anteriormente");
            }
        } while (minhaMoto.quilometrosAtuais < minhaMoto.quilometragem);
        minhaMoto.quilometragem = minhaMoto.quilometrosAtuais;

        sc.close();
    }

}