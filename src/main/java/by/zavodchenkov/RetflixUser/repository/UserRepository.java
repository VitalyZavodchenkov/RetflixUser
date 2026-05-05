package by.zavodchenkov.RetflixUser.repository;


import by.zavodchenkov.RetflixUser.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User, Integer> {
    public User findByLoginAndPassword(String login,String password);
}
