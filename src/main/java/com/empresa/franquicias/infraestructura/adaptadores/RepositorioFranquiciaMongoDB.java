package com.empresa.franquicias.infraestructura.adaptadores;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Implementación del repositorio de franquicias usando MongoDB reactivo
 */
@Repository
public class RepositorioFranquiciaMongoDB implements RepositorioFranquicia {

    private final ReactiveMongoTemplate mongoTemplate;

    public RepositorioFranquiciaMongoDB(ReactiveMongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public Mono<Franquicia> guardar(Franquicia franquicia) {
        return mongoTemplate.save(franquicia);
    }

    @Override
    public Mono<Franquicia> buscarPorId(String id) {
        return mongoTemplate.findById(id, Franquicia.class);
    }

    @Override
    public Flux<Franquicia> listar() {
        return mongoTemplate.findAll(Franquicia.class);
    }
}
