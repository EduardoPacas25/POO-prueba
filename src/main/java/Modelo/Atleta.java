package Modelo;

public class Atleta {
        //Atributos
        private String nombre;
        private int edad;
        private String deporte;
        private float tiempoentrenamiento;
        private float peso;
        private float altura;


        //Constructor vacío
        public Atleta(){}

        //Constructor
        public Atleta(String nombre, int edad, float tiempoentrenamiento, float peso, float altura){
                this.nombre = nombre;
                this.edad = edad;
                this.tiempoentrenamiento = tiempoentrenamiento;
                this.peso = peso;
                this.altura = altura;
        }

        //Métodos
        public float CalcularIMC(){
                return peso/(altura*altura);
        }

        public float PromedioHoras(int a){
                return tiempoentrenamiento/a;
        }
}
