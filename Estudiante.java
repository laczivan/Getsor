/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestor_de_estudiantes_y_cursos;

/**
 *
 * @author zunig
 */
public class Estudiante {
    // Atributos públicos
    public String matricula;
    public String nombre;
    public double promedio;

    // Constructor
    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    // Getters y Setters (ordenados alfabéticamente)
    public String getMatricula() { return matricula; }
    public String getNombre() { return nombre; }
    public double getPromedio() { return promedio; }

    public void setMatricula(String matricula) { this.matricula = matricula; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPromedio(double promedio) { this.promedio = promedio; }
}
