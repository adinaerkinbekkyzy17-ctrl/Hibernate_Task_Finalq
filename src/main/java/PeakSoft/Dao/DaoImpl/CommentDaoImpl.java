package PeakSoft.Dao.DaoImpl;

import PeakSoft.Dao.CommentDao;
import PeakSoft.config.DatabaseConfig;
import PeakSoft.entity.Comment;
import PeakSoft.entity.Post;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CommentDaoImpl implements CommentDao {
    private EntityManager em() {
        return DatabaseConfig.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public void saveComment(Long postId, Long userId, Comment comment) {
        EntityManager em = em();
        em.getTransaction().begin();
        Post post = em.find(Post.class, postId);
        post.getComments().add(comment);
        em.persist(comment);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Comment> findCommentByPostId(Long postId) {
        EntityManager em = em();
        List<Comment> comments = em.createQuery(
                        "select c from Post p join p.comments c where p.id=:id",
                        Comment.class)
                .setParameter("id", postId)
                .getResultList();
        em.close();
        return comments;
    }

    @Override
    public void updateComment(Long commentId, String newText) {
        EntityManager em = em();
        em.getTransaction().begin();
        Comment comment = em.find(Comment.class, commentId);
        comment.setText(newText);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void deleteComment(Comment comment) {
        EntityManager em = em();
        em.getTransaction().begin();
        em.remove(em.merge(comment));
        em.getTransaction().commit();
        em.close();
    }
}
