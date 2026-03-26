public class Gato extends Animal implements Interfaz{
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido(){
        System.out.println("Soy "+nombre+" Soy un gato y digo miau");
    }
}
