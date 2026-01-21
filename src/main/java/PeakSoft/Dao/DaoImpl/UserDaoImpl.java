package PeakSoft.Dao.DaoImpl;

import PeakSoft.Dao.UserDao;
import PeakSoft.config.DatabaseConfig;
import PeakSoft.entity.Profile;
import PeakSoft.entity.User;
import jakarta.persistence.EntityManager;

public class UserDaoImpl implements UserDao {
    private EntityManager em() {
        return DatabaseConfig.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public void saveUser(User user) {
        EntityManager em = em();
        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public User findUserById(Long id) {
        EntityManager em = em();
        User user = em.find(User.class, id);
        em.close();
        return user;
    }

    @Override
    public void updateUserProfile(Long userId, Profile profile) {
        EntityManager em = em();
        em.getTransaction().begin();
        User user = em.find(User.class, userId);
        profile.setUser(user);
        user.setProfile(profile);
        em.merge(user);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void deleteUser() {
        EntityManager em = em();
        em.getTransaction().begin();
        User user = em.createQuery("select u from User u", User.class)
                .setMaxResults(1)
                .getSingleResult();
        em.remove(user);
        em.getTransaction().commit();
        em.close();
    }
}
