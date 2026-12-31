import Entidades.Moto;
import Entidades.Abastecimento;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Moto minhaMoto = new Moto();

        cadastrarMoto(sc, minhaMoto);
        minhaMoto.infoMoto();

        registrarKmAtuais(sc, minhaMoto);

        Abastecimento abastecimentoMoto = new Abastecimento();

        registrarAbastecimentoMoto(sc, abastecimentoMoto);

        menuInicialDiario(minhaMoto.quilometrosAtuais, abastecimentoMoto.gastoComCombustivel, abastecimentoMoto.litrosAbastecidos);


        sc.close();
    }
    public static void cadastrarMoto(Scanner sc, Moto moto) {
        System.out.print("Insira a marca da moto: ");
        moto.marca = sc.nextLine();
        System.out.print("Insira o modelo da moto: ");
        moto.modelo = sc.nextLine();
        System.out.print("Insira o ano da moto: ");
        moto.ano = sc.nextInt();
        System.out.print("Insira a cilindrada da moto: ");
        moto.cilindrada = sc.nextInt();
        System.out.print("Insira a quilometragem da moto: ");
        moto.quilometragem = sc.nextInt();
    }
    public static void registrarKmAtuais(Scanner sc, Moto moto) {
        do {
            System.out.print("Insira os quilometros atuais: ");
            moto.quilometrosAtuais = sc.nextInt();
            if (moto.quilometrosAtuais < moto.quilometragem){
                System.out.println("A quilometragem atual não pode ser menor que a quilometragem registrada anteriormente");
            }
        } while (moto.quilometrosAtuais < moto.quilometragem);
        moto.quilometragem = moto.quilometrosAtuais;
    }
    public static void registrarAbastecimentoMoto(Scanner sc, Abastecimento abastecimento) {
        System.out.print("Insira seus gastos com combustível hoje: R$");
        abastecimento.gastoComCombustivel = sc.nextDouble();
        System.out.print("Insira os litros abastecidos hoje: ");
        abastecimento.litrosAbastecidos = sc.nextDouble();
    }
    public static void menuInicialDiario(int kmAtual, double gastoCombustivel, double litrosAbastecidos) {
        System.out.printf("Quilometros Atuais: %d%n", kmAtual);
        System.out.printf("Gastos com combustivel hoje: R$%.2f%n", gastoCombustivel);
        System.out.printf("Litros abastecidos hoje: %.3f L %n", litrosAbastecidos);
    }
}