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

        char caracter = 'p';
        String palabra = String.valueOf(caracter);
        System.out.println("Convertir a String con método estático: " + palabra);
        palabra = Character.toString(caracter);
        System.out.println("Convertir a String con clase envolvente: " + palabra);

        float num = 10.5f;
        System.out.println("Número sin formato: " + num);
        System.out.println(String.format("Número con formato con método format: %f" , num));
        System.out.printf("Número con formato con método printf: %f \n" , num);

        double numeroDouble = 10.5;
        System.out.println(String.format("Número con formato con método format: %g" , num));
        System.out.printf("Número con formato con método printf %G \n" , num);
        System.out.println(String.format("Número con formato con método format: %E" , num));
        System.out.printf("Número con formato con método printf %e \n" , num);

        boolean valor = false;
        System.out.println(String.format("Booleano con formato con método format: %B" , valor));
        System.out.printf("Booleano con formato con método printf %b \n" , valor);
        System.out.println(String.format("Número con formato booleano  con método format: %b" , num));
        System.out.printf("Booleano con formato booleano con método printf %B \n" , num);

        String cadena = "Hola mundo";
        System.out.println(String.format("Texto formateado con método format: %s" , cadena));
        System.out.printf("Texto formateado con método printf %S \n" , cadena);
        System.out.println(String.format("Número formateado con método format: %S , num));
        System.out.printf("Número formateado con método printf %s \n" , num);

        int numero_decimal = 20;
        System.out.println(String.format("Número %d en hexadecimal: %x" , numero_decimal));
        System.out.println("Número %d en octal: %o" , numero_decimal, numero_decimal);

        System.out.println("Resultado con porcentaje: %d%% \n" , numero_decimal);

        System.out.println("%5d \n", 10);


        /*Ejercicio. Mostrar lo que aoarece abajo igual
        12345
           12*/
        System.out.println(String.format("%d \n%5d", 12345, 12));

        float precio = 4.2f;
        4,200
           4,200
        Salida: Producto: Lavadora; Unidades: 10; PRecio por unidad: 302,40€; total: 3024,00€











    }



}
