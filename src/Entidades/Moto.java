package Entidades;

public class Moto {
    public String marca;
    public String modelo;
    public int ano;
    public int cilindrada;
    public int quilometragem;

    public void infoMoto() {
        System.out.printf("Marca: %s%n", marca);
        System.out.printf("Modelo: %s%n", modelo);
        System.out.printf("Ano: %d%n", ano);
        System.out.printf("Cilindradas: %d%n", cilindrada);
        System.out.printf("Quilometragem: %d%n", quilometragem);
    }
    public void kmAtuaisPorDia() {
        System.out.printf("");
    }
}
