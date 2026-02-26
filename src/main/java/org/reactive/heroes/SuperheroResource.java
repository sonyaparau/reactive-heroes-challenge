package org.reactive.heroes;

import io.smallrye.common.annotation.Blocking;
import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Resource class for managing superheroes. Provides endpoints to create and retrieve superheroes.
 */
@Path("/heroes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SuperheroResource {

    private static final Logger log = LoggerFactory.getLogger(SuperheroResource.class);
    // stores superheroes in memory; in a real application, this would be a database
    private final Map<Long, Superhero> store = new ConcurrentHashMap<>();

    @GET
    public Multi<Superhero> getAll() {
        return Multi.createFrom().iterable(store.values());
    }

    @POST
    public Uni<Superhero> create(final Superhero hero) {
        return Uni.createFrom().item(() -> {

//            try {
//                Thread.sleep(3000);
//            } catch (final InterruptedException exception) {
//                throw new RuntimeException(exception);
//            }

            hero.setSecretHash(PowerHasher.hash(hero));

            System.out.println(Thread.currentThread());

            store.put(hero.getId(), hero);
            return hero;
        });
    }
}