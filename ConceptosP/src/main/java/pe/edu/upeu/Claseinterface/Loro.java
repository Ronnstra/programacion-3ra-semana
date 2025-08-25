package pe.edu.upeu.Claseinterface;

public class Loro implements Animal{

    @Override
    public void emitirSonido() {
        System.out.println("Hola tazuuu");
    }

    @Override
    public void dormir() {
        System.out.println("zzzz.....zzzzzz...");
    }
}
