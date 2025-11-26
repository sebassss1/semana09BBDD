package servicios;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.sun.tools.javac.Main;
import modelos.Casa;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.PageIterable;
import software.amazon.awssdk.enhanced.dynamodb.model.ScanEnhancedRequest;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.DescribeTableRequest;
import software.amazon.awssdk.services.dynamodb.model.ResourceNotFoundException;
import software.amazon.awssdk.services.dynamodb.waiters.DynamoDbWaiter;
import utils.GestorDynamo;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;

public class ServicioCasasDynamo {
    private static String URL;
    private static String USER;
    private static String PASSWORD;
    // Clientes de DynamoDB para realizar operaciones
    // DynamoDBClient es para operaciones de bajo nivel (necesario para waiters)
    // DynamoDBEnhancedClient es para operaciones de alto nivel
    private final DynamoDbClient dynamoDbClient;
    private final DynamoDbEnhancedClient dynamoDbEnhancedClient;

    public ServicioCasasDynamo() {
        this.dynamoDbClient = GestorDynamo.getDynamoDbClient();
        this.dynamoDbEnhancedClient = GestorDynamo.getEnhancedClient();
    }
    public void obtenerDatosRDS(){

    }
    private static void cargarPropiedadesBaseDeDatos() {
        Properties properties = new Properties();
        try (InputStream input = Main.class.getClassLoader().getResourceAsStream("db.properties")) {
            properties.load(input);
            URL = properties.getProperty("db.url");
            USER = properties.getProperty("db.user");
            PASSWORD = properties.getProperty("db.password");
        } catch (IOException ex) {
            System.err.println("Error al cargar el archivo :" + ex.getMessage());
        }
    }
    public void crearTabla(String nombreTabla) {
        if (tablaExiste(nombreTabla)) {
            System.out.println("Esta tabla: " + nombreTabla + " ya existe");
            return;
        }

        // Crear la tabla usando la clase de esquema de la entidad Casa
        dynamoDbEnhancedClient.table(nombreTabla, TableSchema.fromBean(Casa.class)).createTable();
        System.out.println("Creando nueva tabla: " + nombreTabla);

        // Esperar hasta que la tabla esté activa
        DynamoDbWaiter waiter = dynamoDbClient.waiter();
        waiter.waitUntilTableExists(DescribeTableRequest.builder().tableName(nombreTabla).build());
        System.out.println("Tabla '" + nombreTabla + "' creada correctamente");
    }

    private boolean tablaExiste (String nombreTabla) {
        try {
            // Intenta describir la tabla. Si no existe, se lanzará una excepción
            dynamoDbClient.describeTable(r -> r.tableName(nombreTabla));
            return true;
        } catch (ResourceNotFoundException e) {
            return false;
        }
    }

    public void meterCasa(Casa casa) {
        // Obtener la tabla para realizar operaciones
        DynamoDbTable<Casa> tabla = dynamoDbEnhancedClient.table("CasaHogwarts", TableSchema.fromBean(Casa.class));
        // Insertar el equipo en la tabla
        tabla.putItem(casa);
        System.out.println("Equipo insertado correctamente: " + casa.getNombre());
    }

    public void ocuparCasajson(String fichero) {
        ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
        try (Reader reader = Files.newBufferedReader(Path.of(fichero))) {
            List<Casa> casas = objectMapper.readValue(reader, new TypeReference<>() {});
            casas.forEach(this::meterCasa);
            System.out.println("Insertados equipos desde JSON");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo JSON: " + e.getMessage());
        }
    }

    public void mostrarTodasLasCasas() {
        DynamoDbTable<Casa> tabla = dynamoDbEnhancedClient.table("CasaHogwarts", TableSchema.fromBean(Casa.class));
        // Crear una solicitud de escaneo para obtener todos los elementos
        ScanEnhancedRequest scanRequest = ScanEnhancedRequest.builder().build();
        // Escanear la tabla y obtener un iterable de páginas de resultados
        PageIterable<Casa> casas = tabla.scan(scanRequest);
        // Iterar sobre cada página y luego sobre cada elemento de equipo
        casas.items().forEach(System.out::println);
    }


}
