package PeakSoft.Service.ServiceImpl;

import PeakSoft.Dao.CommentDao;
import PeakSoft.Dao.DaoImpl.CommentDaoImpl;
import PeakSoft.Service.CommentService;
import PeakSoft.entity.Comment;

import java.util.List;

public class CommentServiceImpl implements CommentService {
    private final CommentDao commentDao = new CommentDaoImpl();

    @Override
    public void saveComment(Long postId, Long userId, Comment comment) {
        commentDao.saveComment(postId, userId, comment);
    }

    @Override
    public List<Comment> findCommentByPostId(Long postId) {
        return commentDao.findCommentByPostId(postId);
    }

    @Override
    public void updateComment(Long commentId, String newText) {
        commentDao.updateComment(commentId, newText);
    }

    @Override
    public void deleteComment(Comment comment) {
        commentDao.deleteComment(comment);
    }
}
