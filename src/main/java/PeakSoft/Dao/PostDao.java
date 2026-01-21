package PeakSoft.Dao;

import PeakSoft.entity.Post;

import java.util.List;

public interface PostDao {
    void savePost(Long userId, Post post);
    List<Post> getPostsByUserId(Long userId);
    List<Post> searchPost(String query);
    void deletePostById(Long id);
}
