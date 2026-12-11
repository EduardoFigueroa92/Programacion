package es.iesmontenaranco.programacion.UT3;

public class Teoria {

    /* SINTAXIS de una clase:
    [modificadores] class <NombreClase>{
        Atributos
        Métodos
    }
    * */


    /* SINTAXIS de un atributo:
    [modificadores <tipo><NombreAtributo>;
    modificadores de acceso de los atributos: public, private, protected o ninguno
    modificadoes de contenido: static, final -> pueden aparecer varios a la vez
        - final: el atributo es una constante: se inicializa,
        pero no se puede modicifar su valor a lo largo del programa.
    * */


    /* SINTAXIS de un metodo:
    [modificadores] <tipo> <nombreMetodo> ([<lista_parametros>])
    modificadores: public, private, protectec, ninguno | static, final
    * */


    /* TIPS
    * ----Modificadores----
    *   - public: cualquier clase de cualquier paquete puede 'ver' el atributo/metodo
    *   - private: solo es 'visible' el atributo/metodo dentro de la propia clase
    *   - sin modificador: se puede 'ver' el atributo/metodo desde la propia clase y desde todas las clases dentro del mismo paquete
    *   - protected: se puede 'ver' el atributo/metodo desde la propia clase, desde sus clases hijas y desde las clases que estén dentro del mismo paquete
    *   - final: El atributo es una constante, por lo tanto, su nombre debe escribirse en MAYÚSCULASy debe inicializarse cuando se cree el objeto
    *   - static: El atributo/metodo es de la clase, es decir, es el mismo para todos los objetos y no es necesario crear objetos para que exista. Se puede acceder a traves del nombre de la clase
    * ([nombre de la clase].atributo)
    *
    * Como norma general, en las clases:
    *  .- Los atributos serán private: porque no podemos modificarlos/consuktarlos directamente sino que le tenemos que hacer a través de sus métodos.
    *  .- Los métodos serán public: porque es lo que utilizaremos para acceder/modificar/consultar los atributos de la clase
    *  .- Las constantes (modificador final) se pueden inicializar de dos formas distintas:
    *       - a la vez que declaramos el atributo lo podemos inicializar (private final float PI = 3.14f;) -> todos los objetos tendrçan el mismo valor para ese atributo
    *       - inicializarlo en todos los constructores que existan en la clase (Ej:public Punto(char cardinalidad){CARDINALIDAD = cardinalidad;}) -> cada objeto va a tener un valor distinto en ese atributo
    *   .- El acceso a los metodos y a los atributos se realiza a traves del operador .(punto)
    *       - Sintaxis del acceso de los metodos de instancia (Es un objeto): [nombre del objero].nombre del metodo
    *       - Sintaxis del acceso de los metodos de clase: [nombre de la clase].nombre del metodo
    *   .- Un metodo estatico solo puede llamar a metodos y atributos que sean estaticos
    *
    *
    * ----Tipos de metodos----
    * Sobre carga de métodos: Cuando se llaman igual pero se diferencian en los parámetros que reciben
    *   - GET (Obtener, leer): Solo devuelve el valor de un atributo usando return y no reciben parametros. Tiene que existir uno por cada atributo. El nombre del metodo es 'get seguido del nombre del atributo con la incial en mayusculas'
    *   - SET (Establecer, modificar): Modifica el valor de un atributocon el valr proporcionado a traves del parametro de entrada. No devuelve ningun valor. No se pueden hacer de una constante
    *   - TOSTRING: Devuelve un String con la informacion completa del objeto (el valor de sus atributos) y no tiene parametros
    *   - DE PROPÓSITO GENERAL: Aquellos que realizan operaciones de caracter general y que no son ni getters ni setters ni toString ni constructores.
    *   - CONSTRUCTORES: Nos permiten crear el objeto
    * */


