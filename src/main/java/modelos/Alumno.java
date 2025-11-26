package modelos;

import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;

import java.util.Date;

@Data
@NoArgsConstructor
@DynamoDbBean
public class Alumno {
    private String nombre;
    private int curso;
    private Date fechaNacimiento;
    private String mascota;
    @DynamoDbAttribute("nombre")
    public String getNombre() {
        return nombre;
    }
    @DynamoDbAttribute("curso")
    public int getCurso() {
        return curso;
    }
    @DynamoDbAttribute("fechaNacimiento")
    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }
    @DynamoDbAttribute("mascota")
    public String getMascota() {
        return mascota;
    }
}
