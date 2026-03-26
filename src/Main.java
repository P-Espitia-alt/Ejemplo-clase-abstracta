public class Main {
    public static void main(String[] args) {
        Animal dog = new Perro("Ches");
        Animal cat = new Gato("Shadow");

        dog.hacerSonido();
        cat.hacerSonido();

        dog.dormir();
        cat.dormir();
    }
}