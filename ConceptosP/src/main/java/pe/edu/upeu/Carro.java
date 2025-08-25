package pe.edu.upeu;

public class Carro extends Vehiculo{
    String modelo="Mustang";
    String placa="PE -12332";
    String color="Blanco";


    void caracteristicas(){
        System.out.println("Las caracteristicas de este carro son: ");
        System.out.println("Marca :"+marca);  //atributo heredado
        System.out.println("Modelo: "+modelo);
        System.out.println("Modelo: "+color);
        System.out.println("Modelo: "+placa);

    }



}
