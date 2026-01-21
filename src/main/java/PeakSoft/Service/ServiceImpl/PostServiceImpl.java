package PeakSoft.Service.ServiceImpl;

import PeakSoft.Dao.DaoImpl.PostDaoImpl;
import PeakSoft.Dao.PostDao;
import PeakSoft.Service.PostService;
import PeakSoft.entity.Post;

import java.util.List;

public class PostServiceImpl implements PostService {
    private final PostDao postDao = new PostDaoImpl();

    @Override
    public void savePost(Long userId, Post post) {
        postDao.savePost(userId, post);
    }

    @Override
    public List<Post> getPostsByUserId(Long userId) {
        return postDao.getPostsByUserId(userId);
    }

    @Override
    public List<Post> searchPost(String query) {
        return postDao.searchPost(query);
    }

    @Override
    public void deletePostById(Long id) {
        postDao.deletePostById(id);
    }
}
