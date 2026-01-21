package PeakSoft.Dao;

import PeakSoft.entity.Profile;

public interface ProfileDao {
    void saveProfile(Long userId, Profile profile);
    Profile findProfileByUserId(Long userId);
    void deleteProfileByUserId(Long userId);
}