    /* ----THIS----
        - Se usa para referirse a atributos/metodos de instancia (los que no son de la clase)
        - No se puede utilizar para acceder a atributos/metodos estaticos o de clase
        - Evita ambigüedades (ej: setters) y ayuda a la legibilidad del codigo
        - this(): se utiliza en un constructor para llamar a otro constructor de la misma clase. Tiene que ser la primera instruccion
    * */


    /* ----CONSTRUCTORES----
        - Sirven para crear objetos e inicializar los atributos
        - Debe existir al menos el constructor por defecto
        - Si existe otro constructor, OBLIGATORIAMENTE, debemos escribir el constructor por defecto
        - Sirven para crean los objetos y tienen que inicializan todos sus atributos
        - Desde un constructor para llamar a otro constructor, hay que hacerlo con this()
        - Sobrecarga de métodos: mismo nombre con distinto numero de parametros
        - Solo se puede llamar a un constructor desde otro constructor. No se puede llamar como si estuviesemos llamando a un metodo normal

        Constructor de copia:
        Es un constructor que iniciliza sus atributos con los atributos de otro objeto del mismo tipo que ya existe. Es decir, hace una copia de otro objeto.
        Sobrecarga de métodos: Mismo nombre con distinto número y/o tipo de parámetros.
    * */


    /* ----DECLARACIÓN Y CREACIÓN DE OBJETOS----
        - Sintaxis: <tipo> numeroVariable = new <Constructor>([lista de parámetros]);
        - Las clases en Java tienen como clase padre a Object, por lo que si no implementamos el metodo toString en nuestra clase, aplicaría el toString de Object,
        que mostraría la direccion de memoria del objeto en lugar del valor de sus atributos.
    * */

    //Si se escribe en minúsculas es un tipo de dato primitivo. String es no primitivo porque empieza por una letra mayúscula, porque es una clase.

