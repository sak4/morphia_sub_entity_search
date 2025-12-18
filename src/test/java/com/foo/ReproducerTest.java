package com.foo;

import com.mongodb.ConnectionString;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import org.bson.UuidRepresentation;
import org.jetbrains.annotations.NotNull;
import org.testcontainers.containers.MongoDBContainer;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.mongodb.MongoClientSettings.builder;

public class ReproducerTest {

    private MongoDBContainer mongoDBContainer;
    private String connectionString;

    private Datastore datastore;

    @Test
    public void reproduce() {
        final SubEntity subEntity = new SubEntity().setName("Sub Entity").setDescription("A sub entity description");
        final MyEntity entity = new MyEntity()
                .setName("Parent Entity")
                .setSubEntity(subEntity);

        datastore.save(entity);

        final MyEntity fetched = datastore.find(MyEntity.class)
                .filter(dev.morphia.query.filters.Filters.eq("subEntity", entity.getSubEntity()))
                .first();

        assert fetched != null;
        assert fetched.equals(entity);
    }

    @NotNull
    public String databaseName() {
        return "morphia_repro";
    }

    @NotNull
    public String dockerImageName() {
        return "mongo:7";
    }

    @BeforeClass
    private void setup() {
        mongoDBContainer = new MongoDBContainer(dockerImageName());
        mongoDBContainer.start();
        connectionString = mongoDBContainer.getReplicaSetUrl(databaseName());

        MongoClient mongoClient = MongoClients.create(builder()
                                                  .uuidRepresentation(UuidRepresentation.STANDARD)
                                                  .applyConnectionString(new ConnectionString(connectionString))
                                                  .build());

        datastore = Morphia.createDatastore(mongoClient, databaseName());

        System.out.println("MongoDB mapped port: " + mongoDBContainer.getMappedPort(27017));
        System.out.println("Connection string: " + connectionString);
    }
}
