package tech.viniciusdias.ecommerce.entity;

import jakarta.persistence.*;

@Entity
@Table(name="tb_tags")
public class TagEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tag_id")
    private Long id;
    @Column(name = "name", unique = true, nullable = false)
    private String name;
    public TagEntity() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
