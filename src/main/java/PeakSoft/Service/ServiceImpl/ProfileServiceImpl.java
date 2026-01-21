package PeakSoft.Service.ServiceImpl;

import PeakSoft.Dao.DaoImpl.ProfileDaoImpl;
import PeakSoft.Dao.ProfileDao;
import PeakSoft.Service.ProfileService;
import PeakSoft.entity.Profile;

public class ProfileServiceImpl implements ProfileService {
    private final ProfileDao profileDao = new ProfileDaoImpl();

    @Override
    public void saveProfile(Long userId, Profile profile) {
        profileDao.saveProfile(userId, profile);
    }

    @Override
    public Profile findProfileByUserId(Long userId) {
        return profileDao.findProfileByUserId(userId);
    }

    @Override
    public void deleteProfileByUserId(Long userId) {
        profileDao.deleteProfileByUserId(userId);
    }
}
