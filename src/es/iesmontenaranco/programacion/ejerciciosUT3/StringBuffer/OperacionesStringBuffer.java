package es.iesmontenaranco.programacion.ejerciciosUT3.StringBuffer;

// Clase de trabajo. Donde se van a tener los atributos, constructores, etc...

public class OperacionesStringBuffer {

    // ATRIBUTO
    private StringBuffer contenido;

    //CONSTRUCTORES
    // Constructor sin parámetros
    public OperacionesStringBuffer(){
        this.contenido = new StringBuffer(); //Si es un tipo primitivo se inicia con su valor por defecto
    }

    // Constructor con
    public OperacionesStringBuffer(int capacidad){
        this.contenido = new StringBuffer(capacidad);
    }

    // Constructor que recibe cadena de texto
    public OperacionesStringBuffer(String texto){
        this.contenido = new StringBuffer(texto);
    }

    // METODOS
    public void mostrarTexto(){
        System.out.println("Texto: " + this.contenido);
    }

    public void mostrarInformacion(){
        System.out.println("Longitud: " + this.contenido.length());//this.mostrarLongitud()
        System.out.println("Capacidad: " + this.contenido.capacity());
    }

    public void mostrarLongitud(){
        System.out.println("Longitud: " + this.contenido.length());
    }

    public void ampliarCapacidad(int cantidad){
     this.contenido.ensureCapacity(cantidad);
    }

    public void establecerLongitud(int longitud){
        this.contenido.setLength(longitud);
    }

    public char obtenerCaracter(int posicion){
        return this.contenido.charAt(posicion); //Porque devuelve datos
    }

    public void modificarCaracter(int posicion, char nuevoCaracter){
        this.contenido.setCharAt(posicion, nuevoCaracter);
    }

    public void eliminarCaracter(int posicion){
        this.contenido.deleteCharAt(posicion);
    }

    public void invertirPalabra(){
        this.contenido.reverse();
    }

    public int buscarPrimera(String palabra){
        return this.contenido.indexOf(palabra);
    }

    public int buscarDesde(String palabra, int posicion){
        return this.contenido.indexOf(palabra, posicion);
    }

    public int buscarUltima(String palabra){
        return this.contenido.lastIndexOf(palabra);
    }

    public int buscarUltimaHasta(String palabra, int posicion){
        return this.contenido.lastIndexOf(palabra, posicion);
    }

    public void insertarTexto(int posicion, String texto){
        this.contenido.insert(posicion, texto);
    }

    public void anadirTexto(String texto){
        this.contenido.append(texto);
    }

    public void eliminarTexto(int inicio, int fin){
        this.contenido.delete(inicio, fin);
    }

    public void sustituirTexto(int inicio, int fin, String texto){
        this.contenido.replace(inicio, fin, texto);
    }

    public String obtenerDesde(int posicion){
        return this.contenido.substring(posicion);
    }

    public String obtenerFragmento(int inicio, int fin){
        return this.contenido.substring(inicio, fin);
    }

    public String convertirAString(){
        return this.contenido.toString();
    }






    // Main donde deben crearse los objetos, etc..
    class ProgramaPrincipal{

        public static void encontrarPalabra(int posicion){
            if(posicion == -1){
                System.out.println("La palabra no ha sido encontrada.\n");
            } else{
                System.out.println("La palabra ha sido encontrada. \n");
            }
        }


