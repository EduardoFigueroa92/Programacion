package es.iesmontenaranco.programacion.UT3;

public class Perro {

    public Object ladrar;
    // Atributos
    private String nombre;
    private int edad;



    /* ----CONSTRUCTORES----* */
    // Constructor por defecto
    public Perro() {
        this.nombre = "";
        this.edad = 0;
        //this("", 0);
    }
    // Constructor con los parámetros
    public Perro(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }



    // Getter y setter
    public String getNombre(){
        return this.nombre;
    }
    public int getEdad(){
        return this.edad;
    }


    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }

    

    // ToString
    //No recibe parámetros y se escribe así:
    @Override
    public String toString(){
        return "El nombre del perro  es: " + this.nombre + " y su edad es: " + this.edad;
    }


    // Resto métodos
    //Hacer de una de las dos maneras que salen abajo, no las dos.
    public String ladrarFuera(){
        return this.nombre + " está ladrando: Guau, guau!";
    }
    
    /*public void ladrarDentro(){
        System.out.println(this.nombre + " está ladrando: Guau, guau!);
    }*/

}
