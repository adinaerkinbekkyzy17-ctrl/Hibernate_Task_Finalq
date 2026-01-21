package PeakSoft.Service.ServiceImpl;

import PeakSoft.Dao.DaoImpl.UserDaoImpl;
import PeakSoft.Dao.UserDao;
import PeakSoft.Service.UserService;
import PeakSoft.entity.Profile;
import PeakSoft.entity.User;

public class UserServiceImpl implements UserService {
    private final UserDao userDao = new UserDaoImpl();

    @Override
    public void saveUser(User user) {
        userDao.saveUser(user);
    }

    @Override
    public User findUserById(Long id) {
        return userDao.findUserById(id);
    }

    @Override
    public void updateUserProfile(Long userId, Profile profile) {
        userDao.updateUserProfile(userId, profile);
    }

    @Override
    public void deleteUser() {
        userDao.deleteUser();
    }
}