        public static void main(String[] args){
            // Seccion 1
            System.out.println("\n--- Sección 1 ---");
            OperacionesStringBuffer osb1 = new OperacionesStringBuffer(); //Al llamar a este constructor, llama a su vez al onstructor de la clase StringBuffer de nuestro atributo
            OperacionesStringBuffer osb2 = new OperacionesStringBuffer(30);
            OperacionesStringBuffer osb3 = new OperacionesStringBuffer("Programacion Java");
            osb3.mostrarTexto();
            System.out.println("--- TEXTO 1 ---");
            osb1.mostrarInformacion();
            System.out.println("--- TEXTO 2 ---");
            osb2.mostrarInformacion();
            System.out.println("--- TEXTO 3 ---");
            osb3.mostrarInformacion();
            osb3.mostrarTexto();

            osb3.establecerLongitud(11);
            System.out.println("TEXTO 3 Después de reducir su longitud: ");
            osb3.mostrarInformacion();
            osb3.mostrarTexto();

            osb2.ampliarCapacidad(80);
            System.out.println("TEXTO 2 Después de ampliar su capacidad: ");
            osb2.mostrarInformacion();

            // Seccion 2
            OperacionesStringBuffer osb4 = new OperacionesStringBuffer("PROGRAMACIÓN");
            System.out.println("\n--- Sección 2 ---");
            System.out.println("Palabra inicial: ");
            osb4.mostrarTexto();
            System.out.println(osb4.obtenerCaracter(3));

            System.out.println("\nModificamos posicion 0: ");
            osb4.modificarCaracter(0, 'p');
            osb4.mostrarTexto();

            System.out.println("\nEliminamos posicion 4: ");
            osb4.eliminarCaracter(4);
            osb4.mostrarTexto();

            System.out.println("\n Invertimos la palabra: ");
            osb4.invertirPalabra();
            osb4.mostrarTexto();

            // Seccion 3
            System.out.println("\n--- Sección 3 ---");
            OperacionesStringBuffer frase = new OperacionesStringBuffer("Java es divertido y Java es fácil de aprender");
            frase.mostrarTexto();

            int p1 = frase.buscarPrimera("Java");
            System.out.println("Prmera aparición: "+ p1);
            encontrarPalabra(p1); //Esta línea llama al metodo que hace lo que aparece debajo comentado
            /*if(p1 == -1){
                System.out.println("La palabra no existe.\n");
            } else {
                System.out.println("La palabra ha sido encontrada. \n");
            }*/

            int p2= frase.buscarDesde("Java", 10);
            System.out.println("Buscando desde posicion 10" + p2);
            encontrarPalabra(p2);
            /*if(p2 == -1){
                System.out.println("La palabra no existe.\n");
            } else {
                System.out.println("La palabra ha sido encontrada. \n");
            }*/

            int p3 = frase.buscarUltima("Java");
            System.out.println("Última aparecición: " + p3);
            encontrarPalabra(p3);
            /*if(p3 == -1){
                System.out.println("La palabra no existe.\n");
            } else {
                System.out.println("La palabra ha sido encontrada. \n");
            }*/

            int p4 = frase.buscarUltimaHasta("Java", 10);
            System.out.println("Última hasta posicion 10: " + p4);
            encontrarPalabra(p4);
            /*if(p4 == -1){
                System.out.println("La palabra no existe.\n");
            } else {
                System.out.println("La palabra ha sido encontrada. \n");
            }*/

            // Seccion 4
            System.out.println("\n--- Sección 4 ---");
            OperacionesStringBuffer frase2 = new OperacionesStringBuffer("Estoy aprendiendo Java");

            System.out.println("Documento inicial:");
            frase2. mostrarTexto();

            frase2.insertarTexto(18, "POO ");
            System.out.println("\nDespués de insertar:");
            frase2.mostrarTexto();

            frase2.anadirTexto("Utilizando StringBuffer");
            System.out.println("\nDespués de añadir:");
            frase2.mostrarTexto();

            frase2.eliminarTexto(0, 6);
            System.out.println("\nDespués de eliminar:");
            frase2.mostrarTexto();

            frase2.sustituirTexto(0, 4);
            System.out.println("\nDespués de sustituir:");
            frase2.mostrarTexto();

            // Seccion 5
            System.out.println("\n--- Sección 5 ---");
            OperacionesStringBuffer frase3 = new OperacionesStringBuffer("Programacion orientada a objetos");


            System.out.println("\nTexto desde posicion 13");
            System.out.println(frase3.obtenerDesde(13));

            System.out.println("\nFragmento de 0 a 12:");
            System.out.println(frase3.obtenerFragmento(0, 12));

            System.out.println("\nConvertir a String:");
            String resultado = frase3.convertirAString();
            System.out.println(resultado);

            System.out.println();
            frase3.mostrarLongitud();






        }
    }






}
