package modelos;

import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.util.List;

@Data
@NoArgsConstructor
@DynamoDbBean
public class Casa {
    private String nombre;
    private String fundador;
    private String fantasma;
    private JefeCasa jefe;
    private List<Alumno> estudiantes;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("nombre")
    public String getNombre() {
        return nombre;
    }

    @DynamoDbAttribute("creador")
    public String getFundador() {
        return fundador;
    }

    @DynamoDbAttribute("fantasma")
    public String getFantasma() {
        return fantasma;
    }

    @DynamoDbAttribute("jefe")
    public JefeCasa getJefe() {
        return jefe;
    }

    @DynamoDbAttribute("Alumnos")
    public List<Alumno> getEstudiantes() {
        return estudiantes;
    }
}
