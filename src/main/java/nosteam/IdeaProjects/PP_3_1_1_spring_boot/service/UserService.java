package nosteam.IdeaProjects.PP_3_1_1_spring_boot.service;


import nosteam.IdeaProjects.PP_3_1_1_spring_boot.model.User;
import java.util.List;

public interface UserService {
    List<User> allUsers();
    User getUser(long id);
    void addUser(User user);
    void removeUser(User user);
    void updateUser(User userToUpdate);
}
