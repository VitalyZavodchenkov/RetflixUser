package by.zavodchenkov.RetflixUser.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table (name="roles")
@Entity
@Getter
@Setter
public class Role {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
}
