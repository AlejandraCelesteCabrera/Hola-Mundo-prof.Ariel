
package domain;


public class Persona {
    protected String nombre;
    protected char genero;
    protected int edad;
    protected String direcion;
    
    //Contructo vacio: este es para crear objetos din necesidad de inicializar
    //los atributos de la clase
    public Persona (){//constructor1
        
    }
    
    public Persona(String nombre){//Constructor2
        this.nombre = nombre;
    }

    public Persona(String nombr, char genero, int edad, String direcion) {
        this.nombre = nombr;
        this.genero = genero;
        this.edad = edad;
        this.direcion = direcion;
    }

    public String getDirecion() {
        return this.direcion;
    }

    public void setDirecion(String direcion) {
        this.direcion = direcion;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getGenero() {
        return this.genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Persona{nombre=").append(nombre);
        sb.append(", genero=").append(genero);
        sb.append(", edad=").append(edad);
        sb.append(", direcion=").append(direcion);
        sb.append(", ").append(super.toString());
        sb.append('}');
        return sb.toString();
    }

    
    
    
}
