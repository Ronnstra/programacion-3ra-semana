package pe.edu.upeu.Claseinterface;

public class Perro implements Animal {


    @Override
    public void emitirSonido() {
        System.out.println("Guau.....guau");
    }

    @Override
    public void dormir() {
        System.out.println("Zzzzz.....zzzzz");
    }
}
