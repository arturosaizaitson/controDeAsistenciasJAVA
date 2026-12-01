
package mx.pitalla.controldeasistencia.models;

 
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitalla.controldeasistencia.entities.Carrera;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class CarreraModel {
   
    private final QueryRunner runner = new QueryRunner(); 
   
    // todas las carreras de la tabla carreras
    public List<Carrera> listar(){        
        String sql= "SELECT * FROM carreras";
        try( Connection con = ConexionDB.getConnection() ){
            return runner.query(con,sql, new BeanListHandler<>(Carrera.class));
        }catch(SQLException e){
            System.err.println("Error al listar carreras: "+e.getMessage());
            return null;
        }
    }
    
    //creamos un nuevo registro de carrera
    public void insertar(){ }
    
    //obtenemos un registro por su id
    public void obtenerPorId(){}
    
    //actualizamos la informacion de una carrera
    public void actualizar(){}
    
    //eliminamos el registro de una carrera
    public void eliminar(){}
    
    //busca por algunas columnas de el registro de la carrea
    //public void buscar(){}
    
    //iniciarSesion

    
}
