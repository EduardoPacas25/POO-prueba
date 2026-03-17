import Modelo.Atleta;

public class Main {
    public static void main(String[] args) {
        Atleta atleta1 = new Atleta("Jose", 35, 5.5f, 135.4f, 1.81f);

        atleta1.CalcularIMC();
        System.out.println("El IMC del atleta es: "+ atleta1.CalcularIMC());
    }
}
