package Modelo;

public class Atleta {
        //Atributos
        private String nombre;
        private int edad;
        private String deporte;
        private float tiempoentrenamiento;
        private float peso;
        private float altura;
        private float promedioTiempoEntrenamiento;
        private float IMC;


        //Constructor vacío
        public Atleta(){}

        //Constructor
        public Atleta(String nombre, int edad, float tiempoentrenamiento, float peso, float altura){
                this.nombre = nombre;
                this.edad = edad;
                this.tiempoentrenamiento = tiempoentrenamiento;
                this.peso = peso;
                this.altura = altura;
                this.IMC = IMC;
        }

        //Métodos
        public float calcularIMC(){
                return peso/(altura*altura);
        }

        public void clasificarIMC() {
                if(IMC < 16.5f){
                        System.out.println("Bajo peso");
                }
        }

        public void clasificarTiempo() {
                if (promedioTiempoEntrenamiento < 5){
                        System.out.println("Poco entrenamiento");
                } else if (promedioTiempoEntrenamiento >= 5 && promedioTiempoEntrenamiento<9) {
                        System.out.println("Nivel intermedio");
                } else if (promedioTiempoEntrenamiento >= 10 && promedioTiempoEntrenamiento <= 14) {
                        System.out.println("Nivel normal");
                } else if (promedioTiempoEntrenamiento > 15) {
                        System.out.println("Alto nivel de entrenamiento");
                }
        }

        public void mostrarAtleta(){
                System.out.println("Nombre del atleta: "+getNombre());
                System.out.println("Peso del atleta: "+getPeso());
                System.out.println("Altura del atleta: "+getAltura());
                System.out.println("Deporte el atleta: " +getDeporte());
                System.out.println("IMC del atleta " + getIMC());
                System.out.println("Tiempo promedio semanal : "+ promedioHoras());
        }

        //Horas de entrenamiento diarias a la semana
        //Horas de entrenamiento -- tiempoEntrenamiento
        //7 dias en la semana
        public float promedioHoras(){
//                float suma = 0f;
//                for (int i=0; i<7; i++){
//                        suma+=getTiempoentrenamiento();
//                }
//                return suma/7;
                return (getTiempoentrenamiento())*7/7;
        }
        
        //Método Setter y Getter
        public String getNombre(){
                return nombre;
        }
        
        public void setNombre(String nombre){
                this.nombre = nombre;
        }

        public int getEdad(){
                return edad;
        }

        public void setEdad(int edad) {
                this.edad = edad;
        }

        public float getTiempoentrenamiento() {
                return tiempoentrenamiento;
        }

        public void setTiempoentrenamiento(float tiempoentrenamiento) {
                this.tiempoentrenamiento = tiempoentrenamiento;
        }

        public float getPeso() {
                return peso;
        }
        public void setPeso(float peso) {
                this.peso = peso;
        }
        
        public float getAltura() {
                return altura;
        }

        public void setAltura(float altura) {
                this.altura = altura;
        }

        public float getPromedioTiempoEntrenamiento() {
                return promedioTiempoEntrenamiento;
        }

        public void setPromedioTiempoEntrenamiento(float promedioTiempoEntrenamiento) {
                this.promedioTiempoEntrenamiento = promedioTiempoEntrenamiento;
        }

        public String getDeporte() {
                return deporte;
        }

        public void setDeporte(String deporte) {
                this.deporte = deporte;
        }

        public float getIMC() {
                return IMC;
        }

        public void setIMC(float IMC) {
                this.IMC = IMC;
        }
}
