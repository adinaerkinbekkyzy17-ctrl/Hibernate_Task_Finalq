package PeakSoft;

import PeakSoft.Service.CommentService;
import PeakSoft.Service.PostService;
import PeakSoft.Service.ProfileService;
import PeakSoft.Service.ServiceImpl.CommentServiceImpl;
import PeakSoft.Service.ServiceImpl.PostServiceImpl;
import PeakSoft.Service.ServiceImpl.ProfileServiceImpl;
import PeakSoft.Service.ServiceImpl.UserServiceImpl;
import PeakSoft.Service.UserService;
import PeakSoft.config.DatabaseConfig;
import PeakSoft.entity.Comment;
import PeakSoft.entity.Post;
import PeakSoft.entity.Profile;
import PeakSoft.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        // System.out.println(DatabaseConfig.getEntityManagerFactory());
// ---------- SERVICES ----------
        UserService userService = new UserServiceImpl();
        ProfileService profileService = new ProfileServiceImpl();
        PostService postService = new PostServiceImpl();
        CommentService commentService = new CommentServiceImpl();

        // ---------- 1. saveUser ----------
       // User user = new User();
       // user.setUsername("Adina");
       // user.setEmail("Adina@mail.com");
       // user.setPassword("1234");

       // userService.saveUser(user);

        // ---------- 2. findUserById ----------
        // User foundUser = userService.findUserById(user.getId());
        //  System.out.println("Found user: " + foundUser.getUsername());

        // ---------- 3. saveProfile ----------
      //   Profile profile = new Profile();
     //    profile.setFullName("Adina Java");
      //   profile.setDateOfBirth(LocalDate.of(2006, 9, 16));
      //  profile.setGender("Female");
        //profile.setBio("Hibernate student");

        // profileService.saveProfile(foundUser.getId(), profile);

        // ---------- 4. findProfileByUserId ----------
        //Profile foundProfile =
        //   profileService.findProfileByUserId(foundUser.getId());
        //  System.out.println("Profile bio: " + foundProfile.getBio());

        // ---------- 5. updateUserProfile ----------
        // Profile newProfile = new Profile();
        // newProfile.setFullName("Aidana Updated");
        //newProfile.setGender("Female");
        //newProfile.setBio("Updated profile");

        // userService.updateUserProfile(foundUser.getId(), newProfile);

        // ---------- 6. savePost ----------
        // Post post1 = new Post();
        // post1.setImage("img1.png");
        // post1.setDescription("My first post");
        // post1.setCreated(LocalDateTime.now());

        // postService.savePost(foundUser.getId(), post1);

        // Post post2 = new Post();
        //  post2.setImage("img2.png");
        // post2.setDescription("Hibernate is awesome");
        // post2.setCreated(LocalDateTime.now());

        // postService.savePost(foundUser.getId(), post2);

        // ---------- 7. getPostsByUserId ----------
        // List<Post> posts =
        //  postService.getPostsByUserId(foundUser.getId());
        // System.out.println("User posts count: " + posts.size());

        // ---------- 8. searchPost ----------
        // List<Post> searchedPosts =
        //   postService.searchPost("Hibernate");
        // System.out.println("Search result size: " + searchedPosts.size());

        // ---------- 9. saveComment ----------
        // Comment comment = new Comment();
        // comment.setText("Nice post!");
        // comment.setCommentDate(LocalDateTime.now());

        // commentService.saveComment(
        //   posts.get(0).getId(),
        //  foundUser.getId(),
        // comment);

        // ---------- 10. findCommentByPostId ----------
        // List<Comment> comments =
        //        commentService.findCommentByPostId(posts.get(0).getId());
        //System.out.println("Comments count: " + comments.size());

        // ---------- 11. updateComment ----------
        // if (!comments.isEmpty()) {
        //    commentService.updateComment(
        //         comments.get(0).getId(),
        //        "Updated comment text");}

        // ---------- 12. deleteComment ----------
        //if (!comments.isEmpty()) {
        //   commentService.deleteComment(comments.get(0));}

        // ---------- 13. deletePostById ----------
        //if (!posts.isEmpty()) {
        //  postService.deletePostById(posts.get(0).getId());}

        // ---------- 14. deleteProfileByUserId ----------
        // profileService.deleteProfileByUserId(foundUser.getId());

        // ---------- 15. deleteUser ----------
        // userService.deleteUser();

        // System.out.println("bbbb");


    }
}

