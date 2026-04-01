package be.bstorm.interfaces;

import be.bstorm.models.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<User> getUsers();
    Optional<User> getUser(Long id);
    void addUser(User user);
    void updateUser(Long id, User user);
    void deleteUser(Long id);
}
