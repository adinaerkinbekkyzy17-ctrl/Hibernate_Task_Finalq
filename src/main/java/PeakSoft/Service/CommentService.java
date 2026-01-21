package PeakSoft.Service;

import PeakSoft.entity.Comment;

import java.util.List;

public interface CommentService {
    void saveComment(Long postId, Long userId, Comment comment);
    List<Comment> findCommentByPostId(Long postId);
    void updateComment(Long commentId, String newText);
    void deleteComment(Comment comment);
}
