package ayshirv.com.userservice.service;

import ayshirv.com.userservice.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User create(User user);

    Optional<User> getUserById(Long id);

    List<User> findAllUsers();
}
