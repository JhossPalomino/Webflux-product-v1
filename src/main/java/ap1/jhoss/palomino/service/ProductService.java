package ap1.jhoss.palomino.service;

import ap1.jhoss.palomino.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    
    Flux<Product> findAll();

    Mono<Product> findById(String id);

    Mono<Product> save(Product product);

    Mono<Product> update(String id, Product product);

    Mono<Void> delete(String id);

    Mono<Void> restore(String id);

}
