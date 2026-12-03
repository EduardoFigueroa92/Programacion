package es.iesmontenaranco.programacion.UT3;

public class Main {
    public static void main(String[] args){

        Perro miPerro = new Perro("Trasgu", 6);
        miPerro.ladrarFuera();
        System.out.println(miPerro.toString());
        miPerro.setNombre("Rex");
        System.out.println("El nuevo nombre de mi perro es: " + miPerro.getNombre());

        //Obtener el último caracter de la siguiente cadena
        String texto = "Mi primer programa";
        System.out.println("Primer caracter: " + texto.charAt(0)); // Primer caracter
        System.out.println("Último caracter: " + texto.charAt(texto.length()-1));

        // CompareTo
        String str = "Tomás"; // "Adrian";  //"Tomas";
        int resultado = str.compareTo("Alberto");
        if(resultado < 0){

            System.out.println(resultado + ": str menor que parámetro");
        }else if(resultado > 0){
            System.out.println(resultado + ": str mayor que parámetro");
        }else{
            System.out.println(resultado + ": str y parámetro son iguales");
        }

    }



}
