/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestor_de_estudiantes_y_cursos;

/**
 *
 * @author zunig
 */
public class Curso {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Estudiante getStudent() {
        return student;
    }

    public void setStudent(Estudiante student) {
        this.student = student;
    }

    public static int getTotalestudiantes() {
        return totalestudiantes;
    }

    public static void setTotalestudiantes(int totalestudiantes) {
        Curso.totalestudiantes = totalestudiantes;
    }
    public String name;
    public String code;
    public Estudiante student;
    public static int totalestudiantes = 0;
    
    public Curso(String name, String code){
        this.name=name;
        this.code=code;
    }
    public void asignarEStudiante(Estudiante estudiante){
        this.student=student;
        totalestudiantes++;
    }
    
}
