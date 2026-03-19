package ap1.jhoss.palomino.repository;


import ap1.jhoss.palomino.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
    
}
