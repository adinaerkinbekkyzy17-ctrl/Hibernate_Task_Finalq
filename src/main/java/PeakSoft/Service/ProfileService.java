package PeakSoft.Service;

import PeakSoft.entity.Profile;

public interface ProfileService {
    void saveProfile(Long userId, Profile profile);
    Profile findProfileByUserId(Long userId);
    void deleteProfileByUserId(Long userId);
}
