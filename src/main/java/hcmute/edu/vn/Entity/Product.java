package hcmute.edu.vn.Entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;  // Có thể đổi thành title nếu muốn khớp slide hoàn toàn

    @Column(nullable = false)
    private Double price;  // Có thể đổi thành amount

    @Column
    private String description;

    @Column  // Bổ sung từ slide
    private String images;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}