    /* ----CLASES QUE SIRVEN PARA MANEJAR CADENAS DEE CARACTERES----
        1.- Clase String: Tipo  de dato no primitivo y pertenece al paquete java.lang. Maneja cadenas de caracteres de tamaño y contenido fijos, que no se modifican a lo largo de la vida del programa.
        Crear objetos de tipo String explicitamente:
            - Llamando al constructor String y pasandole como parámetro el String. String(String str) -> Ej: String texto = new String("Hola mundo");
             (Sería equivalente a poner: String texto = "Hola mundo";)
            - Utilizando el constructor vacio. String() -> Ej: String texto = new String();
             (Sería equivalente a poner: String texto = "";)
        Para indicar que no apunta a ninguna estructura de datos conviene inicializarlo a null. Ej: String texto = null;

        Métodos pricipales (de la clase String)
        1.- int length() -> Devuelve el número de caracteres de la cadena
        2.- char charAt(int posicion) -> Devuelve el caracter de la cadena en la posicion indicada en el parametro. Si se indica una posicion fuera de rango, genera un error.
        La primera posicion de la cadena empieza en 0
        3.- boolean equals(String str) -> Investiga si dos cadenas tienen los mismos caracteres y en el mismo orden. Si es así, devuelve true; sino false
        4.- boolean equalsIgnoreCase(String str) -> Lo mismo que el equals, pero sin distinguir entre mayusculas y minusculas
        5.- int compareTo(String str) -> Devuelve un entero menor de 0 si el String de referencia es menor (en orden alfabetico) que el String pasado por parámetro.
        Devuelve 0 si son iguales. Y devuelve 0, si el String de refferencia es mayor que el String pasado por parámetro
        6.- boolean startsWith(String str) -> Comprueba si el String de referencia comienza con los caracteres especificados en el parametro
        7.- boolean StarsWith(String str, int indice) -> Comprueba si el String de referencia comienza con los caracteres especificados en el 1ª parametro, a partir
        de una determinada posicion (indica en el 2ª parametro)
        8.- boolean endsWith(String str) -> Comprueba si el String de referencia finaliza con los caracteres especificados en el parametro
        9.- String substring(int comienzo) -> Devuelve el substring formado por los caracteres situados desde una posicion indicada por el parametro hasta ek final del String
        10.- String substring(int comienzo, int fin) -> Devuelve el substring formado por los caracteres que van desde la posicion de inicio (parametro comienzo)
        hasta lo que indiquemos -1, ambas incluidas
        11.- int indexOf(String str) -> Devuelve la posicion en la que aparece por primera ves el String que se le pasa como parametro
        12.- int indexOf(String str, int posicion) -> Devuelve la posicion en la que aparece por primera vez el String que se le pasa como parametro, comenzando la busqyeda a
        partir de la posicion indicada en el segundo parametro
        13.- int indexOf(char caracter) -> Devuelve la posicion en la que aparece por primera vez el caracter que se le pasa como parametro
        14.- int indexOf(char caracter, int comienzo )-> Devuelve la posicion en la que aparece por primera vez el caracter que se le pasa como parametro comenzando
        la busqueda a partir de la posicion indicada en el segundo parametro
        **Todos los metodos indexOf(), si el parametro que se le pasa (de tpo String o tipo char) no lo encuentra, devuelve -1**
        15.- int lastIndexOf(char caracter) -> Devuelve la posicion en la que aparece por ultima vez el caracter pasado como parametro. comienza la busqueda desde el inicio del String
        16.- int lastIndexOf(char caracter, int posicion) -> Devuelve la posicion en la que aparece por ultima vez el caracter pasado como parametro comenzando la busqueda
        desde el inicio hasta la posicion indicada en el segundo parametro
        17.- int lastIndexOf(String str) -> Devuelve la posicion en la que aparece po ultima vez el String pasado como parametro. Comienza la busqueda desde el inicio del String
        18.- int lastIndexOf(String str, int posicion) -> Devuelve la posicion en la que aparece por ultima vez el String pasado como parametro,
        comenzando la busqueda desde el inicio hasta la posicion indicada en el segundo parametro
        19.- String toLowerCase() / String toUpperCase() -> Devuelve un nuevo String convirtiendo todos sus caracteres a minsuculas o mayusculas respectivamente
        20.- String replace(char viejoCaracter, char nuevoCaracter) -> Cambia en el String de referencia el caracter especificado en el primer parametro por el especificado en el segundo parametro
        21.- String trim() -> Devuelve un String pero sin los espacios en blanco ni al principio ni al final de la cadena. No elimina los espacios en blanco entre palabras

        Convertir un tipo primitivo (int, long, double, char, boolean) a String
            1.-  Metodo estático (de la clase String) valueOf(<tipo primitivo> nombre_parametro)
            Ej: int numero = 10;
            String texto = String.valueOf(numero);
            2.-  A través de las clases envolventes de cada tipo primitivo: <clase_envolvente.toString(<tipo_primitivo> nombre_parametro);>
            Ej: int numero = 10;
            String texto = Integer.toString(numero);
                - int -> Integer
                - long -> Long
                - float -> Float
                - double -> Double
                - char -> Character
                - boolean -> Boolean
            Y se utiliza el metodo toString

        Convertir un String a un tipo primitivo
            1.- Metodo estatico de la clase envolvente: <clase_envolvente>.parseInt(String nombre_parametro);
            Ej: String str = "10";
                int numero = Integer.parseInt(str.trim());
            2.- Utilizando los metodos <tipo_primitivo>Value() de cada clase envolvente:
            Sintaxis: new <clase_envolvente>(String nombre_parametro).<tipo_primitivo>Value();
            Ej: String str = "10";
                double numero = new Double(str.trim()).doubleValue();

       Concatenacion de String
       - Utilizando el operador + o el metodo concat(String nobre_parametro);
       Ej: String frase1 = "Hola";
           String frase2 = "Don Pepito";
           Strin frase_completa = frase1.concat(frase2)[concat(frase3)];

       2.- Formateado de cadenas
       - Se puede utilizar con el metodo estatico de la clase String, format, o con el metodo printf
       - Nº decimal de precision simple. Se aplica a float y double -> %f:
            float num = 10.5f;
            String.format("Resultado = %f , num");
            System.out.printf("Resultado = %f , num);
      - Nº en notacion cientifica o decimal (lo más corto). Se aplica a float y double -> %g ó %G:
      - Nº en notacion cientifica. Se aplica a float y double -> %e, %E
      - Valor lógico o booleano. Se aplica a boolean -> %b , %B
      - Cadena de caracteres. Se aplica a cualquier tipo de dato -> %s, %S
      - Nº entero. Se aplica a numeros enteros -> %d
      - Caracter. Se aplica a numeros enteros y a tipo char -> %c
      - Hexadecimal sin signo. Aplica a numeros enteros -> %x, %X
      - Octal sin signo. Aplica a numeros enteros -> %o
      - Imprimir el simbolo %. Aplica a calquier tipo de dato -> %%
      - Ancho -> Indica el numero de caracteres que tendra la conversion. Si el dato ocupa menos caracteres que los indicados en el ancho -> rellena con espacios en blanco a la izquierda.
      Sintaxis = % Ancho Conversion
      Si el dato ocupa mñas caracteres que los indicados en el ancho -> ignora el ancho indicado.
      - Precision -> Indica el tamaño de la parte decimal en numeros reales.
      Sintaxis: % .Precision Conversion
                % Ancho .Precision Conversion

       - Banderas o flags:
            - 0 -> Aplica a float, double y enteros. Hay que especificar el ancho, y los 'huecos' se rellenan con 0.
            - + -> Aplica a float, duble y enteros. Imprime el signo +.

       - Cuando queremos utilizar indices para indicar el argumento o parámetro, se pone el % indice$ Conversion. Esto se utiliza para no repetir el mismo parametro en la expresion del formato.
       Se empieza en el indice 1, y hay que colocar los parametros en orden.
       Ejercicio:
       Datos: int num = 12, double numReal = 3.1417
       Salida:
            +12
            +003,14

        3.- Clase StringBuffer: Es mutable, dinámica. Permite mayor optimización de la memoria.
            - longitud de la cadena: número de caracteres que tiene la cadena.
            - capacidad: es el úmero total de caracteres que almacena sin necesidad de ampliar la memoria.
            - El primer caracter se almacena en la posición 0.
            - Constructores:
                    - new StringBuffer(): la capacidad es de 16 cracteres. Su contenido se inicializa a "";
                    - new StringBuffer(int n): el parámetro indica la capacidad inicial del StringBuffer. Su contenido se inicializa a "".
                    - new StringBuffer(String s): el parametro indica la capacidad inicial, que será s.length() + 16 caracteres.
                    Además, el contenido será la cadena que le pasamos como parámetro.
            - Métodos:
                    -int length(): devuelve el número de caracteres de la cadena.
                    - int capacity(): devuelve el nº máximo de caracteres que puede contener la cadena.
                    - void setLength(int tamanio): establece el tamaño que tendrá la cadena. Si el número es menor que el número
                    de caracteres de la cadena, ésta se trunca.
                    - void ensureCapacity(int num): reservar el espacio de memoria para almacenar los caracteres indicados en el parametro.
                    Si la capacidad original es menor que la indicada en el parámetro, capacidad = num ó el doble de la capacidad original + 2;
                    la mayor de ambas. En caso contrario mantiene la capacidad original.
                    - char charAt(int pos): obtiene el caracter almacenado en la posicion indicada en el parametro.
                    - void setCharAt(int pos, char c): modifica el caracter que está en la posicion indicada en el parametr, por el caracter indicado
                    en el 2º parámetro.
                    - StrinBuffer deleteCarAt(int pos): devuelve el StringBuffer original después de eliminar el caracter almacenado
                    en la posicion indicada por el parametro. Además reduce su longitud.
                    - int indexOf(String str): devuelve la posicion en la que aparece por primera vez la cadena que se le pasa como parametro.
                    Comienza la búsqueda desde el principio de la cadena Si no la encuenta, devuelve -1.
                    -int inderOf(String str, int posicion): devuelve la posicion en la que aparece por 1º vez la cadena que se le pasa
                    como 1º parámetro. Comienza la búsquda a partir de la posición indicada en el 2º parámetro. Si no lo encuentra, devuelve -1.
                    - int lastIndexOf(String str): devuelvw la posición en la que aparece por ultima vez la cadena que se le pasa como parámetro.
                    Comienza la busqueda desde el principo de la cadena. Si no la encuentra, devuelve -1-
                    - int lastIndexOf(String str, int posicion):devuelve la posicion en la que aparece por ultima vez la cadena que se le pasa
                    como 1º parámetro. Comienza la búsqueda desde el principio hasta la posicion indicada en el 2º parámero. Si no lo encuntral devuelve -1.
                    - Convertir un StringBuffer en String -> Utlizamos el método toString()
                        -String toString(): devuelve el resultado de convertir un StringBuffer a String.
                    - Concatenar cadenas:
                        - String concat(String s): devuelve la cadena concatenando al final la cadena que se le pasa como parámetro. Sería
                        equivalente a usar el +.
                        - StringBuffer append(tipoDato a): convierte implícitamente a String el parámetro que recibe y lo anexa (añade al final) al StringBuffer.
                        Si esta operacion hace que aumente su capacidad, el sistema asigna más memoria.
                        - StrinngBuffer insert(int posicon, tipoDato a): convierte implicitamente el 2º parámetro a String, si es necesario, y lo inserta en la posicion indicada en el 1º parámetro.
                        - StringBiffer reverse(): devuelve la cadena al revés.
                        - StringBuffer delete(int inicio, int fin): elimina los caracteres desde inicio a(fin -1), incluidos ambos.
                        - StringBuffer replace(int inicio, int fin, String str): Sustituye los caracteres desde inicio a (fin -1) por
                        el String que se k pasa como 3º parámetro.
                       - Strin subString(int i) : devuelve el String que está entre la posicion que se le indica en el arámetro, esta
                       incluida, hasta el final de la cadena.
                       - String substring(int nicio, int fin): devuelve el String que está entre la posición de inicio hasta la (fin -1), ambas incluidas.
                            - Si el número de caracteres en la cadena es menor que el indicado en el parámetro de inicio se produce un error
                            - Si el parámetro fin sobrepasa la longitud del StingBuffer se produce un error












    * */

