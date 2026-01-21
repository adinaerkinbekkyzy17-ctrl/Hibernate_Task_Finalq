package PeakSoft.Service;

import PeakSoft.entity.Post;

import java.util.List;

public interface PostService {
    void savePost(Long userId, Post post);
    List<Post> getPostsByUserId(Long userId);
    List<Post> searchPost(String query);
    void deletePostById(Long id);
}
