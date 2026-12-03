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
        1.- Clase String: Tipo  de dato no primitivo ypertenece al paquete java.lang. Maneja cadenas de caracteres de tamaño y contenido fijos, que no se modifican a lo largo de la vida del programa.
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






        2.- Clase StringBuffer

    * */

    //EJERCICIO
    //Crear la clase Perro. Donde solo nos interesa trabajar con su nombre y su edad. Además, puede ladrar (mostrar mensaje)
    //Los métodos se identifican con los verbos. Cuando lleven verbos, suele ser una pista de que ese es un  método




}
