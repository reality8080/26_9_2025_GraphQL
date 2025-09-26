package hcmute.edu.vn.Service;

import java.util.List;

import hcmute.edu.vn.Entity.User;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id, User updatedUser);
    void deleteUser(Long id);
}