/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestor_de_estudiantes_y_cursos;

/**
 *
 * @author zunig
 */
public class Gestor_De_Estudiantes_y_Cursos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Estudiante estudiante1 = new Estudiante("Ivan Zuñiga", "A123", 8.5);
        Estudiante estudiante2 = new Estudiante("Yeipi", "J123", 9.2);
        
        Curso c1 = new Curso("Programacion java", "ifoe");
        c1.asignarEStudiante(estudiante1);
        Curso c2 = new Curso("Vectores", "kdjfeir");
        c2.asignarEStudiante(estudiante2);
        System.out.println("Curso: " + c1.name);
        System.out.println("EStudiante: " + c1.student.nombre+ "Promedio: "+ c2.student.promedio);
        
         System.out.println("Curso: " + c2.name);
        System.out.println("EStudiante: " + c2.student.nombre+ "Promedio: "+ c2.student.promedio);
        
        System.out.println("Total de estudiantes: " + Curso.totalestudiantes);
    }
    
}
