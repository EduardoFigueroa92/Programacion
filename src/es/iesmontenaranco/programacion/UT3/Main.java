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

        String txt1 = new String("campusVirtual");
        String txt2 = new String("campusVirtual");
        System.out.println(txt1 == txt2);


        txt1 = "campusVirtual"; // Creandolo con las dobles comillas directamente se almacena en el repositorio de cadenas en vez de memoria
        txt2 = new String("campusVirtual");
        System.out.println(txt1 == txt2);


        txt1 = "campusVirtual";
        txt2 = "campusVirtual";
        System.out.println(txt1 == txt2);


        txt1= "campusVirtual";
        txt2 = txt1;
        System.out.println(txt1 == txt2);


        txt1 = "campus";
        txt2 = "Virtual";
        String txt3 = "campuesVirtual";
        String result = txt1 + txt2;
        System.out.println(txt3 == result);


        txt1 = "campusVirtual";
        txt2 = "campusVirtual";
        System.out.println(txt1.toUpperCase() == txt2.toUpperCase());
        /* Al llamar a un metodo de vuelve un nuevo String, por lo que crea un nuevo
         String en memoria en vez de en el Repositorio de cadenas, por lo que es false*/








    }



}
