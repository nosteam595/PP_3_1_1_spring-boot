package nosteam.IdeaProjects.PP_3_1_1_spring_boot.dao;

import nosteam.IdeaProjects.PP_3_1_1_spring_boot.model.User;
import java.util.List;

public interface UserDao {
    List<User> allUsers();
    User getUser(long id);
    void addUser(User user);
    void removeUser(User user);
    void updateUser(User userToUpdate);
}
