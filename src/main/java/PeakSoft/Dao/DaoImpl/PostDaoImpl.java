package PeakSoft.Dao.DaoImpl;

import PeakSoft.Dao.PostDao;
import PeakSoft.config.DatabaseConfig;
import PeakSoft.entity.Post;
import PeakSoft.entity.User;
import jakarta.persistence.EntityManager;

import java.util.List;

public class PostDaoImpl implements PostDao {
    private EntityManager em() {
        return DatabaseConfig.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public void savePost(Long userId, Post post) {
        EntityManager em = em();
        em.getTransaction().begin();
        User user = em.find(User.class, userId);
        post.setUser(user);
        em.persist(post);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Post> getPostsByUserId(Long userId) {
        EntityManager em = em();
        List<Post> posts = em.createQuery(
                        "select p from Post p where p.user.id=:id", Post.class)
                .setParameter("id", userId)
                .getResultList();
        em.close();
        return posts;
    }

    @Override
    public List<Post> searchPost(String query) {
        EntityManager em = em();
        List<Post> posts = em.createQuery(
                        "select p from Post p where p.description like :q", Post.class)
                .setParameter("q", "%" + query + "%")
                .getResultList();
        em.close();
        return posts;
    }

    @Override
    public void deletePostById(Long id) {
        EntityManager em = em();
        em.getTransaction().begin();
        Post post = em.find(Post.class, id);
        em.remove(post);
        em.getTransaction().commit();
        em.close();
    }
}
