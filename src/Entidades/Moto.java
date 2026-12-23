package Entidades;

public class Moto {
    public String marca;
    public String modelo;
    public int ano;
    public int cilindrada;
    public int quilometros_atuais;

    public void infoMoto() {
        System.out.printf("Marca: %s", marca);
        System.out.printf("Modelo: %s", modelo);
        System.out.printf("Ano: %d", ano);
        System.out.printf("Cilindradas: %d", cilindrada);
        System.out.printf("Quilometros atuais: %s", quilometros_atuais);
    };
}
