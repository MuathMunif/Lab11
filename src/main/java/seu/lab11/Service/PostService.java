package seu.lab11.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import seu.lab11.Api.ApiExcpection;
import seu.lab11.Model.Category;
import seu.lab11.Model.Post;
import seu.lab11.Model.User;
import seu.lab11.Repository.CategoryRepository;
import seu.lab11.Repository.PostRepository;
import seu.lab11.Repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public void addPost(Post post) {
        if (post.getPublishDate() == null) {
            post.setPublishDate(LocalDate.now());
        }
        User user = userRepository.findUserById(post.getUserId());
        if (user == null) {
            throw new ApiExcpection("The userId not exist.");
        }
        Category category = categoryRepository.findCategoryById(post.getCategoryId());
        if (category == null) {
            throw new ApiExcpection("The categoryId not exist.");
        }

        postRepository.save(post);
    }



    public void updatePost(Integer id, Post post) {
        Post post1 = postRepository.findPostById(id);
        if (post1 == null) {
            throw new ApiExcpection("There is no post with id " + id);
        }
        post1.setTitle(post.getTitle());
        post1.setContent(post.getContent());
        //todo ' Idont want from user to update userId and CategoryId and creationDate'
    }

    public void deletePost(Integer id) {
        Post post1 = postRepository.findPostById(id);
        if (post1 == null) {
            throw new ApiExcpection("There is no post with id " + id);
        }
        postRepository.delete(post1);
    }

    public List<Post> getAllPostByTitle(String title) {
        List<Post> posts = postRepository.findPostByTitle(title);
        if (posts.isEmpty()) {
            throw new ApiExcpection("There is no post with title " + title);
        }
        return posts;
    }

    public List<Post> getAllPostByCategoryId(Integer categoryId) {
        List<Post> posts = postRepository.findPostByCategoryId(categoryId);
        if (posts.isEmpty()) {
            throw new ApiExcpection("There is no post with categoryId " + categoryId);
        }
        return posts;
    }


    public List<Post> getPostsByUserId(Integer userId) {
        List<Post> posts = postRepository.getPostByUserId(userId);
        if (posts.isEmpty()) {
            throw new ApiExcpection("There is no post with userId " + userId);
        }
        return posts;
    }

    public List<Post> getPostsByDateBefore(LocalDate date) {
        List<Post> posts = postRepository.findPostByPublishDateBefore(date);
        if (posts.isEmpty()) {
            throw new ApiExcpection("There is no post with date " + date);
        }
        return posts;
    }
}
