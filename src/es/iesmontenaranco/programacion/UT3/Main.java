package es.iesmontenaranco.programacion.UT3;

public class Main {
    public static void main(String[] args){

        Perro miPerro = new Perro("Trasgu", 6);
        miPerro.ladrarFuera();
        System.out.println(miPerro.toString());
        miPerro.setNombre("Rex");
        System.out.println("El nuevo nombre de mi perro es: " + miPerro.getNombre());



    }



}
