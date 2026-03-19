package ap1.jhoss.palomino.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "product")
public class Product {
   
    @Id
    private String id;
    
    private String name;
    private String description;
    private double price;
    private int stock;
    private String category;
    private String brand;
    private String sku;
    private boolean active;

}
