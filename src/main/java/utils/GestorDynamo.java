package utils;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

public class GestorDynamo {
    private static DynamoDbClient client;
    private static DynamoDbEnhancedClient dynamoDbEnhancedClient;

    public static void initializeClients() {
        client = DynamoDbClient.builder()
                .region(Region.EU_WEST_1)
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create("ASIAXPYU4F5TJUZLNVP5", "J1qKf6xzpUlZb+O9f7VQmBuw/aCFhdTKxIeE1YU7")))
                .build();
        dynamoDbEnhancedClient = DynamoDbEnhancedClient.builder()
                .dynamoDbClient(client)
                .build();

    }

    // Métodos para obtener los clientes, inicializándolos si es necesario
    public static DynamoDbClient getDynamoDbClient() {
        if (client == null) {
            initializeClients();
        }
        return client;
    }

    public static DynamoDbEnhancedClient getEnhancedClient() {
        if (dynamoDbEnhancedClient == null) {
            initializeClients();
        }
        return dynamoDbEnhancedClient;
    }
}


