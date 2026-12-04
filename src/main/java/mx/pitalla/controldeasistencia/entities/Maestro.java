 
package mx.pitalla.controldeasistencia.entities;

 
public class Maestro {
    
    int id;
    Carrera carrera;
    String itson_id;
    String nombre;
    String correo;
    String telefono;
    String rfc;
    String password;

    public Maestro() {
    }

    public Maestro(int id, Carrera carrera, String itson_id, String nombre, String correo, String telefono, String rfc, String password) {
        this.id = id;
        this.carrera = carrera;
        this.itson_id = itson_id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.rfc = rfc;
        this.password = password;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Maestro{");
        sb.append("id=").append(id);
        sb.append(", carrera=").append(carrera);
        sb.append(", itson_id=").append(itson_id);
        sb.append(", nombre=").append(nombre);
        sb.append(", correo=").append(correo);
        sb.append(", telefono=").append(telefono);
        sb.append(", rfc=").append(rfc);
        sb.append(", password=").append(password);
        sb.append('}');
        return sb.toString();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    public String getItson_id() {
        return itson_id;
    }

    public void setItson_id(String itson_id) {
        this.itson_id = itson_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    
    
    
    
}
