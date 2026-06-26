package local_business_support.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double purchasePrice; // What the shopkeeper paid for it

    @Column(nullable = false)
    private Double sellingPrice;  // What the customer pays

    @Column(nullable = false)
    private Integer stockQuantity; // How many are left on the shelf
}

