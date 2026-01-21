package PeakSoft.Dao.DaoImpl;

import PeakSoft.Dao.ProfileDao;
import PeakSoft.config.DatabaseConfig;
import PeakSoft.entity.Profile;
import PeakSoft.entity.User;
import jakarta.persistence.EntityManager;

public class ProfileDaoImpl implements ProfileDao {
    private EntityManager em() {
        return DatabaseConfig.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public void saveProfile(Long userId, Profile profile) {
        EntityManager em = em();
        em.getTransaction().begin();
        User user = em.find(User.class, userId);
        profile.setUser(user);
        em.persist(profile);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Profile findProfileByUserId(Long userId) {
        EntityManager em = em();
        Profile profile = em.createQuery(
                        "select p from Profile p where p.user.id=:id", Profile.class)
                .setParameter("id", userId)
                .getSingleResult();
        em.close();
        return profile;
    }

    @Override
    public void deleteProfileByUserId(Long userId) {
        EntityManager em = em();
        em.getTransaction().begin();
        Profile profile = findProfileByUserId(userId);
        em.remove(em.merge(profile));
        em.getTransaction().commit();
        em.close();
    }
}
