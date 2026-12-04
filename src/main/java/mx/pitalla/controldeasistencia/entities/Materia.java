 
package mx.pitalla.controldeasistencia.entities;

 
public class Materia {
   
    private int id;
    private String nombre;
    private Carrera carrera;
    private String claveMateria; //por clave_materia
    private int creditos;
    private int horas_semana;
    private int semestre;

    public Materia() {
    }

    public Materia(int id, String nombre, Carrera carrera, String claveMateria, int creditos, int horas_semana, int semestre) {
        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
        this.claveMateria = claveMateria;
        this.creditos = creditos;
        this.horas_semana = horas_semana;
        this.semestre = semestre;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Materia{");
        sb.append("id=").append(id);
        sb.append(", nombre=").append(nombre);
        sb.append(", carrera=").append(carrera);
        sb.append(", claveMateria=").append(claveMateria);
        sb.append(", creditos=").append(creditos);
        sb.append(", horas_semana=").append(horas_semana);
        sb.append(", semestre=").append(semestre);
        sb.append('}');
        return sb.toString();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    public String getClaveMateria() {
        return claveMateria;
    }

    public void setClaveMateria(String claveMateria) {
        this.claveMateria = claveMateria;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getHoras_semana() {
        return horas_semana;
    }

    public void setHoras_semana(int horas_semana) {
        this.horas_semana = horas_semana;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
    
    
    
    
}
