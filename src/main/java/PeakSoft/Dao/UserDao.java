package PeakSoft.Dao;

import PeakSoft.entity.Profile;
import PeakSoft.entity.User;

public interface UserDao {
    void saveUser(User user);
    User findUserById(Long id);
    void updateUserProfile(Long userId, Profile profile);
    void deleteUser();
}
