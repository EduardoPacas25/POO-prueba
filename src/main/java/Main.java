import Modelo.Atleta;

public class Main {
    public static void main(String[] args) {
        Atleta atleta1 = new Atleta("Jose", 35, 5.5f, 135.4f, 1.81f);

        Atleta atleta2 = new Atleta();
        atleta2.setNombre("Eustaquio");
        atleta2.setPeso(55);
        atleta2.setAltura(1.71f);
        atleta2.setDeporte("Tenis");

        atleta1.setIMC(atleta1.calcularIMC());
        atleta2.setIMC(atleta1.calcularIMC());

        atleta2.mostrarAtleta();

    }
}
