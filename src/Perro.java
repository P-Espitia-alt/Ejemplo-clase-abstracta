public class Perro extends Animal implements Interfaz{
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Soy "+nombre+". Soy un perro y ladro");
    }
}
