package by.zavodchenkov.RetflixUser.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Table(name="users")
@Entity
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String login;
    private String password;
    @ManyToMany
    @JoinTable(name = "usersroles", joinColumns = {@JoinColumn (name = "userid")}, inverseJoinColumns = {@JoinColumn (name = "roleid")})
    private List<Role> roles;
}
