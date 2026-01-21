package PeakSoft.Service;

import PeakSoft.entity.Profile;
import PeakSoft.entity.User;

public interface UserService {
    void saveUser(User user);
    User findUserById(Long id);
    void updateUserProfile(Long userId, Profile profile);
    void deleteUser();
}