    /*EJERCICIO 1
        - Crear la clase Perro. Donde solo nos interesa trabajar con su nombre y su edad. Además, puede ladrar (mostrar mensaje)
        - Los métodos se identifican con los verbos. Cuando lleven verbos, suele ser una pista de que ese es un  metodo
     */

    /*EJERCICIO 2
        - Crear clase OperacionesString con el metodo main, que realice las siguientes acciones:
        - Pedir al usuario que introduzca una frase
        - Guardarla en una variable que se llame frase
        - Mostrarla por pantalla
        - Mostrar la longitud de la frase introducida por el usuario
        - Mostrar todos los caracteres de la frase en mayusculas
        - Mostrar en pantalla si la frase original que escribimos es igual a otra cadena que vamos a pasarle como parámetro ("Hoy es Viernes")
        - Mostrar por pantalla la posicion donde figura la primera aparicion del caracter 0
        - Mostrar por pantalla la subcadena de la frase tecleada cmprendida entre sus posiciones 1 y 3
        - Mostrar por pantalla el texto resultante después de eliminar los espacios en blanco, por delante y detrás, que se pudiesen haber introducido.¿Cual crees que es la longiud de la cadena tras eliminar los espacios en blanco? Muestrala por pantalla
        - Mostrar por pantalla el ultimo indice donde figure el texto "Mundo"
     */




}
