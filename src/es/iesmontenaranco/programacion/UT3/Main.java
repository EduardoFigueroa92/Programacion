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


        /*Ejercicio. Mostrar lo que aparece abajo igual
        12345
           12*/
        System.out.println(String.format("%d \n%5d", 12345, 12));


        /* Ejercicio
        Datos: float precio = 4.2f;
        Salida: 4,2004
                   4,200 */
        float precio = 4.2f;
        System.out.printf("%.3f\n%8.3f", precio, precio);
        //Utilizando indices
        System.out.printf("%1$.3f\n%1$8.3f", precio, precio);


        /* Ejercicio
        Datos: String prod = "Lavadora", int unid = 10, float precio_unitario = 302,4f
        Salida: Producto: Lavadora; Unidades:10; Precio por unidad: 302,40€; Total: 3024,00 € */
        String prod = "Lavadora";
        int unid = 10;
        float precio_unitario = 302.4f;
        double precio_total = 3024.00;
        System.out.printf("Producto: %s; Unidades: %d; Precio por unidad: %.2f €; Total: %.2f €", prod, unid, precio_unitario, (precio_unitario * unid));


        /* Ejercicio
        Salida: Color: rojo, Número: 1234567, Real: 3.14 */
        System.out.printf("Color: %s, Número %d, Real: %.2f\n", "rojo", 1234567, 3.148);


        /* Ejercicio
        int i = 10;
        int j = 20;
        Salida 10 multiplicado por 20 (10 x 20) es 200*/
        int i = 10;
        int j = 20;
        System.out.printf(String.format("%1$d multiplicado por %2$d (%1$d x %2$d) es %3$d", i, j, i*j));
        // %D es para números enteros


        /* Ejercicio
       Datos: int num = 12, double numReal = 3.1417
       Salida:
            +12
            +003,14 */
        int numeroEntero = 12;
        double numReal = 3.1417;
        System.out.println(String.format("%+d", numeroEntero));
        System.out.println(String.format("%+07.2f", numReal));


        /* Ejercicio
        - Crear un BufferString con longitud 20, crea otro con el texto "cadena de caracteres" y otro vacío.
        - Modificar la longitud al sb2 con el valor 3 e imprimir sus datos
        - Modificar la capacidad al sb1 con el valor 100 e imprimir sus datos*/

        //Crear un bufferString con longitud 20 otro con texto y otro vacío
        StringBuffer sb1 = new StringBuffer(20);
        System.out.println("Longitud: " + sb1.length() + "; capacidad: " + sb1.capacity());
        StringBuffer sb2 = new StringBuffer("cadena de caracteres");
        System.out.println("Longitud: " + sb2.length() + "; capacidad: " + sb2.capacity());
        StringBuffer sb3 = new StringBuffer();)
        System.out.println("Longitud: " + sb3.length() + "; capacidad: " + sb3.capacity());
        //Modificar la longitud al sb2 con el valor 3 e imprimir sus datos
        sb2.setLength(3);
        System.out.println("Longitud: " +sb2.length() + "; capacidad: " + sb2.capacity() + "; texto: " +sb2);
        //Modificar la capacidad al sb1 con el alor 100 e imrpimir sus datos
        sb1.ensureCapacity(30);
        System.out.println("Longitud: " + sb1.length() + "; capacidad: " + sb1.capacity() + "; texto: " + sb1);

    }



}
