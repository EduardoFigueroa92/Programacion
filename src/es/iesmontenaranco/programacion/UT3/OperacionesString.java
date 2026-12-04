package es.iesmontenaranco.programacion.UT3;

import java.util.Scanner;

public class OperacionesString {


        //Atributos
        private String frase;


        // Constructores
        public OperacionesString(){
            this.frase = "";
        }

        public OperacionesString(String frase){
            this.frase = frase;
        }


        //GETTER y SETTER
        public String getFrase(){
            return this.frase;
        }

        public void setFrase(String frase){
            this.frase = frase;
        }


        //toString
        @Override
        public String toString(){
            return "Frase: " + this.frase;
        }


        // Resto métodos
        public void ejecutarOperaciones() {

            //Mostrar frase introducida
            System.out.println("Frase introducida: " + this.frase);

            //Mostrar longitud frase
            System.out.println("Longitud frase: " + this.frase.length());

            //Mostrar todos caracteres mayusculas
            System.out.println("Frase mayúsculas: " + this.frase.toUpperCase());

            //Mostrar si es igual que la frase "Hoy es viernes"
            String txt1 = "Hoy es viernes";
            System.out.println("Comparación con 'Hoy es viernes': " + this.frase.equals("Hoy es Viernes"));

            //Mostrar primera aparicion caracter o
            System.out.println("Primera aparición de 'o': " + this.frase.indexOf("o"));

            //Mostrar subcadena frase tecleada comprendida entre posiciones 1 y 3
            System.out.println("Subcadena entre 1 y 3: " + this.frase.substring(1,3));

            /*Mostrar texto resultante tras eliminar espacios en blanco por delante y detrás
            Longitud cadena tras eliminar espacios en blanco. Muestrala*/
            System.out.println("Frase sin espacios delante ni detrás: " + this.frase.trim());
            System.out.println("Longitud frase sin espacios ni por delante ni detrás: " + this.frase.trim().length());

            //Mostrar ultimo indice donde figure texto "Mundo"
            System.out.println("Índice de la última aparición de 'Mundo': " + this.frase.lastIndexOf("Mundo"));

        }
}
        // No se pueden tener dos clases publicas en el mismo fichero. Por eso se pone sin modificador


    class MainOperacionesStrings{
        public static void main(String[] args) {
            System.out.println("Introduce una frase");
            Scanner teclado = new Scanner(System.in);
            String frase = teclado.nextLine();
            teclado.close();
            OperacionesString operaciones = new OperacionesString(frase);
            operaciones.ejecutarOperaciones();
        }
    }



